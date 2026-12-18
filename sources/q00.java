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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q00(Context context, f6c f6cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = f6cVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0113  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        e45 e45Var;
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
                v00 v00Var = (v00) obj3;
                f6c f6cVar = (f6c) obj2;
                a75 a75Var = (a75) obj;
                e45 e45Var2 = v00Var.g2;
                if (e45Var2 != null && !e45Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == ztc.h(v00Var.a).e()) && (arrayList = (e45Var = v00Var.g2).h) != null) {
                        new c10(context2, f6cVar, j2, e45Var.d, arrayList, a75Var, false).show();
                    } else {
                        new s00(context2, v00Var.a, v00Var.g2.d, null, j2, a75Var, false, false).show();
                    }
                }
                v00Var.dismiss();
                break;
            case 1:
                c10 c10Var = (c10) obj3;
                k00 k00Var = new k00(context, (f6c) obj2, new j00(j, true, null), c10Var.X1);
                k00Var.show();
                k00Var.h2 = (a75) obj;
                c10Var.dismiss();
                break;
            case 2:
                new c10(this.c, (f6c) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final wla wlaVar = (wla) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = wlaVar.S1;
                rla rlaVar = wlaVar.n2;
                f71 f71Var = wlaVar.i2;
                if (!f71Var.U) {
                    if (wlaVar.X1 != null) {
                        k00 k00Var2 = new k00(context, wlaVar.K0, new j00(j, wlaVar.k2, wlaVar.T0()), wlaVar.X1);
                        k00Var2.show();
                        k00Var2.h2 = runnable;
                        cm.w1(rlaVar);
                        wlaVar.dismiss();
                        if (!wlaVar.r2) {
                            cm.g3(new nla(wlaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        f71Var.setLoading(true);
                        int emojiPadding = rlaVar.b.getEmojiPadding();
                        zy3 zy3Var = rlaVar.b;
                        if (emojiPadding > 0) {
                            zy3Var.m(true);
                        } else if (zy3Var.w) {
                            zy3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            afb.v(i, false).g(wlaVar.W1, wlaVar.k2, wlaVar.l2, wlaVar.T1, wlaVar.T0(), new lla(wlaVar, b2));
                            break;
                        } else {
                            m65 m65Var = wlaVar.Y1;
                            final TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(wlaVar.T1));
                            if (X1 == null) {
                                f71Var.setLoading(false);
                                break;
                            } else {
                                if (wlaVar.m2) {
                                    TLObject tLObject2 = m65Var.c;
                                    TLObject tLObject3 = m65Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                np0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, wlaVar.T0(), new nw0(wlaVar, (byte) 13), new tv9(wlaVar, X1, (byte) 6), new nx9(wlaVar, (byte) 6));
                                                break;
                                            } else {
                                                afb.v(i, false).e(wlaVar.T1, tL_premiumGiftCodeOption, wlaVar.T0(), new rvc() { // from class: mla
                                                    @Override // rvc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        wla wlaVar2 = wlaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = wlaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    cm.w1(wlaVar2.n2);
                                                                    wlaVar2.dismiss();
                                                                    cm.g3(new o59(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d51(wlaVar2.H, wlaVar2.K0).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str)).j();
                                                                }
                                                                wlaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = wlaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    cm.w1(wlaVar2.n2);
                                                                    wlaVar2.dismiss();
                                                                    cm.g3(new o59(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d51(wlaVar2.H, wlaVar2.K0).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str)).j();
                                                                }
                                                                wlaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!g31.b()) {
                                                    if (yj0.h().j() && m65Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = ep7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = m65Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        yj0.h().c(m65Var.a.store_product, new fx(wlaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new nh8((Object) wlaVar, (Object) tL_inputStorePaymentGiftPremium, (Object) tL_payments_canPurchaseStore, (byte) 12));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.b1 = new nla(wlaVar, b3);
                                                            } else {
                                                                launchActivity.a1 = true;
                                                            }
                                                        }
                                                        l21.u(launchActivity, m65Var.a.bot_url);
                                                        wlaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                afb.v(i, false).e(wlaVar.T1, tL_premiumGiftOption, wlaVar.T0(), new rvc() { // from class: mla
                                                    @Override // rvc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        wla wlaVar2 = wlaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = wlaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    cm.w1(wlaVar2.n2);
                                                                    wlaVar2.dismiss();
                                                                    cm.g3(new o59(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d51(wlaVar2.H, wlaVar2.K0).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str)).j();
                                                                }
                                                                wlaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = wlaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    cm.w1(wlaVar2.n2);
                                                                    wlaVar2.dismiss();
                                                                    cm.g3(new o59(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d51(wlaVar2.H, wlaVar2.K0).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str)).j();
                                                                }
                                                                wlaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = m65Var.b;
                                if (tLObject == null && (tLObject = m65Var.a) == null) {
                                    f71Var.setLoading(false);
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

    public /* synthetic */ q00(k01 k01Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = k01Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
