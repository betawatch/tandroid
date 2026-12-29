// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class p2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ p2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.a2();
                break;
            case 1:
                v4bVar.onBackPressed();
                break;
            case 2:
                o41 Q = v4bVar.U0().Q(R.raw.timer_toast, 24, fj6.M0(2131749637, null));
                u3b.a(Q);
                Q.j();
                break;
            case 3:
                Bundle bundle = new Bundle();
                long j = v4bVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == t9f.h(v4bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                v4b.h2(new ProfileActivity(bundle, null));
                break;
            default:
                new vp2(v4bVar.getContext()).show();
                break;
        }
    }
}
