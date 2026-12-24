// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hv8 extends yvc {
    public final /* synthetic */ lv8 A0;
    public long x0;
    public boolean y0;
    public final gv8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv8(lv8 lv8Var, Context context) {
        super(context);
        this.A0 = lv8Var;
        try {
            Field declaredField = yvc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            gv8 gv8Var = new gv8(this, getContext());
            this.z0 = gv8Var;
            declaredField.set(this, gv8Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        gv8 gv8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (gv8Var = this.z0) != null && gv8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                lv8 lv8Var = this.A0;
                int i = lv8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < lv8Var.j1.size()) {
                    x(lv8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // yvc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // yvc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = bm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // yvc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
