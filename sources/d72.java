// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d72 extends t7 {
    public final /* synthetic */ byte C0;
    public final /* synthetic */ nu7 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d72(FrameLayout frameLayout, Context context, s6 s6Var, ewb ewbVar, byte b) {
        super(context, s6Var, 0, 0, false, ewbVar);
        this.C0 = b;
        this.D0 = (nu7) frameLayout;
    }

    @Override // t7, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        nu7 nu7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) nu7Var).O.getText());
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((kx4) nu7Var).E.getText());
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((zyb) nu7Var).h.getText());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d72(zyb zybVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = zybVar;
    }
}
