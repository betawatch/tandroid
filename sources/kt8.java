// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kt8 extends fsc {
    public final /* synthetic */ ot8 A0;
    public long x0;
    public boolean y0;
    public final jt8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt8(ot8 ot8Var, Context context) {
        super(context);
        this.A0 = ot8Var;
        try {
            Field declaredField = fsc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            jt8 jt8Var = new jt8(this, getContext());
            this.z0 = jt8Var;
            declaredField.set(this, jt8Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        jt8 jt8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (jt8Var = this.z0) != null && jt8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                ot8 ot8Var = this.A0;
                int i = ot8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < ot8Var.j1.size()) {
                    x(ot8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // fsc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // fsc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = bm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // fsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
