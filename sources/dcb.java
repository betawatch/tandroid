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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class dcb extends FrameLayout {
    public final mn a;
    public float b;
    private final Path c;
    public final /* synthetic */ wcb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcb(wcb wcbVar, Context context) {
        super(context);
        this.d = wcbVar;
        this.a = new mn(250L, this, r53.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        wcb wcbVar = this.d;
        View[] viewPages = wcbVar.l1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                rcb rcbVar = (rcb) view;
                float i2 = Utilities.i(1.0f - Math.abs(rcbVar.getTranslationX() / rcbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                u99 u99Var = rcbVar.f;
                FrameLayout frameLayout = rcbVar.e;
                v66 v66Var = rcbVar.h;
                float f3 = (v66Var.t || rcbVar.a == 0) ? hm.q.y : f;
                for (int i3 = 0; i3 < u99Var.getChildCount(); i3++) {
                    View childAt = u99Var.getChildAt(i3);
                    if (!v66Var.t) {
                        if (rcbVar.a != 0) {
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
                        if (!(childAt instanceof qcb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = hm.R1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (rcbVar.getVisibility() == 0) {
                    rcbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) hm.m) ? 1.0f : 0.0f);
        float max = Math.max(hm.m, this.b) - (hm.m * e);
        this.b = max;
        RectF rectF = hm.P;
        rectF.set(wcbVar.u0, max, getWidth() - wcbVar.u0, hm.L(8.0f) + getHeight());
        float U1 = hm.U1(e, hm.L(14.0f), 0);
        canvas.drawRoundRect(rectF, U1, U1, wcbVar.L1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, U1, U1, Path.Direction.CW);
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
