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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j00(Context context, ewb ewbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = ewbVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        kz4 kz4Var;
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
                o00 o00Var = (o00) obj3;
                ewb ewbVar = (ewb) obj2;
                g25 g25Var = (g25) obj;
                kz4 kz4Var2 = o00Var.d2;
                if (kz4Var2 != null && !kz4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == djc.h(o00Var.a).e()) && (arrayList = (kz4Var = o00Var.d2).h) != null) {
                        new v00(context2, ewbVar, j2, kz4Var.d, arrayList, g25Var, false).show();
                    } else {
                        new l00(context2, o00Var.a, o00Var.d2.d, null, j2, g25Var, false, false).show();
                    }
                }
                o00Var.dismiss();
                break;
            case 1:
                v00 v00Var = (v00) obj3;
                d00 d00Var = new d00(context, (ewb) obj2, new c00(j, true, null), v00Var.U1);
                d00Var.show();
                d00Var.e2 = (g25) obj;
                v00Var.dismiss();
                break;
            case 2:
                new v00(this.c, (ewb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final rca rcaVar = (rca) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = rcaVar.P1;
                mca mcaVar = rcaVar.k2;
                l61 l61Var = rcaVar.f2;
                if (!l61Var.R) {
                    byte b3 = 5;
                    if (rcaVar.U1 != null) {
                        d00 d00Var2 = new d00(context, rcaVar.H0, new c00(j, rcaVar.h2, rcaVar.T0()), rcaVar.U1);
                        d00Var2.show();
                        d00Var2.e2 = runnable;
                        am.w1(mcaVar);
                        rcaVar.dismiss();
                        if (!rcaVar.o2) {
                            am.g3(new ica(rcaVar, b3), 500L);
                            break;
                        }
                    } else {
                        l61Var.setLoading(true);
                        int emojiPadding = mcaVar.b.getEmojiPadding();
                        vv3 vv3Var = mcaVar.b;
                        if (emojiPadding > 0) {
                            vv3Var.m(true);
                        } else if (vv3Var.w) {
                            vv3Var.l();
                        }
                        final byte b4 = 0;
                        if (starGift != null) {
                            o5b.v(i, false).g(rcaVar.T1, rcaVar.h2, rcaVar.i2, rcaVar.Q1, rcaVar.T0(), new gca(rcaVar, b2));
                            break;
                        } else {
                            r15 r15Var = rcaVar.V1;
                            final TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(rcaVar.Q1));
                            if (X1 == null) {
                                l61Var.setLoading(false);
                                break;
                            } else {
                                if (rcaVar.j2) {
                                    TLObject tLObject2 = r15Var.c;
                                    TLObject tLObject3 = r15Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                xo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, rcaVar.T0(), new zv0(rcaVar, (byte) 13), new yn9(rcaVar, X1, (byte) 5), new ox9(rcaVar, (byte) 5));
                                                break;
                                            } else {
                                                o5b.v(i, false).e(rcaVar.Q1, tL_premiumGiftCodeOption, rcaVar.T0(), new qkc() { // from class: hca
                                                    @Override // qkc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b2;
                                                        TLRPC.User user = X1;
                                                        rca rcaVar2 = rcaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = rcaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    am.w1(rcaVar2.k2);
                                                                    rcaVar2.dismiss();
                                                                    am.g3(new ox8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(rcaVar2.E, rcaVar2.H0).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str)).j();
                                                                }
                                                                rcaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = rcaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    am.w1(rcaVar2.k2);
                                                                    rcaVar2.dismiss();
                                                                    am.g3(new ox8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(rcaVar2.E, rcaVar2.H0).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str)).j();
                                                                }
                                                                rcaVar2.f2.setLoading(false);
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
                                                    if (mj0.h().j() && r15Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = li7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = r15Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        mj0.h().c(r15Var.a.store_product, new cx(rcaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new fv8(rcaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 9));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new ica(rcaVar, b4);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        v11.u(launchActivity, r15Var.a.bot_url);
                                                        rcaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                o5b.v(i, false).e(rcaVar.Q1, tL_premiumGiftOption, rcaVar.T0(), new qkc() { // from class: hca
                                                    @Override // qkc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b4;
                                                        TLRPC.User user = X1;
                                                        rca rcaVar2 = rcaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = rcaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    am.w1(rcaVar2.k2);
                                                                    rcaVar2.dismiss();
                                                                    am.g3(new ox8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(rcaVar2.E, rcaVar2.H0).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str)).j();
                                                                }
                                                                rcaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = rcaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    am.w1(rcaVar2.k2);
                                                                    rcaVar2.dismiss();
                                                                    am.g3(new ox8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(rcaVar2.E, rcaVar2.H0).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str)).j();
                                                                }
                                                                rcaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = r15Var.b;
                                if (tLObject == null && (tLObject = r15Var.a) == null) {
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

    public /* synthetic */ j00(wz0 wz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = wz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
