// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class itf extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ itf(ktf ktfVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ktfVar;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.a;
        ktf ktfVar = this.b;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setVisibleToUser(ktfVar.E0);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                VoIPServiceState sharedState = VoIPService.getSharedState();
                CharSequence text = ktfVar.I.getText();
                if (sharedState != null && !TextUtils.isEmpty(text)) {
                    StringBuilder sb = new StringBuilder(text);
                    sb.append(", ");
                    if (sharedState.getPrivateCall() == null || !sharedState.getPrivateCall().video) {
                        sb.append(md6.M0(2131742646, null));
                    } else {
                        sb.append(md6.M0(2131742643, null));
                    }
                    long callDuration = sharedState.getCallDuration();
                    if (callDuration > 0) {
                        sb.append(", ");
                        sb.append(md6.z((int) (callDuration / 1000)));
                    }
                    accessibilityNodeInfo.setText(sb);
                    break;
                }
                break;
        }
    }
}
