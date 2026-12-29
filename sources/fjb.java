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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fjb extends FrameLayout {
    public final sn a;
    public float b;
    private final Path c;
    public final /* synthetic */ xjb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjb(xjb xjbVar, Context context) {
        super(context);
        this.d = xjbVar;
        this.a = new sn(250L, this, i63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        xjb xjbVar = this.d;
        View[] viewPages = xjbVar.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                sjb sjbVar = (sjb) view;
                float i2 = Utilities.i(1.0f - Math.abs(sjbVar.getTranslationX() / sjbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                ch9 ch9Var = sjbVar.f;
                FrameLayout frameLayout = sjbVar.e;
                xb6 xb6Var = sjbVar.h;
                float f3 = (xb6Var.t || sjbVar.a == 0) ? nm.q.y : f;
                for (int i3 = 0; i3 < ch9Var.getChildCount(); i3++) {
                    View childAt = ch9Var.getChildAt(i3);
                    if (!xb6Var.t) {
                        if (sjbVar.a != 0) {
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
                        if (!(childAt instanceof rjb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = nm.V1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (sjbVar.getVisibility() == 0) {
                    sjbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) nm.m) ? 1.0f : 0.0f);
        float max = Math.max(nm.m, this.b) - (nm.m * f4);
        this.b = max;
        RectF rectF = nm.P;
        rectF.set(xjbVar.v0, max, getWidth() - xjbVar.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f4, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, xjbVar.K1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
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
