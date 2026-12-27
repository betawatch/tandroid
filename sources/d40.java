// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d40 extends ti9 {
    public final c40 H;
    public final c40 I;
    public long J;
    public final /* synthetic */ float K;
    public final /* synthetic */ y40 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d40(y40 y40Var, Activity activity, float f) {
        super(activity);
        this.L = y40Var;
        this.K = f;
        this.w = 0;
        this.H = new c40(this, (byte) 0);
        this.I = new c40(this, (byte) 1);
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
        y40 y40Var = this.L;
        d40 d40Var = y40Var.C1;
        if (y40Var.L1.x || y40Var.z2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        c40 c40Var = this.H;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.J = System.currentTimeMillis();
            y40Var.z2 = 0;
            an.i3(c40Var, 300L);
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
                if (f3 > f4 * f4 && y40Var.z2 == 0) {
                    an.r(c40Var);
                    setPressed(false);
                }
            }
            return true;
        }
        an.r(c40Var);
        c40 c40Var2 = this.I;
        an.r(c40Var2);
        if (y40Var.z2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.J < 300) {
            MediaController.x().T();
            d40Var.setProgress(0.0f);
            d40Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            c40Var2.run();
            MediaController.x().Z();
        }
        y40Var.A2 = -1.0f;
        setPressed(false);
        y40Var.z2 = 0;
        this.w = 0;
        return true;
    }
}
