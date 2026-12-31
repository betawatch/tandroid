// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ktf extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mtf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ktf(mtf mtfVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = mtfVar;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.a;
        mtf mtfVar = this.b;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setVisibleToUser(mtfVar.E0);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                VoIPServiceState sharedState = VoIPService.getSharedState();
                CharSequence text = mtfVar.I.getText();
                if (sharedState != null && !TextUtils.isEmpty(text)) {
                    StringBuilder sb = new StringBuilder(text);
                    sb.append(", ");
                    if (sharedState.getPrivateCall() == null || !sharedState.getPrivateCall().video) {
                        sb.append(rf6.M0(2131742708, null));
                    } else {
                        sb.append(rf6.M0(2131742705, null));
                    }
                    long callDuration = sharedState.getCallDuration();
                    if (callDuration > 0) {
                        sb.append(", ");
                        sb.append(rf6.z((int) (callDuration / 1000)));
                    }
                    accessibilityNodeInfo.setText(sb);
                    break;
                }
                break;
        }
    }
}
