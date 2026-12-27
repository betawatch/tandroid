// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e40 extends ti9 {
    public final /* synthetic */ y40 H;
    public float r;
    public float s;
    public boolean w;
    public final o1 x;
    public final /* synthetic */ float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e40(y40 y40Var, Activity activity, float f) {
        super(activity);
        this.H = y40Var;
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
        y40 y40Var = this.H;
        e40 e40Var = y40Var.D1;
        if (y40Var.L1.x || y40Var.z2 == -1) {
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
            an.i3(o1Var, 300L);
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
                    an.r(o1Var);
                    setPressed(false);
                }
            }
            return true;
        }
        if (!this.w && motionEvent.getAction() == 1 && isPressed()) {
            MediaController.x().S(false);
            e40Var.setProgress(0.0f);
            e40Var.d();
        }
        an.r(o1Var);
        if (y40Var.B2 > 0) {
            MediaController.x().k0(true, 1.0f);
            if (MediaController.x().G()) {
                y40Var.D2 = 0L;
                y40Var.G2.run();
            }
        }
        y40Var.z2 = 0;
        setPressed(false);
        y40Var.B2 = 0;
        y40Var.A2 = -1.0f;
        return true;
    }
}
