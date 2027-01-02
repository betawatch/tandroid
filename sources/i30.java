// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i30 extends p39 {
    public final h30 H;
    public final h30 I;
    public long J;
    public final /* synthetic */ float K;
    public final /* synthetic */ d40 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i30(d40 d40Var, Activity activity, float f) {
        super(activity);
        this.L = d40Var;
        this.K = f;
        this.w = 0;
        this.H = new h30(this, (byte) 0);
        this.I = new h30(this, (byte) 1);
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
        d40 d40Var = this.L;
        i30 i30Var = d40Var.C1;
        if (d40Var.L1.x || d40Var.z2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        h30 h30Var = this.H;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.J = System.currentTimeMillis();
            d40Var.z2 = 0;
            pm.i3(h30Var, 300L);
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
                if (f3 > f4 * f4 && d40Var.z2 == 0) {
                    pm.r(h30Var);
                    setPressed(false);
                }
            }
            return true;
        }
        pm.r(h30Var);
        h30 h30Var2 = this.I;
        pm.r(h30Var2);
        if (d40Var.z2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.J < 300) {
            MediaController.x().T();
            i30Var.setProgress(0.0f);
            i30Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            h30Var2.run();
            MediaController.x().Z();
        }
        d40Var.A2 = -1.0f;
        setPressed(false);
        d40Var.z2 = 0;
        this.w = 0;
        return true;
    }
}
