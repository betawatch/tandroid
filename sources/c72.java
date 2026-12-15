// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c72 extends t7 {
    public final /* synthetic */ byte C0;
    public final /* synthetic */ qv7 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c72(FrameLayout frameLayout, Context context, s6 s6Var, cyb cybVar, byte b) {
        super(context, s6Var, 0, 0, false, cybVar);
        this.C0 = b;
        this.D0 = (qv7) frameLayout;
    }

    @Override // t7, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        qv7 qv7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) qv7Var).O.getText());
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((dy4) qv7Var).E.getText());
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((a1c) qv7Var).h.getText());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c72(a1c a1cVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = a1cVar;
    }
}
