// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m56 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ g76 h;

    public /* synthetic */ m56(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, g76 g76Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = g76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m41 b0;
        int i;
        int i2;
        byte b = this.a;
        g76 g76Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (tL_error != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = m41.b0(S);
                            i = R.raw.fire_on;
                            i2 = 2131743468;
                        } else {
                            b0 = m41.b0(S);
                            i = R.raw.error;
                            i2 = 2131743469;
                        }
                        lu2.u(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    xi7.s1(launchActivity.P).k4(tL_payments_uniqueStarGift.users, false);
                    xi7.s1(launchActivity.P).d4(tL_payments_uniqueStarGift.chats, false);
                    e S2 = LaunchActivity.S();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        h3b h3bVar = new h3b(launchActivity, this.d, 0L, null, null);
                        h3bVar.h2(str, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (S2 == null) {
                            h3bVar.show();
                        } else if (S2.getLastStoryViewer() == null || !S2.getLastStoryViewer().K0) {
                            S2.showDialog(h3bVar);
                        } else {
                            S2.getLastStoryViewer().u(h3bVar);
                        }
                    }
                }
                try {
                    g76Var.run();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            default:
                String str3 = LaunchActivity.C1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    xi7.s1(this.d).j4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.t0(new kw1(bundle));
                } else {
                    StringBuilder p = js8.p("cant import contact token. token=", str, " err=");
                    p.append(tL_error == null ? null : tL_error.text);
                    mf4.d(p.toString());
                    kwb.x(null, 2131747804, m41.b0((e) k10.g(1, launchActivity2.e0)), null);
                }
                try {
                    g76Var.run();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
        }
    }

    public /* synthetic */ m56(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, g76 g76Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = g76Var;
    }
}
