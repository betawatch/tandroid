// default package

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hj5 extends yj9 {
    public final /* synthetic */ yl5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = yl5Var;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        yl5 yl5Var = this.r;
        byte b = yl5Var.y3;
        accessibilityNodeInfo.setEnabled(b == 0 || b == 1);
        if (yl5Var.y3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xo6.M0(2131742735, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yl5 yl5Var = this.r;
        ni5 ni5Var = yl5Var.p4;
        ArrayList arrayList = yl5Var.R3;
        if (motionEvent.getAction() == 0 && yl5Var.y3 == 0 && yl5Var.S2 != null) {
            cn.h3(ni5Var, 300L);
            yl5Var.J3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (yl5Var.J3) {
                cn.r(ni5Var);
                yl5Var.J3 = false;
            } else if (yl5Var.K3) {
                cn.r(yl5Var.o4);
                yl5Var.D1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        yl5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(yl5Var.Q3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ym5) arrayList.get(i)).j(true);
                }
                yl5Var.K3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
