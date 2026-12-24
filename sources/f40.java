// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f40 extends yj9 {
    public final e40 H;
    public final e40 I;
    public long J;
    public final /* synthetic */ float K;
    public final /* synthetic */ a50 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f40(a50 a50Var, Activity activity, float f) {
        super(activity);
        this.L = a50Var;
        this.K = f;
        this.w = 0;
        this.H = new e40(this, (byte) 0);
        this.I = new e40(this, (byte) 1);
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
        a50 a50Var = this.L;
        f40 f40Var = a50Var.C1;
        if (a50Var.L1.x || a50Var.z2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        e40 e40Var = this.H;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.J = System.currentTimeMillis();
            a50Var.z2 = 0;
            cn.h3(e40Var, 300L);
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
                if (f3 > f4 * f4 && a50Var.z2 == 0) {
                    cn.r(e40Var);
                    setPressed(false);
                }
            }
            return true;
        }
        cn.r(e40Var);
        e40 e40Var2 = this.I;
        cn.r(e40Var2);
        if (a50Var.z2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.J < 300) {
            MediaController.x().T();
            f40Var.setProgress(0.0f);
            f40Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            e40Var2.run();
            MediaController.x().Z();
        }
        a50Var.A2 = -1.0f;
        setPressed(false);
        a50Var.z2 = 0;
        this.w = 0;
        return true;
    }
}
