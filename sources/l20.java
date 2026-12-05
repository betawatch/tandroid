// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l20 extends x89 {
    public final k20 E;
    public final k20 F;
    public long G;
    public final /* synthetic */ float H;
    public final /* synthetic */ g30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l20(g30 g30Var, Activity activity, float f) {
        super(activity);
        this.I = g30Var;
        this.H = f;
        this.w = 0;
        this.E = new k20(this, (byte) 0);
        this.F = new k20(this, (byte) 1);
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
        g30 g30Var = this.I;
        l20 l20Var = g30Var.z1;
        if (g30Var.I1.x || g30Var.w2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        k20 k20Var = this.E;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.G = System.currentTimeMillis();
            g30Var.w2 = 0;
            pl.f3(k20Var, 300L);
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
                if (f3 > f4 * f4 && g30Var.w2 == 0) {
                    pl.r(k20Var);
                    setPressed(false);
                }
            }
            return true;
        }
        pl.r(k20Var);
        k20 k20Var2 = this.F;
        pl.r(k20Var2);
        if (g30Var.w2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.G < 300) {
            MediaController.z().Y();
            l20Var.setProgress(0.0f);
            l20Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            k20Var2.run();
            MediaController.z().e0();
        }
        g30Var.x2 = -1.0f;
        setPressed(false);
        g30Var.w2 = 0;
        this.w = 0;
        return true;
    }
}
