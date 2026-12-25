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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q10(Context context, z6c z6cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = z6cVar;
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
        g55 g55Var;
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
                z6c z6cVar = (z6c) obj2;
                g85 g85Var = (g85) obj;
                g55 g55Var2 = v10Var.g2;
                if (g55Var2 != null && !g55Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == yuc.h(v10Var.a).e()) && (arrayList = (g55Var = v10Var.g2).h) != null) {
                        new c20(context2, z6cVar, j2, g55Var.d, arrayList, g85Var, false).show();
                    } else {
                        new s10(context2, v10Var.a, v10Var.g2.d, null, j2, g85Var, false, false).show();
                    }
                }
                v10Var.dismiss();
                break;
            case 1:
                c20 c20Var = (c20) obj3;
                k10 k10Var = new k10(context, (z6c) obj2, new j10(j, true, null), c20Var.X1);
                k10Var.show();
                k10Var.h2 = (g85) obj;
                c20Var.dismiss();
                break;
            case 2:
                new c20(this.c, (z6c) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final nma nmaVar = (nma) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = nmaVar.S1;
                ima imaVar = nmaVar.n2;
                d81 d81Var = nmaVar.i2;
                if (!d81Var.U) {
                    if (nmaVar.X1 != null) {
                        k10 k10Var2 = new k10(context, nmaVar.K0, new j10(j, nmaVar.k2, nmaVar.U0()), nmaVar.X1);
                        k10Var2.show();
                        k10Var2.h2 = runnable;
                        cn.x1(imaVar);
                        nmaVar.dismiss();
                        if (!nmaVar.r2) {
                            cn.h3(new ema(nmaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        d81Var.setLoading(true);
                        int emojiPadding = imaVar.b.getEmojiPadding();
                        f04 f04Var = imaVar.b;
                        if (emojiPadding > 0) {
                            f04Var.m(true);
                        } else if (f04Var.w) {
                            f04Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            zfb.v(i, false).g(nmaVar.W1, nmaVar.k2, nmaVar.l2, nmaVar.T1, nmaVar.U0(), new cma(nmaVar, b2));
                            break;
                        } else {
                            s75 s75Var = nmaVar.Y1;
                            final TLRPC.User b22 = cq7.w1(i).b2(Long.valueOf(nmaVar.T1));
                            if (b22 == null) {
                                d81Var.setLoading(false);
                                break;
                            } else {
                                if (nmaVar.m2) {
                                    TLObject tLObject2 = s75Var.c;
                                    TLObject tLObject3 = s75Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                mq0.m(new ArrayList(Arrays.asList(b22)), tL_premiumGiftCodeOption, null, nmaVar.U0(), new lx0(nmaVar, (byte) 13), new ut9(nmaVar, b22, (byte) 8), new yw9(nmaVar, (byte) 7));
                                                break;
                                            } else {
                                                zfb.v(i, false).e(nmaVar.T1, tL_premiumGiftCodeOption, nmaVar.U0(), new vwc() { // from class: dma
                                                    @Override // vwc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = b22;
                                                        nma nmaVar2 = nmaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = nmaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    cn.x1(nmaVar2.n2);
                                                                    nmaVar2.dismiss();
                                                                    cn.h3(new d69(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b61(nmaVar2.H, nmaVar2.K0).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                nmaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = nmaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    cn.x1(nmaVar2.n2);
                                                                    nmaVar2.dismiss();
                                                                    cn.h3(new d69(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b61(nmaVar2.H, nmaVar2.K0).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                nmaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!e41.b()) {
                                                    if (yk0.h().j() && s75Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = cq7.w1(i).u1(b22);
                                                        tL_inputStorePaymentGiftPremium.currency = s75Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        yk0.h().c(s75Var.a.store_product, new gy(nmaVar, (byte) 16));
                                                        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                                                        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_canPurchaseStore, new q39(nmaVar, tL_inputStorePaymentGiftPremium, tLMethod_payments_canPurchaseStore, (byte) 9));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.b1 = new ema(nmaVar, b3);
                                                            } else {
                                                                launchActivity.a1 = true;
                                                            }
                                                        }
                                                        k31.u(launchActivity, s75Var.a.bot_url);
                                                        nmaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                zfb.v(i, false).e(nmaVar.T1, tL_premiumGiftOption, nmaVar.U0(), new vwc() { // from class: dma
                                                    @Override // vwc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = b22;
                                                        nma nmaVar2 = nmaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = nmaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    cn.x1(nmaVar2.n2);
                                                                    nmaVar2.dismiss();
                                                                    cn.h3(new d69(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b61(nmaVar2.H, nmaVar2.K0).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                nmaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = nmaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    cn.x1(nmaVar2.n2);
                                                                    nmaVar2.dismiss();
                                                                    cn.h3(new d69(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new b61(nmaVar2.H, nmaVar2.K0).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                nmaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = s75Var.b;
                                if (tLObject == null && (tLObject = s75Var.a) == null) {
                                    d81Var.setLoading(false);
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

    public /* synthetic */ q10(j11 j11Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = j11Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
