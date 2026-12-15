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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class kjb extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final /* synthetic */ dkb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjb(dkb dkbVar, Context context) {
        super(context);
        this.d = dkbVar;
        this.a = new gn(250L, this, f73.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        dkb dkbVar = this.d;
        View[] viewPages = dkbVar.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                xjb xjbVar = (xjb) view;
                float i2 = Utilities.i(1.0f - Math.abs(xjbVar.getTranslationX() / xjbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                gg9 gg9Var = xjbVar.f;
                FrameLayout frameLayout = xjbVar.e;
                qb6 qb6Var = xjbVar.h;
                float f3 = (qb6Var.t || xjbVar.a == 0) ? bm.q.y : f;
                for (int i3 = 0; i3 < gg9Var.getChildCount(); i3++) {
                    View childAt = gg9Var.getChildAt(i3);
                    if (!qb6Var.t) {
                        if (xjbVar.a != 0) {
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
                        if (!(childAt instanceof wjb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = bm.U1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (xjbVar.getVisibility() == 0) {
                    xjbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) bm.m) ? 1.0f : 0.0f);
        float max = Math.max(bm.m, this.b) - (bm.m * e);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(dkbVar.s0, max, getWidth() - dkbVar.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, dkbVar.H1);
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
