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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k00(Context context, iwb iwbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = iwbVar;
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
        mz4 mz4Var;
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
                iwb iwbVar = (iwb) obj2;
                g25 g25Var = (g25) obj;
                mz4 mz4Var2 = p00Var.d2;
                if (mz4Var2 != null && !mz4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == njc.h(p00Var.a).e()) && (arrayList = (mz4Var = p00Var.d2).h) != null) {
                        new w00(context2, iwbVar, j2, mz4Var.d, arrayList, g25Var, false).show();
                    } else {
                        new m00(context2, p00Var.a, p00Var.d2.d, null, j2, g25Var, false, false).show();
                    }
                }
                p00Var.dismiss();
                break;
            case 1:
                w00 w00Var = (w00) obj3;
                e00 e00Var = new e00(context, (iwb) obj2, new d00(j, true, null), w00Var.U1);
                e00Var.show();
                e00Var.e2 = (g25) obj;
                w00Var.dismiss();
                break;
            case 2:
                new w00(this.c, (iwb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final yca ycaVar = (yca) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = ycaVar.P1;
                tca tcaVar = ycaVar.k2;
                l61 l61Var = ycaVar.f2;
                if (!l61Var.R) {
                    byte b3 = 5;
                    if (ycaVar.U1 != null) {
                        e00 e00Var2 = new e00(context, ycaVar.H0, new d00(j, ycaVar.h2, ycaVar.T0()), ycaVar.U1);
                        e00Var2.show();
                        e00Var2.e2 = runnable;
                        bm.w1(tcaVar);
                        ycaVar.dismiss();
                        if (!ycaVar.o2) {
                            bm.g3(new pca(ycaVar, b3), 500L);
                            break;
                        }
                    } else {
                        l61Var.setLoading(true);
                        int emojiPadding = tcaVar.b.getEmojiPadding();
                        xv3 xv3Var = tcaVar.b;
                        if (emojiPadding > 0) {
                            xv3Var.m(true);
                        } else if (xv3Var.w) {
                            xv3Var.l();
                        }
                        final byte b4 = 0;
                        if (starGift != null) {
                            s5b.v(i, false).g(ycaVar.T1, ycaVar.h2, ycaVar.i2, ycaVar.Q1, ycaVar.T0(), new nca(ycaVar, b2));
                            break;
                        } else {
                            r15 r15Var = ycaVar.V1;
                            final TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(ycaVar.Q1));
                            if (X1 == null) {
                                l61Var.setLoading(false);
                                break;
                            } else {
                                if (ycaVar.j2) {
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
                                                wo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, ycaVar.T0(), new zv0(ycaVar, (byte) 12), new jp9(ycaVar, X1, (byte) 4), new xx9(ycaVar, (byte) 5));
                                                break;
                                            } else {
                                                s5b.v(i, false).e(ycaVar.Q1, tL_premiumGiftCodeOption, ycaVar.T0(), new zkc() { // from class: oca
                                                    @Override // zkc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b2;
                                                        TLRPC.User user = X1;
                                                        yca ycaVar2 = ycaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = ycaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(ycaVar2.k2);
                                                                    ycaVar2.dismiss();
                                                                    bm.g3(new xx8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(ycaVar2.E, ycaVar2.H0).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str)).j();
                                                                }
                                                                ycaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = ycaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(ycaVar2.k2);
                                                                    ycaVar2.dismiss();
                                                                    bm.g3(new xx8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(ycaVar2.E, ycaVar2.H0).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str)).j();
                                                                }
                                                                ycaVar2.f2.setLoading(false);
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
                                                    if (lj0.h().j() && r15Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = xi7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = r15Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        lj0.h().c(r15Var.a.store_product, new dx(ycaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new ov8(ycaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 9));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new pca(ycaVar, b4);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        v11.u(launchActivity, r15Var.a.bot_url);
                                                        ycaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                s5b.v(i, false).e(ycaVar.Q1, tL_premiumGiftOption, ycaVar.T0(), new zkc() { // from class: oca
                                                    @Override // zkc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b4;
                                                        TLRPC.User user = X1;
                                                        yca ycaVar2 = ycaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = ycaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(ycaVar2.k2);
                                                                    ycaVar2.dismiss();
                                                                    bm.g3(new xx8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(ycaVar2.E, ycaVar2.H0).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str)).j();
                                                                }
                                                                ycaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = ycaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(ycaVar2.k2);
                                                                    ycaVar2.dismiss();
                                                                    bm.g3(new xx8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(ycaVar2.E, ycaVar2.H0).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str)).j();
                                                                }
                                                                ycaVar2.f2.setLoading(false);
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

    public /* synthetic */ k00(wz0 wz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = wz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
