// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class brb extends FrameLayout {
    public final hn a;
    public float b;
    private final Path c;
    public final /* synthetic */ urb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brb(urb urbVar, Context context) {
        super(context);
        this.d = urbVar;
        this.a = new hn(250L, this, i83.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        urb urbVar = this.d;
        View[] viewPages = urbVar.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                prb prbVar = (prb) view;
                float i2 = Utilities.i(1.0f - Math.abs(prbVar.getTranslationX() / prbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                bn9 bn9Var = prbVar.f;
                FrameLayout frameLayout = prbVar.e;
                ug6 ug6Var = prbVar.h;
                float f3 = (ug6Var.t || prbVar.a == 0) ? cm.q.y : f;
                for (int i3 = 0; i3 < bn9Var.getChildCount(); i3++) {
                    View childAt = bn9Var.getChildAt(i3);
                    if (!ug6Var.t) {
                        if (prbVar.a != 0) {
                            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 33) {
                                paddingTop = childAt.getBottom() + frameLayout.getPaddingTop();
                                y = childAt.getTranslationY();
                            } else if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                                paddingTop = frameLayout.getPaddingTop();
                                y = childAt.getY();
                            }
                            f3 = y + paddingTop;
                            break;
                        }
                        if (!(childAt instanceof orb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = cm.U1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (prbVar.getVisibility() == 0) {
                    prbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) cm.m) ? 1.0f : 0.0f);
        float max = Math.max(cm.m, this.b) - (cm.m * e);
        this.b = max;
        RectF rectF = cm.P;
        rectF.set(urbVar.v0, max, getWidth() - urbVar.v0, cm.M(8.0f) + getHeight());
        float X1 = cm.X1(e, cm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, urbVar.K1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.d.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
