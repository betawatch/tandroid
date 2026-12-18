// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i09 extends z2d {
    public long A0;
    public boolean B0;
    public final h09 C0;
    public final /* synthetic */ m09 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i09(m09 m09Var, Context context) {
        super(context);
        this.D0 = m09Var;
        try {
            Field declaredField = z2d.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            h09 h09Var = new h09(this, getContext());
            this.C0 = h09Var;
            declaredField.set(this, h09Var);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        h09 h09Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (h09Var = this.C0) != null && h09Var.isFinished()) {
                this.B0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                m09 m09Var = this.D0;
                int i = m09Var.z1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < m09Var.m1.size()) {
                    x(m09Var.z1 + 1, true);
                }
                this.B0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.A0 = -1L;
        }
        return false;
    }

    @Override // z2d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // z2d, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = cm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.D0.E1, TLObject.FLAG_30));
    }

    @Override // z2d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.D0.u1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
