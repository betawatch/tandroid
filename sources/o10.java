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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o10(Context context, krd krdVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = krdVar;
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
        d55 d55Var;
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
                t10 t10Var = (t10) obj3;
                krd krdVar = (krd) obj2;
                d85 d85Var = (d85) obj;
                d55 d55Var2 = t10Var.g2;
                if (d55Var2 != null && !d55Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == mfe.h(t10Var.a).e()) && (arrayList = (d55Var = t10Var.g2).h) != null) {
                        new a20(context2, krdVar, j2, d55Var.d, arrayList, d85Var, false).show();
                    } else {
                        new q10(context2, t10Var.a, t10Var.g2.d, null, j2, d85Var, false, false).show();
                    }
                }
                t10Var.dismiss();
                break;
            case 1:
                a20 a20Var = (a20) obj3;
                i10 i10Var = new i10(context, (krd) obj2, new h10(j, true, null), a20Var.X1);
                i10Var.show();
                i10Var.h2 = (d85) obj;
                a20Var.dismiss();
                break;
            case 2:
                new a20(this.c, (krd) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final fna fnaVar = (fna) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = fnaVar.S1;
                ana anaVar = fnaVar.n2;
                z71 z71Var = fnaVar.i2;
                if (!z71Var.U) {
                    if (fnaVar.X1 != null) {
                        i10 i10Var2 = new i10(context, fnaVar.K0, new h10(j, fnaVar.k2, fnaVar.U0()), fnaVar.X1);
                        i10Var2.show();
                        i10Var2.h2 = runnable;
                        an.x1(anaVar);
                        fnaVar.dismiss();
                        if (!fnaVar.r2) {
                            an.i3(new wma(fnaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        z71Var.setLoading(true);
                        int emojiPadding = anaVar.b.getEmojiPadding();
                        b04 b04Var = anaVar.b;
                        if (emojiPadding > 0) {
                            b04Var.m(true);
                        } else if (b04Var.w) {
                            b04Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            sgb.v(i, false).g(fnaVar.W1, fnaVar.k2, fnaVar.l2, fnaVar.T1, fnaVar.U0(), new uma(fnaVar, b2));
                            break;
                        } else {
                            p75 p75Var = fnaVar.Y1;
                            final TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(fnaVar.T1));
                            if (b22 == null) {
                                z71Var.setLoading(false);
                                break;
                            } else {
                                if (fnaVar.m2) {
                                    TLObject tLObject2 = p75Var.c;
                                    TLObject tLObject3 = p75Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                jq0.m(new ArrayList(Arrays.asList(b22)), tL_premiumGiftCodeOption, null, fnaVar.U0(), new hx0(fnaVar, (byte) 13), new pu9(fnaVar, b22, (byte) 8), new rx9(fnaVar, (byte) 7));
                                                break;
                                            } else {
                                                sgb.v(i, false).e(fnaVar.T1, tL_premiumGiftCodeOption, fnaVar.U0(), new jhe() { // from class: vma
                                                    @Override // jhe
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b2;
                                                        TLRPC.User user = b22;
                                                        fna fnaVar2 = fnaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = fnaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    an.x1(fnaVar2.n2);
                                                                    fnaVar2.dismiss();
                                                                    an.i3(new x69(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new x51(fnaVar2.H, fnaVar2.K0).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fnaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = fnaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    an.x1(fnaVar2.n2);
                                                                    fnaVar2.dismiss();
                                                                    an.i3(new x69(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new x51(fnaVar2.H, fnaVar2.K0).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fnaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!a41.b()) {
                                                    if (vk0.h().j() && p75Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = kq7.w1(i).u1(b22);
                                                        tL_inputStorePaymentGiftPremium.currency = p75Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        vk0.h().c(p75Var.a.store_product, new ey(fnaVar, (byte) 16));
                                                        tcd tcdVar = new tcd();
                                                        tcdVar.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(tcdVar, new ui8((Object) fnaVar, (Object) tL_inputStorePaymentGiftPremium, (Object) tcdVar, (byte) 11));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.b1 = new wma(fnaVar, b3);
                                                            } else {
                                                                launchActivity.a1 = true;
                                                            }
                                                        }
                                                        g31.u(launchActivity, p75Var.a.bot_url);
                                                        fnaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                sgb.v(i, false).e(fnaVar.T1, tL_premiumGiftOption, fnaVar.U0(), new jhe() { // from class: vma
                                                    @Override // jhe
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        TLRPC.User user = b22;
                                                        fna fnaVar2 = fnaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = fnaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    an.x1(fnaVar2.n2);
                                                                    fnaVar2.dismiss();
                                                                    an.i3(new x69(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new x51(fnaVar2.H, fnaVar2.K0).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fnaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = fnaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    an.x1(fnaVar2.n2);
                                                                    fnaVar2.dismiss();
                                                                    an.i3(new x69(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new x51(fnaVar2.H, fnaVar2.K0).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fnaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = p75Var.b;
                                if (tLObject == null && (tLObject = p75Var.a) == null) {
                                    z71Var.setLoading(false);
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

    public /* synthetic */ o10(e11 e11Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = e11Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
