// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ir8 extends vpc {
    public final /* synthetic */ mr8 A0;
    public long x0;
    public boolean y0;
    public final hr8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir8(mr8 mr8Var, Context context) {
        super(context);
        this.A0 = mr8Var;
        try {
            Field declaredField = vpc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            hr8 hr8Var = new hr8(this, getContext());
            this.z0 = hr8Var;
            declaredField.set(this, hr8Var);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        hr8 hr8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (hr8Var = this.z0) != null && hr8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                mr8 mr8Var = this.A0;
                int i = mr8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < mr8Var.j1.size()) {
                    x(mr8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // vpc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // vpc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = pl.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // vpc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
