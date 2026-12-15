// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nt8 extends nsc {
    public final /* synthetic */ rt8 A0;
    public long x0;
    public boolean y0;
    public final mt8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt8(rt8 rt8Var, Context context) {
        super(context);
        this.A0 = rt8Var;
        try {
            Field declaredField = nsc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            mt8 mt8Var = new mt8(this, getContext());
            this.z0 = mt8Var;
            declaredField.set(this, mt8Var);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        mt8 mt8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (mt8Var = this.z0) != null && mt8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                rt8 rt8Var = this.A0;
                int i = rt8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < rt8Var.j1.size()) {
                    x(rt8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // nsc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // nsc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = bm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // nsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
