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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k00(Context context, ayb aybVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = aybVar;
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
        b05 b05Var;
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
                ayb aybVar = (ayb) obj2;
                w25 w25Var = (w25) obj;
                b05 b05Var2 = p00Var.d2;
                if (b05Var2 != null && !b05Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == glc.h(p00Var.a).e()) && (arrayList = (b05Var = p00Var.d2).h) != null) {
                        new w00(context2, aybVar, j2, b05Var.d, arrayList, w25Var, false).show();
                    } else {
                        new m00(context2, p00Var.a, p00Var.d2.d, null, j2, w25Var, false, false).show();
                    }
                }
                p00Var.dismiss();
                break;
            case 1:
                w00 w00Var = (w00) obj3;
                e00 e00Var = new e00(context, (ayb) obj2, new d00(j, true, null), w00Var.U1);
                e00Var.show();
                e00Var.e2 = (w25) obj;
                w00Var.dismiss();
                break;
            case 2:
                new w00(this.c, (ayb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final zda zdaVar = (zda) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = zdaVar.P1;
                uda udaVar = zdaVar.k2;
                o61 o61Var = zdaVar.f2;
                if (!o61Var.R) {
                    if (zdaVar.U1 != null) {
                        e00 e00Var2 = new e00(context, zdaVar.H0, new d00(j, zdaVar.h2, zdaVar.T0()), zdaVar.U1);
                        e00Var2.show();
                        e00Var2.e2 = runnable;
                        bm.w1(udaVar);
                        zdaVar.dismiss();
                        if (!zdaVar.o2) {
                            bm.g3(new qda(zdaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        o61Var.setLoading(true);
                        int emojiPadding = udaVar.b.getEmojiPadding();
                        mw3 mw3Var = udaVar.b;
                        if (emojiPadding > 0) {
                            mw3Var.m(true);
                        } else if (mw3Var.w) {
                            mw3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            e7b.v(i, false).g(zdaVar.T1, zdaVar.h2, zdaVar.i2, zdaVar.Q1, zdaVar.T0(), new oda(zdaVar, b2));
                            break;
                        } else {
                            i25 i25Var = zdaVar.V1;
                            final TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(zdaVar.Q1));
                            if (X1 == null) {
                                o61Var.setLoading(false);
                                break;
                            } else {
                                if (zdaVar.j2) {
                                    TLObject tLObject2 = i25Var.c;
                                    TLObject tLObject3 = i25Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                xo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, zdaVar.T0(), new zv0(zdaVar, (byte) 13), new uo9(zdaVar, X1, (byte) 6), new ip9(zdaVar, (byte) 7));
                                                break;
                                            } else {
                                                e7b.v(i, false).e(zdaVar.Q1, tL_premiumGiftCodeOption, zdaVar.T0(), new smc() { // from class: pda
                                                    @Override // smc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        zda zdaVar2 = zdaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = zdaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(zdaVar2.k2);
                                                                    zdaVar2.dismiss();
                                                                    bm.g3(new ty8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(zdaVar2.E, zdaVar2.H0).Q(R.raw.error, 36, ii6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                zdaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = zdaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(zdaVar2.k2);
                                                                    zdaVar2.dismiss();
                                                                    bm.g3(new ty8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(zdaVar2.E, zdaVar2.H0).Q(R.raw.error, 36, ii6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                zdaVar2.f2.setLoading(false);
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
                                                    if (mj0.h().j() && i25Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = mj7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = i25Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        mj0.h().c(i25Var.a.store_product, new dx(zdaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new iw8(zdaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 9));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new qda(zdaVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        v11.u(launchActivity, i25Var.a.bot_url);
                                                        zdaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                e7b.v(i, false).e(zdaVar.Q1, tL_premiumGiftOption, zdaVar.T0(), new smc() { // from class: pda
                                                    @Override // smc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        zda zdaVar2 = zdaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = zdaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(zdaVar2.k2);
                                                                    zdaVar2.dismiss();
                                                                    bm.g3(new ty8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(zdaVar2.E, zdaVar2.H0).Q(R.raw.error, 36, ii6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                zdaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = zdaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(zdaVar2.k2);
                                                                    zdaVar2.dismiss();
                                                                    bm.g3(new ty8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(zdaVar2.E, zdaVar2.H0).Q(R.raw.error, 36, ii6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                zdaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = i25Var.b;
                                if (tLObject == null && (tLObject = i25Var.a) == null) {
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
