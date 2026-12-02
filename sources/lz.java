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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lz(Context context, atb atbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = atbVar;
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
        yx4 yx4Var;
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
                qz qzVar = (qz) obj3;
                atb atbVar = (atb) obj2;
                sz4 sz4Var = (sz4) obj;
                yx4 yx4Var2 = qzVar.d2;
                if (yx4Var2 != null && !yx4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == dgc.h(qzVar.a).e()) && (arrayList = (yx4Var = qzVar.d2).h) != null) {
                        new yz(context2, atbVar, j2, yx4Var.d, arrayList, sz4Var, false).show();
                    } else {
                        new nz(context2, qzVar.a, qzVar.d2.d, null, j2, sz4Var, false, false).show();
                    }
                }
                qzVar.dismiss();
                break;
            case 1:
                yz yzVar = (yz) obj3;
                fz fzVar = new fz(context, (atb) obj2, new ez(j, true, null), yzVar.U1);
                fzVar.show();
                fzVar.e2 = (sz4) obj;
                yzVar.dismiss();
                break;
            case 2:
                new yz(this.c, (atb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final w9a w9aVar = (w9a) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = w9aVar.P1;
                r9a r9aVar = w9aVar.k2;
                o51 o51Var = w9aVar.f2;
                if (!o51Var.R) {
                    if (w9aVar.U1 != null) {
                        fz fzVar2 = new fz(context, w9aVar.H0, new ez(j, w9aVar.h2, w9aVar.T0()), w9aVar.U1);
                        fzVar2.show();
                        fzVar2.e2 = runnable;
                        gl.u1(r9aVar);
                        w9aVar.dismiss();
                        if (!w9aVar.o2) {
                            gl.e3(new n9a(w9aVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        o51Var.setLoading(true);
                        int emojiPadding = r9aVar.b.getEmojiPadding();
                        tu3 tu3Var = r9aVar.b;
                        if (emojiPadding > 0) {
                            tu3Var.m(true);
                        } else if (tu3Var.w) {
                            tu3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            j2b.v(i, false).g(w9aVar.T1, w9aVar.h2, w9aVar.i2, w9aVar.Q1, w9aVar.T0(), new l9a(w9aVar, b2));
                            break;
                        } else {
                            dz4 dz4Var = w9aVar.V1;
                            final TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(w9aVar.Q1));
                            if (X1 == null) {
                                o51Var.setLoading(false);
                                break;
                            } else {
                                if (w9aVar.j2) {
                                    TLObject tLObject2 = dz4Var.c;
                                    TLObject tLObject3 = dz4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                zn0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, w9aVar.T0(), new cv0(w9aVar, (byte) 12), new zv9(w9aVar, X1, (byte) 3), new lm9(w9aVar, (byte) 6));
                                                break;
                                            } else {
                                                j2b.v(i, false).e(w9aVar.Q1, tL_premiumGiftCodeOption, w9aVar.T0(), new ohc() { // from class: m9a
                                                    @Override // ohc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        w9a w9aVar2 = w9aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = w9aVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    gl.u1(w9aVar2.k2);
                                                                    w9aVar2.dismiss();
                                                                    gl.e3(new pu8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(w9aVar2.E, w9aVar2.H0).Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, str)).j();
                                                                }
                                                                w9aVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = w9aVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    gl.u1(w9aVar2.k2);
                                                                    w9aVar2.dismiss();
                                                                    gl.e3(new pu8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(w9aVar2.E, w9aVar2.H0).Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, str)).j();
                                                                }
                                                                w9aVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!r11.b()) {
                                                    if (ni0.h().j() && dz4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = fg7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = dz4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        ni0.h().c(dz4Var.a.store_product, new fw(w9aVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new es8(w9aVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new n9a(w9aVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        y01.u(launchActivity, dz4Var.a.bot_url);
                                                        w9aVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                j2b.v(i, false).e(w9aVar.Q1, tL_premiumGiftOption, w9aVar.T0(), new ohc() { // from class: m9a
                                                    @Override // ohc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        w9a w9aVar2 = w9aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = w9aVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    gl.u1(w9aVar2.k2);
                                                                    w9aVar2.dismiss();
                                                                    gl.e3(new pu8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(w9aVar2.E, w9aVar2.H0).Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, str)).j();
                                                                }
                                                                w9aVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = w9aVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    gl.u1(w9aVar2.k2);
                                                                    w9aVar2.dismiss();
                                                                    gl.e3(new pu8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(w9aVar2.E, w9aVar2.H0).Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, str)).j();
                                                                }
                                                                w9aVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = dz4Var.b;
                                if (tLObject == null && (tLObject = dz4Var.a) == null) {
                                    o51Var.setLoading(false);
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

    public /* synthetic */ lz(zy0 zy0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = zy0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
