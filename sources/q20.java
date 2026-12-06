// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q20 extends g99 {
    public final p20 E;
    public final p20 F;
    public long G;
    public final /* synthetic */ float H;
    public final /* synthetic */ l30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q20(l30 l30Var, Activity activity, float f) {
        super(activity);
        this.I = l30Var;
        this.H = f;
        this.w = 0;
        this.E = new p20(this, (byte) 0);
        this.F = new p20(this, (byte) 1);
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
        l30 l30Var = this.I;
        q20 q20Var = l30Var.z1;
        if (l30Var.I1.x || l30Var.w2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        p20 p20Var = this.E;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.G = System.currentTimeMillis();
            l30Var.w2 = 0;
            ul.f3(p20Var, 300L);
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
                if (f3 > f4 * f4 && l30Var.w2 == 0) {
                    ul.r(p20Var);
                    setPressed(false);
                }
            }
            return true;
        }
        ul.r(p20Var);
        p20 p20Var2 = this.F;
        ul.r(p20Var2);
        if (l30Var.w2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.G < 300) {
            MediaController.z().Y();
            q20Var.setProgress(0.0f);
            q20Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            p20Var2.run();
            MediaController.z().e0();
        }
        l30Var.x2 = -1.0f;
        setPressed(false);
        l30Var.w2 = 0;
        this.w = 0;
        return true;
    }
}
