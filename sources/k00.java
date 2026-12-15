// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k00(Context context, cyb cybVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = cybVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        d05 d05Var;
        ArrayList arrayList;
        byte b = this.a;
        TLObject tLObject = null;
        Context context = this.c;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        final byte b2 = 1;
        switch (b) {
            case 0:
                p00 p00Var = (p00) obj3;
                cyb cybVar = (cyb) obj2;
                y25 y25Var = (y25) obj;
                d05 d05Var2 = p00Var.d2;
                if (d05Var2 != null && !d05Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == ilc.h(p00Var.a).e()) && (arrayList = (d05Var = p00Var.d2).h) != null) {
                        new w00(context2, cybVar, j2, d05Var.d, arrayList, y25Var, false).show();
                    } else {
                        new m00(context2, p00Var.a, p00Var.d2.d, null, j2, y25Var, false, false).show();
                    }
                }
                p00Var.dismiss();
                break;
            case 1:
                w00 w00Var = (w00) obj3;
                e00 e00Var = new e00(context, (cyb) obj2, new d00(j, true, null), w00Var.U1);
                e00Var.show();
                e00Var.e2 = (y25) obj;
                w00Var.dismiss();
                break;
            case 2:
                new w00(this.c, (cyb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final bea beaVar = (bea) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = beaVar.P1;
                wda wdaVar = beaVar.k2;
                o61 o61Var = beaVar.f2;
                if (!o61Var.R) {
                    if (beaVar.U1 != null) {
                        e00 e00Var2 = new e00(context, beaVar.H0, new d00(j, beaVar.h2, beaVar.T0()), beaVar.U1);
                        e00Var2.show();
                        e00Var2.e2 = runnable;
                        bm.w1(wdaVar);
                        beaVar.dismiss();
                        if (!beaVar.o2) {
                            bm.g3(new sda(beaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        o61Var.setLoading(true);
                        int emojiPadding = wdaVar.b.getEmojiPadding();
                        mw3 mw3Var = wdaVar.b;
                        if (emojiPadding > 0) {
                            mw3Var.m(true);
                        } else if (mw3Var.w) {
                            mw3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            g7b.v(i, false).g(beaVar.T1, beaVar.h2, beaVar.i2, beaVar.Q1, beaVar.T0(), new qda(beaVar, b2));
                            break;
                        } else {
                            k25 k25Var = beaVar.V1;
                            final TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(beaVar.Q1));
                            if (X1 == null) {
                                o61Var.setLoading(false);
                                break;
                            } else {
                                if (beaVar.j2) {
                                    TLObject tLObject2 = k25Var.c;
                                    TLObject tLObject3 = k25Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                xo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, beaVar.T0(), new zv0(beaVar, (byte) 13), new wo9(beaVar, X1, (byte) 6), new kp9(beaVar, (byte) 7));
                                                break;
                                            } else {
                                                g7b.v(i, false).e(beaVar.Q1, tL_premiumGiftCodeOption, beaVar.T0(), new vmc() { // from class: rda
                                                    @Override // vmc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        bea beaVar2 = beaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = beaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(beaVar2.k2);
                                                                    beaVar2.dismiss();
                                                                    bm.g3(new vy8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(beaVar2.E, beaVar2.H0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                beaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = beaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(beaVar2.k2);
                                                                    beaVar2.dismiss();
                                                                    bm.g3(new vy8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(beaVar2.E, beaVar2.H0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                beaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!o21.b()) {
                                                    if (mj0.h().j() && k25Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = oj7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = k25Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        mj0.h().c(k25Var.a.store_product, new dx(beaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new kw8(beaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 9));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new sda(beaVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        v11.u(launchActivity, k25Var.a.bot_url);
                                                        beaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                g7b.v(i, false).e(beaVar.Q1, tL_premiumGiftOption, beaVar.T0(), new vmc() { // from class: rda
                                                    @Override // vmc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        bea beaVar2 = beaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = beaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(beaVar2.k2);
                                                                    beaVar2.dismiss();
                                                                    bm.g3(new vy8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(beaVar2.E, beaVar2.H0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                beaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = beaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(beaVar2.k2);
                                                                    beaVar2.dismiss();
                                                                    bm.g3(new vy8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(beaVar2.E, beaVar2.H0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                beaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = k25Var.b;
                                if (tLObject == null && (tLObject = k25Var.a) == null) {
                                    o61Var.setLoading(false);
                                    break;
                                }
                                if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ k00(wz0 wz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = wz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
