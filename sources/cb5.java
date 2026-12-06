// default package

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cb5 extends g99 {
    public final /* synthetic */ td5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = td5Var;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        td5 td5Var = this.r;
        byte b = td5Var.v3;
        accessibilityNodeInfo.setEnabled(b == 0 || b == 1);
        if (td5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fg6.M0(2131742887, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        td5 td5Var = this.r;
        ga5 ga5Var = td5Var.m4;
        ArrayList arrayList = td5Var.O3;
        if (motionEvent.getAction() == 0 && td5Var.v3 == 0 && td5Var.P2 != null) {
            ul.f3(ga5Var, 300L);
            td5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (td5Var.G3) {
                ul.r(ga5Var);
                td5Var.G3 = false;
            } else if (td5Var.H3) {
                ul.r(td5Var.l4);
                td5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        td5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(td5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((te5) arrayList.get(i)).j(true);
                }
                td5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
