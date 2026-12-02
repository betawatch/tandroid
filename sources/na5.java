// default package

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class na5 extends o79 {
    public final /* synthetic */ ed5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = ed5Var;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        ed5 ed5Var = this.r;
        byte b = ed5Var.v3;
        accessibilityNodeInfo.setEnabled(b == 0 || b == 1);
        if (ed5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, pf6.M0(2131742931, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ed5 ed5Var = this.r;
        r95 r95Var = ed5Var.m4;
        ArrayList arrayList = ed5Var.O3;
        if (motionEvent.getAction() == 0 && ed5Var.v3 == 0 && ed5Var.P2 != null) {
            ol.e3(r95Var, 300L);
            ed5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (ed5Var.G3) {
                ol.r(r95Var);
                ed5Var.G3 = false;
            } else if (ed5Var.H3) {
                ol.r(ed5Var.l4);
                ed5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        ed5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(ed5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((fe5) arrayList.get(i)).j(true);
                }
                ed5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
