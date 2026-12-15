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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k00(Context context, rxb rxbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = rxbVar;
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
        yz4 yz4Var;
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
                rxb rxbVar = (rxb) obj2;
                t25 t25Var = (t25) obj;
                yz4 yz4Var2 = p00Var.d2;
                if (yz4Var2 != null && !yz4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == wkc.h(p00Var.a).e()) && (arrayList = (yz4Var = p00Var.d2).h) != null) {
                        new w00(context2, rxbVar, j2, yz4Var.d, arrayList, t25Var, false).show();
                    } else {
                        new m00(context2, p00Var.a, p00Var.d2.d, null, j2, t25Var, false, false).show();
                    }
                }
                p00Var.dismiss();
                break;
            case 1:
                w00 w00Var = (w00) obj3;
                e00 e00Var = new e00(context, (rxb) obj2, new d00(j, true, null), w00Var.U1);
                e00Var.show();
                e00Var.e2 = (t25) obj;
                w00Var.dismiss();
                break;
            case 2:
                new w00(this.c, (rxb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final vda vdaVar = (vda) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = vdaVar.P1;
                qda qdaVar = vdaVar.k2;
                o61 o61Var = vdaVar.f2;
                if (!o61Var.R) {
                    if (vdaVar.U1 != null) {
                        e00 e00Var2 = new e00(context, vdaVar.H0, new d00(j, vdaVar.h2, vdaVar.T0()), vdaVar.U1);
                        e00Var2.show();
                        e00Var2.e2 = runnable;
                        bm.w1(qdaVar);
                        vdaVar.dismiss();
                        if (!vdaVar.o2) {
                            bm.g3(new mda(vdaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        o61Var.setLoading(true);
                        int emojiPadding = qdaVar.b.getEmojiPadding();
                        jw3 jw3Var = qdaVar.b;
                        if (emojiPadding > 0) {
                            jw3Var.m(true);
                        } else if (jw3Var.w) {
                            jw3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            a7b.v(i, false).g(vdaVar.T1, vdaVar.h2, vdaVar.i2, vdaVar.Q1, vdaVar.T0(), new kda(vdaVar, b2));
                            break;
                        } else {
                            f25 f25Var = vdaVar.V1;
                            final TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(vdaVar.Q1));
                            if (X1 == null) {
                                o61Var.setLoading(false);
                                break;
                            } else {
                                if (vdaVar.j2) {
                                    TLObject tLObject2 = f25Var.c;
                                    TLObject tLObject3 = f25Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                xo0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, vdaVar.T0(), new zv0(vdaVar, (byte) 13), new qo9(vdaVar, X1, (byte) 6), new kq9(vdaVar, (byte) 6));
                                                break;
                                            } else {
                                                a7b.v(i, false).e(vdaVar.Q1, tL_premiumGiftCodeOption, vdaVar.T0(), new jmc() { // from class: lda
                                                    @Override // jmc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        vda vdaVar2 = vdaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = vdaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(vdaVar2.k2);
                                                                    vdaVar2.dismiss();
                                                                    bm.g3(new oy8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(vdaVar2.E, vdaVar2.H0).Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                vdaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = vdaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(vdaVar2.k2);
                                                                    vdaVar2.dismiss();
                                                                    bm.g3(new oy8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(vdaVar2.E, vdaVar2.H0).Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                vdaVar2.f2.setLoading(false);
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
                                                    if (mj0.h().j() && f25Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = ij7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = f25Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        mj0.h().c(f25Var.a.store_product, new dx(vdaVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new ew8(vdaVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 9));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new mda(vdaVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        v11.u(launchActivity, f25Var.a.bot_url);
                                                        vdaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                a7b.v(i, false).e(vdaVar.Q1, tL_premiumGiftOption, vdaVar.T0(), new jmc() { // from class: lda
                                                    @Override // jmc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        vda vdaVar2 = vdaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = vdaVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    bm.w1(vdaVar2.k2);
                                                                    vdaVar2.dismiss();
                                                                    bm.g3(new oy8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(vdaVar2.E, vdaVar2.H0).Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                vdaVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = vdaVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    bm.w1(vdaVar2.k2);
                                                                    vdaVar2.dismiss();
                                                                    bm.g3(new oy8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new m41(vdaVar2.E, vdaVar2.H0).Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, str)).j();
                                                                }
                                                                vdaVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = f25Var.b;
                                if (tLObject == null && (tLObject = f25Var.a) == null) {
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
