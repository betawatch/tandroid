// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jhf extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jhf(lhf lhfVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = lhfVar;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.a;
        lhf lhfVar = this.b;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setVisibleToUser(lhfVar.E0);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                VoIPServiceState sharedState = VoIPService.getSharedState();
                CharSequence text = lhfVar.I.getText();
                if (sharedState != null && !TextUtils.isEmpty(text)) {
                    StringBuilder sb = new StringBuilder(text);
                    sb.append(", ");
                    if (sharedState.getPrivateCall() == null || !sharedState.getPrivateCall().video) {
                        sb.append(ki6.M0(2131742745, null));
                    } else {
                        sb.append(ki6.M0(2131742742, null));
                    }
                    long callDuration = sharedState.getCallDuration();
                    if (callDuration > 0) {
                        sb.append(", ");
                        sb.append(ki6.z((int) (callDuration / 1000)));
                    }
                    accessibilityNodeInfo.setText(sb);
                    break;
                }
                break;
        }
    }
}
