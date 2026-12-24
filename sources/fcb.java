// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ fcb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.a2();
                break;
            case 1:
                mebVar.onBackPressed();
                break;
            case 2:
                w51 Q = mebVar.U0().Q(R.raw.timer_toast, 24, xo6.M0(2131749638, null));
                ldb.a(Q);
                Q.j();
                break;
            case 3:
                Bundle bundle = new Bundle();
                long j = mebVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == hwc.h(mebVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                meb.h2(new ProfileActivity(bundle, null));
                break;
            default:
                new iq5(mebVar.getContext()).show();
                break;
        }
    }
}
