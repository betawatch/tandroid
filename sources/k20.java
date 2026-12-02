// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class k20 extends o79 {
    public final j20 E;
    public final j20 F;
    public long G;
    public final /* synthetic */ float H;
    public final /* synthetic */ f30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k20(f30 f30Var, Activity activity, float f) {
        super(activity);
        this.I = f30Var;
        this.H = f;
        this.w = 0;
        this.E = new j20(this, (byte) 0);
        this.F = new j20(this, (byte) 1);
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
        f30 f30Var = this.I;
        k20 k20Var = f30Var.z1;
        if (f30Var.I1.x || f30Var.w2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        j20 j20Var = this.E;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.G = System.currentTimeMillis();
            f30Var.w2 = 0;
            ol.e3(j20Var, 300L);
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
                if (f3 > f4 * f4 && f30Var.w2 == 0) {
                    ol.r(j20Var);
                    setPressed(false);
                }
            }
            return true;
        }
        ol.r(j20Var);
        j20 j20Var2 = this.F;
        ol.r(j20Var2);
        if (f30Var.w2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.G < 300) {
            MediaController.y().X();
            k20Var.setProgress(0.0f);
            k20Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            j20Var2.run();
            MediaController.y().d0();
        }
        f30Var.x2 = -1.0f;
        setPressed(false);
        f30Var.w2 = 0;
        this.w = 0;
        return true;
    }
}
