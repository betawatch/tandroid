// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ot8 extends psc {
    public final /* synthetic */ st8 A0;
    public long x0;
    public boolean y0;
    public final nt8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot8(st8 st8Var, Context context) {
        super(context);
        this.A0 = st8Var;
        try {
            Field declaredField = psc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            nt8 nt8Var = new nt8(this, getContext());
            this.z0 = nt8Var;
            declaredField.set(this, nt8Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        nt8 nt8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (nt8Var = this.z0) != null && nt8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                st8 st8Var = this.A0;
                int i = st8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < st8Var.j1.size()) {
                    x(st8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // psc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // psc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = bm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // psc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
