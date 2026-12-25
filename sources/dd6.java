// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ mc6 h;

    public /* synthetic */ dd6(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, mc6 mc6Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = mc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b61 b0;
        int i;
        int i2;
        byte b = this.a;
        mc6 mc6Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (tL_error != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = b61.b0(T);
                            i = R.raw.fire_on;
                            i2 = 2131743329;
                        } else {
                            b0 = b61.b0(T);
                            i = R.raw.error;
                            i2 = 2131743330;
                        }
                        yw2.v(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    cq7.w1(launchActivity.S).p4(tL_payments_uniqueStarGift.users, false);
                    cq7.w1(launchActivity.S).i4(tL_payments_uniqueStarGift.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        ndb ndbVar = new ndb(launchActivity, this.d, 0L, null, null);
                        ndbVar.m2(str, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 == null) {
                            ndbVar.show();
                        } else if (T2.getLastStoryViewer() == null || !T2.getLastStoryViewer().N0) {
                            T2.showDialog(ndbVar);
                        } else {
                            T2.getLastStoryViewer().t(ndbVar);
                        }
                    }
                }
                try {
                    mc6Var.run();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
                break;
            default:
                String str3 = LaunchActivity.I1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    cq7.w1(this.d).o4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.u0(new wx1(bundle));
                } else {
                    StringBuilder p = k09.p("cant import contact token. token=", str, " err=");
                    p.append(tL_error == null ? null : tL_error.text);
                    rk4.d(p.toString());
                    bxb.v(null, 2131747703, b61.b0((e) y50.g(1, launchActivity2.h0)), null);
                }
                try {
                    mc6Var.run();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
        }
    }

    public /* synthetic */ dd6(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, mc6 mc6Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = mc6Var;
    }
}
