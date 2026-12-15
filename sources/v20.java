// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v20 extends jb9 {
    public final /* synthetic */ p30 E;
    public float r;
    public float s;
    public boolean w;
    public final p1 x;
    public final /* synthetic */ float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(p30 p30Var, Activity activity, float f) {
        super(activity);
        this.E = p30Var;
        this.y = f;
        this.x = new p1(this, (byte) 4);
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
        p30 p30Var = this.E;
        v20 v20Var = p30Var.A1;
        if (p30Var.I1.x || p30Var.w2 == -1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        p1 p1Var = this.x;
        if (action == 0) {
            this.w = false;
            this.r = rawX;
            this.s = rawY;
            bm.g3(p1Var, 300L);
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
                    bm.r(p1Var);
                    setPressed(false);
                }
            }
            return true;
        }
        if (!this.w && motionEvent.getAction() == 1 && isPressed()) {
            MediaController.y().S(false);
            v20Var.setProgress(0.0f);
            v20Var.d();
        }
        bm.r(p1Var);
        if (p30Var.y2 > 0) {
            MediaController.y().k0(true, 1.0f);
            if (MediaController.y().G()) {
                p30Var.A2 = 0L;
                p30Var.D2.run();
            }
        }
        p30Var.w2 = 0;
        setPressed(false);
        p30Var.y2 = 0;
        p30Var.x2 = -1.0f;
        return true;
    }
}
