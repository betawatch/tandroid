// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kp8 extends lnc {
    public final /* synthetic */ op8 A0;
    public long x0;
    public boolean y0;
    public final jp8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp8(op8 op8Var, Context context) {
        super(context);
        this.A0 = op8Var;
        try {
            Field declaredField = lnc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            jp8 jp8Var = new jp8(this, getContext());
            this.z0 = jp8Var;
            declaredField.set(this, jp8Var);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        jp8 jp8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (jp8Var = this.z0) != null && jp8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                op8 op8Var = this.A0;
                int i = op8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < op8Var.j1.size()) {
                    x(op8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // lnc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // lnc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = gl.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // lnc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
