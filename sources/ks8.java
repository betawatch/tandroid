// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ks8 extends mqc {
    public final /* synthetic */ os8 A0;
    public long x0;
    public boolean y0;
    public final js8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks8(os8 os8Var, Context context) {
        super(context);
        this.A0 = os8Var;
        try {
            Field declaredField = mqc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            js8 js8Var = new js8(this, getContext());
            this.z0 = js8Var;
            declaredField.set(this, js8Var);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        js8 js8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (js8Var = this.z0) != null && js8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                os8 os8Var = this.A0;
                int i = os8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < os8Var.j1.size()) {
                    x(os8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // mqc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // mqc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = am.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // mqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
