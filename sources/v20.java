// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v20 extends la9 {
    public final u20 E;
    public final u20 F;
    public long G;
    public final /* synthetic */ float H;
    public final /* synthetic */ q30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(q30 q30Var, Activity activity, float f) {
        super(activity);
        this.I = q30Var;
        this.H = f;
        this.w = 0;
        this.E = new u20(this, (byte) 0);
        this.F = new u20(this, (byte) 1);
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
        q30 q30Var = this.I;
        v20 v20Var = q30Var.z1;
        if (q30Var.I1.x || q30Var.w2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        u20 u20Var = this.E;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.G = System.currentTimeMillis();
            q30Var.w2 = 0;
            bm.g3(u20Var, 300L);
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
                if (f3 > f4 * f4 && q30Var.w2 == 0) {
                    bm.r(u20Var);
                    setPressed(false);
                }
            }
            return true;
        }
        bm.r(u20Var);
        u20 u20Var2 = this.F;
        bm.r(u20Var2);
        if (q30Var.w2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.G < 300) {
            MediaController.z().Y();
            v20Var.setProgress(0.0f);
            v20Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            u20Var2.run();
            MediaController.z().e0();
        }
        q30Var.x2 = -1.0f;
        setPressed(false);
        q30Var.w2 = 0;
        this.w = 0;
        return true;
    }
}
