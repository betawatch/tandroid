// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r16 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ hi5 h;

    public /* synthetic */ r16(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, hi5 hi5Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = hi5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d41 b0;
        int i;
        int i2;
        byte b = this.a;
        hi5 hi5Var = this.h;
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
                            b0 = d41.b0(S);
                            i = R.raw.fire_on;
                            i2 = 2131743503;
                        } else {
                            b0 = d41.b0(S);
                            i = R.raw.error;
                            i2 = 2131743504;
                        }
                        ht2.v(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    ye7.t1(launchActivity.P).k4(tL_payments_uniqueStarGift.users, false);
                    ye7.t1(launchActivity.P).d4(tL_payments_uniqueStarGift.chats, false);
                    e S2 = LaunchActivity.S();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        sxa sxaVar = new sxa(launchActivity, this.d, 0L, null, null);
                        sxaVar.n2(str, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (S2 == null) {
                            sxaVar.show();
                        } else if (S2.getLastStoryViewer() == null || !S2.getLastStoryViewer().K0) {
                            S2.showDialog(sxaVar);
                        } else {
                            S2.getLastStoryViewer().t(sxaVar);
                        }
                    }
                }
                try {
                    hi5Var.run();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            default:
                String str3 = LaunchActivity.C1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    ye7.t1(this.d).j4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.t0(new zv1(bundle));
                } else {
                    StringBuilder p = um8.p("cant import contact token. token=", str, " err=");
                    p.append(tL_error == null ? null : tL_error.text);
                    fd4.d(p.toString());
                    yqb.x(null, 2131747833, d41.b0((e) b10.g(1, launchActivity2.e0)), null);
                }
                try {
                    hi5Var.run();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
        }
    }

    public /* synthetic */ r16(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, hi5 hi5Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = hi5Var;
    }
}
