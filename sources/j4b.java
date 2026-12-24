// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ j4b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.a2();
                break;
            case 1:
                o6bVar.onBackPressed();
                break;
            case 2:
                b41 Q = o6bVar.U0().Q(R.raw.timer_toast, 24, wi6.M0(2131749671, null));
                n5b.a(Q);
                Q.j();
                break;
            case 3:
                Bundle bundle = new Bundle();
                long j = o6bVar.O1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == znc.h(o6bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                o6b.h2(new ProfileActivity(bundle, null));
                break;
            default:
                new uk5(o6bVar.getContext()).show();
                break;
        }
    }
}
