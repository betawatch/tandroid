// default package

import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class js8 extends ct8 {
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vm vmVar;
        super.dispatchDraw(canvas);
        en enVar = this.e;
        if (enVar == null || (vmVar = enVar.k) == null) {
            return;
        }
        vmVar.u0(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
            return;
        }
        accessibilityNodeInfo.setText(md6.M0(2131754793, null));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, md6.M0(2131747349, null)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, md6.M0(2131754813, null)));
    }
}
