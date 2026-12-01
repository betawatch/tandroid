// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jp8 extends hnc {
    public final /* synthetic */ np8 A0;
    public long x0;
    public boolean y0;
    public final ip8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp8(np8 np8Var, Context context) {
        super(context);
        this.A0 = np8Var;
        try {
            Field declaredField = hnc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            ip8 ip8Var = new ip8(this, getContext());
            this.z0 = ip8Var;
            declaredField.set(this, ip8Var);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        ip8 ip8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (ip8Var = this.z0) != null && ip8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                np8 np8Var = this.A0;
                int i = np8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < np8Var.j1.size()) {
                    x(np8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // hnc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // hnc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = gl.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // hnc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
