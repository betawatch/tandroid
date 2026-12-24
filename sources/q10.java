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
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q10(Context context, h8c h8cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = h8cVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        i55 i55Var;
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
                v10 v10Var = (v10) obj3;
                h8c h8cVar = (h8c) obj2;
                i85 i85Var = (i85) obj;
                i55 i55Var2 = v10Var.g2;
                if (i55Var2 != null && !i55Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == hwc.h(v10Var.a).e()) && (arrayList = (i55Var = v10Var.g2).h) != null) {
                        new c20(context2, h8cVar, j2, i55Var.d, arrayList, i85Var, false).show();
                    } else {
                        new s10(context2, v10Var.a, v10Var.g2.d, null, j2, i85Var, false, false).show();
                    }
                }
                v10Var.dismiss();
                break;
            case 1:
                c20 c20Var = (c20) obj3;
                k10 k10Var = new k10(context, (h8c) obj2, new j10(j, true, null), c20Var.X1);
                k10Var.show();
                k10Var.h2 = (i85) obj;
                c20Var.dismiss();
                break;
            case 2:
                new c20(this.c, (h8c) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final nna nnaVar = (nna) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = nnaVar.S1;
                ina inaVar = nnaVar.n2;
                f81 f81Var = nnaVar.i2;
                if (!f81Var.U) {
                    if (nnaVar.X1 != null) {
                        k10 k10Var2 = new k10(context, nnaVar.K0, new j10(j, nnaVar.k2, nnaVar.U0()), nnaVar.X1);
                        k10Var2.show();
                        k10Var2.h2 = runnable;
                        cn.x1(inaVar);
                        nnaVar.dismiss();
                        if (!nnaVar.r2) {
                            cn.h3(new ena(nnaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        f81Var.setLoading(true);
                        int emojiPadding = inaVar.b.getEmojiPadding();
                        h04 h04Var = inaVar.b;
                        if (emojiPadding > 0) {
                            h04Var.m(true);
                        } else if (h04Var.w) {
                            h04Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            ygb.v(i, false).g(nnaVar.W1, nnaVar.k2, nnaVar.l2, nnaVar.T1, nnaVar.U0(), new cna(nnaVar, b2));
                            break;
                        } else {
                            v75 v75Var = nnaVar.Y1;
                            final TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(nnaVar.T1));
                            if (a2 == null) {
                                f81Var.setLoading(false);
                                break;
                            } else {
                                if (nnaVar.m2) {
                                    TLObject tLObject2 = v75Var.c;
                                    TLObject tLObject3 = v75Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                nq0.m(new ArrayList(Arrays.asList(a2)), tL_premiumGiftCodeOption, null, nnaVar.U0(), new mx0(nnaVar, (byte) 13), new vh9(nnaVar, a2, (byte) 9), new fz9(nnaVar, (byte) 6));
                                                break;
                                            } else {
                                                ygb.v(i, false).e(nnaVar.T1, tL_premiumGiftCodeOption, nnaVar.U0(), new dyc() { // from class: dna
                                                    @Override // dyc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = a2;
                                                        nna nnaVar2 = nnaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = nnaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    cn.x1(nnaVar2.n2);
                                                                    nnaVar2.dismiss();
                                                                    cn.h3(new c79(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d61(nnaVar2.H, nnaVar2.K0).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str)).j();
                                                                }
                                                                nnaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = nnaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    cn.x1(nnaVar2.n2);
                                                                    nnaVar2.dismiss();
                                                                    cn.h3(new c79(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d61(nnaVar2.H, nnaVar2.K0).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str)).j();
                                                                }
                                                                nnaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!g41.b()) {
                                                    if (yk0.h().j() && v75Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = pq7.v1(i).t1(a2);
                                                        tL_inputStorePaymentGiftPremium.currency = v75Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        yk0.h().c(v75Var.a.store_product, new gy(nnaVar, (byte) 16));
                                                        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                                                        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_canPurchaseStore, new zi8((Object) nnaVar, (Object) tL_inputStorePaymentGiftPremium, (Object) tLMethod_payments_canPurchaseStore, (byte) 12));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.b1 = new ena(nnaVar, b3);
                                                            } else {
                                                                launchActivity.a1 = true;
                                                            }
                                                        }
                                                        m31.u(launchActivity, v75Var.a.bot_url);
                                                        nnaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                ygb.v(i, false).e(nnaVar.T1, tL_premiumGiftOption, nnaVar.U0(), new dyc() { // from class: dna
                                                    @Override // dyc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = a2;
                                                        nna nnaVar2 = nnaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = nnaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    cn.x1(nnaVar2.n2);
                                                                    nnaVar2.dismiss();
                                                                    cn.h3(new c79(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d61(nnaVar2.H, nnaVar2.K0).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str)).j();
                                                                }
                                                                nnaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = nnaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    cn.x1(nnaVar2.n2);
                                                                    nnaVar2.dismiss();
                                                                    cn.h3(new c79(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new d61(nnaVar2.H, nnaVar2.K0).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str)).j();
                                                                }
                                                                nnaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = v75Var.b;
                                if (tLObject == null && (tLObject = v75Var.a) == null) {
                                    f81Var.setLoading(false);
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

    public /* synthetic */ q10(k11 k11Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = k11Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
