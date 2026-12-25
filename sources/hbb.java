// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class hbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ hbb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.a2();
                break;
            case 1:
                ndbVar.onBackPressed();
                break;
            case 2:
                u51 Q = ndbVar.U0().Q(R.raw.timer_toast, 24, uo6.M0(2131749637, null));
                mcb.a(Q);
                Q.j();
                break;
            case 3:
                Bundle bundle = new Bundle();
                long j = ndbVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == yuc.h(ndbVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                ndb.h2(new ProfileActivity(bundle, null));
                break;
            default:
                new eq5(ndbVar.getContext()).show();
                break;
        }
    }
}
