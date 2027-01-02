// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cn8 extends drf {
    public long A0;
    public boolean B0;
    public final bn8 C0;
    public final /* synthetic */ gn8 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn8(gn8 gn8Var, Context context) {
        super(context);
        this.D0 = gn8Var;
        try {
            Field declaredField = drf.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            bn8 bn8Var = new bn8(this, getContext());
            this.C0 = bn8Var;
            declaredField.set(this, bn8Var);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        bn8 bn8Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (bn8Var = this.C0) != null && bn8Var.isFinished()) {
                this.B0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                gn8 gn8Var = this.D0;
                int i = gn8Var.z1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < gn8Var.m1.size()) {
                    x(gn8Var.z1 + 1, true);
                }
                this.B0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.A0 = -1L;
        }
        return false;
    }

    @Override // drf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // drf, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = pm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.D0.E1, TLObject.FLAG_30));
    }

    @Override // drf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.D0.u1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
