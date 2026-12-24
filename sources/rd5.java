// default package

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rd5 extends fd9 {
    public final /* synthetic */ jg5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = jg5Var;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        jg5 jg5Var = this.r;
        byte b = jg5Var.v3;
        accessibilityNodeInfo.setEnabled(b == 0 || b == 1);
        if (jg5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, wi6.M0(2131742766, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jg5 jg5Var = this.r;
        wc5 wc5Var = jg5Var.m4;
        ArrayList arrayList = jg5Var.O3;
        if (motionEvent.getAction() == 0 && jg5Var.v3 == 0 && jg5Var.P2 != null) {
            bm.h3(wc5Var, 300L);
            jg5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (jg5Var.G3) {
                bm.r(wc5Var);
                jg5Var.G3 = false;
            } else if (jg5Var.H3) {
                bm.r(jg5Var.l4);
                jg5Var.D1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        jg5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(jg5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((jh5) arrayList.get(i)).j(true);
                }
                jg5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
