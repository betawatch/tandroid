// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u20 extends ca9 {
    public final t20 E;
    public final t20 F;
    public long G;
    public final /* synthetic */ float H;
    public final /* synthetic */ p30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u20(p30 p30Var, Activity activity, float f) {
        super(activity);
        this.I = p30Var;
        this.H = f;
        this.w = 0;
        this.E = new t20(this, (byte) 0);
        this.F = new t20(this, (byte) 1);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r6 != 3) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p30 p30Var = this.I;
        u20 u20Var = p30Var.z1;
        if (p30Var.I1.x || p30Var.w2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        t20 t20Var = this.E;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.G = System.currentTimeMillis();
            p30Var.w2 = 0;
            am.g3(t20Var, 300L);
            if (getBackground() != null) {
                getBackground().setHotspot(this.r, this.s);
            }
            setPressed(true);
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float f = rawX - this.r;
                float f2 = rawY - this.s;
                float f3 = (f2 * f2) + (f * f);
                float f4 = this.H;
                if (f3 > f4 * f4 && p30Var.w2 == 0) {
                    am.r(t20Var);
                    setPressed(false);
                }
            }
            return true;
        }
        am.r(t20Var);
        t20 t20Var2 = this.F;
        am.r(t20Var2);
        if (p30Var.w2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.G < 300) {
            MediaController.y().U();
            u20Var.setProgress(0.0f);
            u20Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            t20Var2.run();
            MediaController.y().a0();
        }
        p30Var.x2 = -1.0f;
        setPressed(false);
        p30Var.w2 = 0;
        this.w = 0;
        return true;
    }
}
