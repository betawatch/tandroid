// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u82 extends t7 {
    public final /* synthetic */ byte F0;
    public final /* synthetic */ m28 G0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u82(FrameLayout frameLayout, Context context, s6 s6Var, bqd bqdVar, byte b) {
        super(context, s6Var, 0, 0, false, bqdVar);
        this.F0 = b;
        this.G0 = (m28) frameLayout;
    }

    @Override // t7, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        m28 m28Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) m28Var).R.getText());
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((b35) m28Var).H.getText());
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((atd) m28Var).h.getText());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u82(atd atdVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = atdVar;
    }
}
