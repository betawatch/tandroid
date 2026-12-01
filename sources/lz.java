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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lz(Context context, ysb ysbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = ysbVar;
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
        zx4 zx4Var;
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
                ysb ysbVar = (ysb) obj2;
                tz4 tz4Var = (tz4) obj;
                zx4 zx4Var2 = qzVar.d2;
                if (zx4Var2 != null && !zx4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == bgc.h(qzVar.a).e()) && (arrayList = (zx4Var = qzVar.d2).h) != null) {
                        new yz(context2, ysbVar, j2, zx4Var.d, arrayList, tz4Var, false).show();
                    } else {
                        new nz(context2, qzVar.a, qzVar.d2.d, null, j2, tz4Var, false, false).show();
                    }
                }
                qzVar.dismiss();
                break;
            case 1:
                yz yzVar = (yz) obj3;
                fz fzVar = new fz(context, (ysb) obj2, new ez(j, true, null), yzVar.U1);
                fzVar.show();
                fzVar.e2 = (tz4) obj;
                yzVar.dismiss();
                break;
            case 2:
                new yz(this.c, (ysb) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final v9a v9aVar = (v9a) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = v9aVar.P1;
                q9a q9aVar = v9aVar.k2;
                o51 o51Var = v9aVar.f2;
                if (!o51Var.R) {
                    if (v9aVar.U1 != null) {
                        fz fzVar2 = new fz(context, v9aVar.H0, new ez(j, v9aVar.h2, v9aVar.T0()), v9aVar.U1);
                        fzVar2.show();
                        fzVar2.e2 = runnable;
                        gl.u1(q9aVar);
                        v9aVar.dismiss();
                        if (!v9aVar.o2) {
                            gl.e3(new m9a(v9aVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        o51Var.setLoading(true);
                        int emojiPadding = q9aVar.b.getEmojiPadding();
                        uu3 uu3Var = q9aVar.b;
                        if (emojiPadding > 0) {
                            uu3Var.m(true);
                        } else if (uu3Var.w) {
                            uu3Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            i2b.v(i, false).g(v9aVar.T1, v9aVar.h2, v9aVar.i2, v9aVar.Q1, v9aVar.T0(), new k9a(v9aVar, b2));
                            break;
                        } else {
                            ez4 ez4Var = v9aVar.V1;
                            final TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(v9aVar.Q1));
                            if (X1 == null) {
                                o51Var.setLoading(false);
                                break;
                            } else {
                                if (v9aVar.j2) {
                                    TLObject tLObject2 = ez4Var.c;
                                    TLObject tLObject3 = ez4Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                zn0.m(new ArrayList(Arrays.asList(X1)), tL_premiumGiftCodeOption, null, v9aVar.T0(), new cv0(v9aVar, (byte) 12), new yv9(v9aVar, X1, (byte) 3), new km9(v9aVar, (byte) 6));
                                                break;
                                            } else {
                                                i2b.v(i, false).e(v9aVar.Q1, tL_premiumGiftCodeOption, v9aVar.T0(), new lhc() { // from class: l9a
                                                    @Override // lhc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = X1;
                                                        v9a v9aVar2 = v9aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = v9aVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    gl.u1(v9aVar2.k2);
                                                                    v9aVar2.dismiss();
                                                                    gl.e3(new ou8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(v9aVar2.E, v9aVar2.H0).Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                v9aVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = v9aVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    gl.u1(v9aVar2.k2);
                                                                    v9aVar2.dismiss();
                                                                    gl.e3(new ou8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(v9aVar2.E, v9aVar2.H0).Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                v9aVar2.f2.setLoading(false);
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
                                                    if (ni0.h().j() && ez4Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = fg7.s1(i).q1(X1);
                                                        tL_inputStorePaymentGiftPremium.currency = ez4Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        ni0.h().c(ez4Var.a.store_product, new fw(v9aVar, (byte) 16));
                                                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                                                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_canPurchaseStore, new cs8(v9aVar, tL_inputStorePaymentGiftPremium, tL_payments_canPurchaseStore, (byte) 8));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.Y0 = new m9a(v9aVar, b3);
                                                            } else {
                                                                launchActivity.X0 = true;
                                                            }
                                                        }
                                                        y01.u(launchActivity, ez4Var.a.bot_url);
                                                        v9aVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                i2b.v(i, false).e(v9aVar.Q1, tL_premiumGiftOption, v9aVar.T0(), new lhc() { // from class: l9a
                                                    @Override // lhc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = X1;
                                                        v9a v9aVar2 = v9aVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = v9aVar2.X1;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    gl.u1(v9aVar2.k2);
                                                                    v9aVar2.dismiss();
                                                                    gl.e3(new ou8(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(v9aVar2.E, v9aVar2.H0).Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                v9aVar2.f2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = v9aVar2.X1;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    gl.u1(v9aVar2.k2);
                                                                    v9aVar2.dismiss();
                                                                    gl.e3(new ou8(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new p31(v9aVar2.E, v9aVar2.H0).Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, str)).j();
                                                                }
                                                                v9aVar2.f2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = ez4Var.b;
                                if (tLObject == null && (tLObject = ez4Var.a) == null) {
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
