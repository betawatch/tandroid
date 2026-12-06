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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e00(Context context, nvb nvbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = nvbVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        iz4 iz4Var;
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
                j00 j00Var = (j00) obj3;
                nvb nvbVar = (nvb) obj2;
                c15 c15Var = (c15) obj;
                iz4 iz4Var2 = j00Var.d2;
                if (iz4Var2 != null && !iz4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == uic.h(j00Var.a).e()) && (arrayList = (iz4Var = j00Var.d2).h) != null) {
                        new r00(context2, nvbVar, j2, iz4Var.d, arrayList, c15Var, false).show();
                    } else {
                        new g00(context2, j00Var.a, j00Var.d2.d, null, j2, c15Var, false, false).show();
                    }
                }
                j00Var.dismiss();
                break;
            case 1:
                r00 r00Var = (r00) obj3;
                yz yzVar = new yz(context, (nvb) obj2, new xz(j, true, null), r00Var.U1);
                yzVar.show();
                yzVar.e2 = (c15) obj;
                r00Var.dismiss();
                break;
            case 2:
                new r00(this.c, (nvb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final eca ecaVar = (eca) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = ecaVar.P1;
                zba zbaVar = ecaVar.k2;
                g61 g61Var = ecaVar.f2;
                if (!g61Var.R) {
                    byte b3 = 5;
                    if (ecaVar.U1 != null) {
                        yz yzVar2 = new yz(context, ecaVar.H0, new xz(j, ecaVar.h2, ecaVar.T0()), ecaVar.U1);
                        yzVar2.show();
                        yzVar2.e2 = runnable;
                        ul.v1(zbaVar);
                        ecaVar.dismiss();
                        if (!ecaVar.o2) {
                            ul.f3(new vba(ecaVar, b3), 500L);
                            break;
                        }
                    } else {
                        g61Var.setLoading(true);
                        int emojiPadding = zbaVar.b.getEmojiPadding();
                        tv3 tv3Var = zbaVar.b;
                        if (emojiPadding > 0) {
                            tv3Var.m(true);
                        } else if (tv3Var.w) {
                            tv3Var.l();
                        }
                        final byte b4 = 0;
                        if (starGift != null) {
                            x4b.v(i, false).g(ecaVar.T1, ecaVar.h2, ecaVar.i2, ecaVar.Q1, ecaVar.T0(), new tba(ecaVar, b2));
                            break;
                        } else {
                            n05 n05Var = ecaVar.V1;
                            final TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(ecaVar.Q1));
                            if (X1 == null) {
                                g61Var.setLoading(false);
                                break;
                            } else {
                                if (ecaVar.j2) {
                                    TLObject tLObject2 = n05Var.c;
                                    TLObject tLObject3 = n05Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                ro0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, ecaVar.T0(), new uv0(ecaVar, (byte) 12), new iy9(ecaVar, X1, (byte) 3), new ax9(ecaVar, (byte) 5));
                                                break;
                                            } else {
                                                x4b.v(i, false).e(ecaVar.Q1, tL_premiumGiftCodeOption, ecaVar.T0(), new fkc() { // from class: uba
                                                    @Override // fkc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b2;
                                                        TLRPC.User user = X1;
                                                        eca ecaVar2 = ecaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = ecaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    ul.v1(ecaVar2.k2);
                                                                    ecaVar2.dismiss();
                                                                    ul.f3(new rw8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new h41(ecaVar2.E, ecaVar2.H0).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str)).j();
                                                                }
                                                                ecaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = ecaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    ul.v1(ecaVar2.k2);
                                                                    ecaVar2.dismiss();
                                                                    ul.f3(new rw8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new h41(ecaVar2.E, ecaVar2.H0).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str)).j();
                                                                }
                                                                ecaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!j21.b()) {
                                                    if (gj0.h().j() && n05Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = qh7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = n05Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        gj0.h().c(n05Var.a.store_product, new yw(ecaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new ju8(ecaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new vba(ecaVar, b4);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        q11.u(launchActivity, n05Var.a.bot_url);
                                                        ecaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                x4b.v(i, false).e(ecaVar.Q1, tL_premiumGiftOption, ecaVar.T0(), new fkc() { // from class: uba
                                                    @Override // fkc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b4;
                                                        TLRPC.User user = X1;
                                                        eca ecaVar2 = ecaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = ecaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    ul.v1(ecaVar2.k2);
                                                                    ecaVar2.dismiss();
                                                                    ul.f3(new rw8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new h41(ecaVar2.E, ecaVar2.H0).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str)).j();
                                                                }
                                                                ecaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = ecaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    ul.v1(ecaVar2.k2);
                                                                    ecaVar2.dismiss();
                                                                    ul.f3(new rw8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new h41(ecaVar2.E, ecaVar2.H0).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str)).j();
                                                                }
                                                                ecaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = n05Var.b;
                                if (tLObject == null && (tLObject = n05Var.a) == null) {
                                    g61Var.setLoading(false);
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

    public /* synthetic */ e00(rz0 rz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = rz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
