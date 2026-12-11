// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sy8 extends gma {
    public final /* synthetic */ ProfileActivity Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy8(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = profileActivity;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            am.g3(new bk8(this, vn6Var, i, (byte) 29), 250L);
        }
    }
}
