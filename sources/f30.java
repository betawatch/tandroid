// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f30 extends ei9 {
    public final /* synthetic */ z30 H;
    public float r;
    public float s;
    public boolean w;
    public final o1 x;
    public final /* synthetic */ float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f30(z30 z30Var, Activity activity, float f) {
        super(activity);
        this.H = z30Var;
        this.y = f;
        this.x = new o1(this, (byte) 4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r5 != 3) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z30 z30Var = this.H;
        f30 f30Var = z30Var.D1;
        if (z30Var.L1.x || z30Var.z2 == -1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        o1 o1Var = this.x;
        if (action == 0) {
            this.w = false;
            this.r = rawX;
            this.s = rawY;
            cm.g3(o1Var, 300L);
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
                float f4 = this.y;
                if (f3 > f4 * f4 && !this.w) {
                    cm.r(o1Var);
                    setPressed(false);
                }
            }
            return true;
        }
        if (!this.w && motionEvent.getAction() == 1 && isPressed()) {
            MediaController.x().S(false);
            f30Var.setProgress(0.0f);
            f30Var.d();
        }
        cm.r(o1Var);
        if (z30Var.B2 > 0) {
            MediaController.x().k0(true, 1.0f);
            if (MediaController.x().G()) {
                z30Var.D2 = 0L;
                z30Var.G2.run();
            }
        }
        z30Var.z2 = 0;
        setPressed(false);
        z30Var.B2 = 0;
        z30Var.A2 = -1.0f;
        return true;
    }
}
