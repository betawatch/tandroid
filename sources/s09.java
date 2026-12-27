// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s09 extends ane {
    public long A0;
    public boolean B0;
    public final r09 C0;
    public final /* synthetic */ w09 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s09(w09 w09Var, Context context) {
        super(context);
        this.D0 = w09Var;
        try {
            Field declaredField = ane.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            r09 r09Var = new r09(this, getContext());
            this.C0 = r09Var;
            declaredField.set(this, r09Var);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        r09 r09Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (r09Var = this.C0) != null && r09Var.isFinished()) {
                this.B0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                w09 w09Var = this.D0;
                int i = w09Var.z1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < w09Var.m1.size()) {
                    x(w09Var.z1 + 1, true);
                }
                this.B0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.A0 = -1L;
        }
        return false;
    }

    @Override // ane, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // ane, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = an.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.D0.E1, TLObject.FLAG_30));
    }

    @Override // ane, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.D0.u1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
