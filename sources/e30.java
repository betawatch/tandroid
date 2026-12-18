// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e30 extends ei9 {
    public final d30 H;
    public final d30 I;
    public long J;
    public final /* synthetic */ float K;
    public final /* synthetic */ z30 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e30(z30 z30Var, Activity activity, float f) {
        super(activity);
        this.L = z30Var;
        this.K = f;
        this.w = 0;
        this.H = new d30(this, (byte) 0);
        this.I = new d30(this, (byte) 1);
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
        z30 z30Var = this.L;
        e30 e30Var = z30Var.C1;
        if (z30Var.L1.x || z30Var.z2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        d30 d30Var = this.H;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.J = System.currentTimeMillis();
            z30Var.z2 = 0;
            cm.g3(d30Var, 300L);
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
                float f4 = this.K;
                if (f3 > f4 * f4 && z30Var.z2 == 0) {
                    cm.r(d30Var);
                    setPressed(false);
                }
            }
            return true;
        }
        cm.r(d30Var);
        d30 d30Var2 = this.I;
        cm.r(d30Var2);
        if (z30Var.z2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.J < 300) {
            MediaController.x().T();
            e30Var.setProgress(0.0f);
            e30Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            d30Var2.run();
            MediaController.x().Z();
        }
        z30Var.A2 = -1.0f;
        setPressed(false);
        z30Var.z2 = 0;
        this.w = 0;
        return true;
    }
}
