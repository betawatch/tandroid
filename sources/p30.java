// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p30 extends lc9 {
    public final /* synthetic */ j40 H;
    public float r;
    public float s;
    public boolean w;
    public final o1 x;
    public final /* synthetic */ float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(j40 j40Var, Activity activity, float f) {
        super(activity);
        this.H = j40Var;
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
        j40 j40Var = this.H;
        p30 p30Var = j40Var.D1;
        if (j40Var.L1.x || j40Var.z2 == -1) {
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
            nm.i3(o1Var, 300L);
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
                    nm.r(o1Var);
                    setPressed(false);
                }
            }
            return true;
        }
        if (!this.w && motionEvent.getAction() == 1 && isPressed()) {
            MediaController.x().S(false);
            p30Var.setProgress(0.0f);
            p30Var.d();
        }
        nm.r(o1Var);
        if (j40Var.B2 > 0) {
            MediaController.x().k0(true, 1.0f);
            if (MediaController.x().G()) {
                j40Var.D2 = 0L;
                j40Var.G2.run();
            }
        }
        j40Var.z2 = 0;
        setPressed(false);
        j40Var.B2 = 0;
        j40Var.A2 = -1.0f;
        return true;
    }
}
