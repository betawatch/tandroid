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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l00(Context context, k0c k0cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = k0cVar;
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
        h05 h05Var;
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
                q00 q00Var = (q00) obj3;
                k0c k0cVar = (k0c) obj2;
                g35 g35Var = (g35) obj;
                h05 h05Var2 = q00Var.d2;
                if (h05Var2 != null && !h05Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == znc.h(q00Var.a).e()) && (arrayList = (h05Var = q00Var.d2).h) != null) {
                        new x00(context2, k0cVar, j2, h05Var.d, arrayList, g35Var, false).show();
                    } else {
                        new n00(context2, q00Var.a, q00Var.d2.d, null, j2, g35Var, false, false).show();
                    }
                }
                q00Var.dismiss();
                break;
            case 1:
                x00 x00Var = (x00) obj3;
                f00 f00Var = new f00(context, (k0c) obj2, new e00(j, true, null), x00Var.U1);
                f00Var.show();
                f00Var.e2 = (g35) obj;
                x00Var.dismiss();
                break;
            case 2:
                new x00(this.c, (k0c) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final xfa xfaVar = (xfa) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = xfaVar.P1;
                sfa sfaVar = xfaVar.k2;
                l61 l61Var = xfaVar.f2;
                if (!l61Var.R) {
                    if (xfaVar.U1 != null) {
                        f00 f00Var2 = new f00(context, xfaVar.H0, new e00(j, xfaVar.h2, xfaVar.U0()), xfaVar.U1);
                        f00Var2.show();
                        f00Var2.e2 = runnable;
                        bm.x1(sfaVar);
                        xfaVar.dismiss();
                        if (!xfaVar.o2) {
                            bm.h3(new ofa(xfaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        l61Var.setLoading(true);
                        int emojiPadding = sfaVar.b.getEmojiPadding();
                        nw3 nw3Var = sfaVar.b;
                        if (emojiPadding > 0) {
                            nw3Var.m(true);
                        } else if (nw3Var.w) {
                            nw3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            a9b.v(i, false).g(xfaVar.T1, xfaVar.h2, xfaVar.i2, xfaVar.Q1, xfaVar.U0(), new mfa(xfaVar, b2));
                            break;
                        } else {
                            t25 t25Var = xfaVar.V1;
                            final TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(xfaVar.Q1));
                            if (Z1 == null) {
                                l61Var.setLoading(false);
                                break;
                            } else {
                                if (xfaVar.j2) {
                                    TLObject tLObject2 = t25Var.c;
                                    TLObject tLObject3 = t25Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                vo0.m(new ArrayList(Arrays.asList(Z1)), tL_premiumGiftCodeOption, null, xfaVar.U0(), new vv0(xfaVar, (byte) 13), new co9(xfaVar, Z1, (byte) 8), new gr9(xfaVar, (byte) 7));
                                                break;
                                            } else {
                                                a9b.v(i, false).e(xfaVar.Q1, tL_premiumGiftCodeOption, xfaVar.U0(), new vpc() { // from class: nfa
                                                    @Override // vpc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = Z1;
                                                        xfa xfaVar2 = xfaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = xfaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.x1(xfaVar2.k2);
                                                                    xfaVar2.dismiss();
                                                                    bm.h3(new m09(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new j41(xfaVar2.E, xfaVar2.H0).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
                                                                }
                                                                xfaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = xfaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.x1(xfaVar2.k2);
                                                                    xfaVar2.dismiss();
                                                                    bm.h3(new m09(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new j41(xfaVar2.E, xfaVar2.H0).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
                                                                }
                                                                xfaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!l21.b()) {
                                                    if (mj0.h().j() && t25Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = pk7.u1(i).s1(Z1);
                                                        tL_inputStorePaymentGiftPremium.currency = t25Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        mj0.h().c(t25Var.a.store_product, new dx(xfaVar, (byte) 16));
                                                        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                                                        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_canPurchaseStore, new lc8((Object) xfaVar, (Object) tL_inputStorePaymentGiftPremium, (Object) tLMethod_payments_canPurchaseStore, (byte) 12));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new ofa(xfaVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        s11.u(launchActivity, t25Var.a.bot_url);
                                                        xfaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                a9b.v(i, false).e(xfaVar.Q1, tL_premiumGiftOption, xfaVar.U0(), new vpc() { // from class: nfa
                                                    @Override // vpc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = Z1;
                                                        xfa xfaVar2 = xfaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = xfaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.x1(xfaVar2.k2);
                                                                    xfaVar2.dismiss();
                                                                    bm.h3(new m09(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new j41(xfaVar2.E, xfaVar2.H0).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
                                                                }
                                                                xfaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = xfaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.x1(xfaVar2.k2);
                                                                    xfaVar2.dismiss();
                                                                    bm.h3(new m09(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new j41(xfaVar2.E, xfaVar2.H0).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
                                                                }
                                                                xfaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = t25Var.b;
                                if (tLObject == null && (tLObject = t25Var.a) == null) {
                                    l61Var.setLoading(false);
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

    public /* synthetic */ l00(sz0 sz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = sz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
