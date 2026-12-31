// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cq8 extends erf {
    public long A0;
    public boolean B0;
    public final bq8 C0;
    public final /* synthetic */ gq8 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq8(gq8 gq8Var, Context context) {
        super(context);
        this.D0 = gq8Var;
        try {
            Field declaredField = erf.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            bq8 bq8Var = new bq8(this, getContext());
            this.C0 = bq8Var;
            declaredField.set(this, bq8Var);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        bq8 bq8Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (bq8Var = this.C0) != null && bq8Var.isFinished()) {
                this.B0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                gq8 gq8Var = this.D0;
                int i = gq8Var.z1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < gq8Var.m1.size()) {
                    x(gq8Var.z1 + 1, true);
                }
                this.B0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.A0 = -1L;
        }
        return false;
    }

    @Override // erf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // erf, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = pm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.D0.E1, TLObject.FLAG_30));
    }

    @Override // erf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.D0.u1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
