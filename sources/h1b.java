// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    public /* synthetic */ h1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                long j = h3bVar.O1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == njc.h(h3bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                h3b.b2(new ProfileActivity(bundle, null));
                break;
            case 1:
                h3bVar.onBackPressed();
                break;
            default:
                new kj5(h3bVar.getContext()).show();
                break;
        }
    }
}
