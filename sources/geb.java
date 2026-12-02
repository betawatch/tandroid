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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class geb extends FrameLayout {
    public final lm a;
    public float b;
    private final Path c;
    public final /* synthetic */ zeb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public geb(zeb zebVar, Context context) {
        super(context);
        this.d = zebVar;
        this.a = new lm(250L, this, q53.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        zeb zebVar = this.d;
        View[] viewPages = zebVar.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                ueb uebVar = (ueb) view;
                float i2 = Utilities.i(1.0f - Math.abs(uebVar.getTranslationX() / uebVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                ub9 ub9Var = uebVar.f;
                FrameLayout frameLayout = uebVar.e;
                a86 a86Var = uebVar.h;
                float f3 = (a86Var.t || uebVar.a == 0) ? gl.q.y : f;
                for (int i3 = 0; i3 < ub9Var.getChildCount(); i3++) {
                    View childAt = ub9Var.getChildAt(i3);
                    if (!a86Var.t) {
                        if (uebVar.a != 0) {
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
                        if (!(childAt instanceof teb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = gl.S1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (uebVar.getVisibility() == 0) {
                    uebVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) gl.m) ? 1.0f : 0.0f);
        float max = Math.max(gl.m, this.b) - (gl.m * e);
        this.b = max;
        RectF rectF = gl.P;
        rectF.set(zebVar.s0, max, getWidth() - zebVar.s0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, zebVar.H1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
