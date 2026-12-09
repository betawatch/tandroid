// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g72 extends t7 {
    public final /* synthetic */ byte C0;
    public final /* synthetic */ zu7 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g72(FrameLayout frameLayout, Context context, s6 s6Var, iwb iwbVar, byte b) {
        super(context, s6Var, 0, 0, false, iwbVar);
        this.C0 = b;
        this.D0 = (zu7) frameLayout;
    }

    @Override // t7, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        zu7 zu7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) zu7Var).O.getText());
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((mx4) zu7Var).E.getText());
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((dzb) zu7Var).h.getText());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g72(dzb dzbVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = dzbVar;
    }
}
