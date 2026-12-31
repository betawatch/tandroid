// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j30 extends d79 {
    public final i30 H;
    public final i30 I;
    public long J;
    public final /* synthetic */ float K;
    public final /* synthetic */ e40 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j30(e40 e40Var, Activity activity, float f) {
        super(activity);
        this.L = e40Var;
        this.K = f;
        this.w = 0;
        this.H = new i30(this, (byte) 0);
        this.I = new i30(this, (byte) 1);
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
        e40 e40Var = this.L;
        j30 j30Var = e40Var.C1;
        if (e40Var.L1.x || e40Var.z2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        i30 i30Var = this.H;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.J = System.currentTimeMillis();
            e40Var.z2 = 0;
            pm.i3(i30Var, 300L);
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
                if (f3 > f4 * f4 && e40Var.z2 == 0) {
                    pm.r(i30Var);
                    setPressed(false);
                }
            }
            return true;
        }
        pm.r(i30Var);
        i30 i30Var2 = this.I;
        pm.r(i30Var2);
        if (e40Var.z2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.J < 300) {
            MediaController.x().T();
            j30Var.setProgress(0.0f);
            j30Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            i30Var2.run();
            MediaController.x().Z();
        }
        e40Var.A2 = -1.0f;
        setPressed(false);
        e40Var.z2 = 0;
        this.w = 0;
        return true;
    }
}
