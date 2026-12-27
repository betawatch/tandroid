// default package

import android.os.Bundle;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qj5 implements wl5 {
    public final /* synthetic */ nl5 a;

    public qj5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    public final void a(GroupCallMessage groupCallMessage) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        boolean z = R instanceof ProfileActivity;
        nl5 nl5Var = this.a;
        if (z && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            nl5Var.dismiss();
            return;
        }
        int B0 = nl5Var.B0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z2 = true;
        if (groupCallMessage.fromId == aee.h(nl5Var.m1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (B0 > 0 && B0 != Integer.MAX_VALUE) {
            z2 = false;
        }
        R.presentFragment(profileActivity, false, z2);
        nl5Var.dismiss();
    }
}
