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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o10(Context context, bqd bqdVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = bqdVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        c55 c55Var;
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
                bqd bqdVar = (bqd) obj2;
                c85 c85Var = (c85) obj;
                c55 c55Var2 = t10Var.g2;
                if (c55Var2 != null && !c55Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == aee.h(t10Var.a).e()) && (arrayList = (c55Var = t10Var.g2).h) != null) {
                        new a20(context2, bqdVar, j2, c55Var.d, arrayList, c85Var, false).show();
                    } else {
                        new q10(context2, t10Var.a, t10Var.g2.d, null, j2, c85Var, false, false).show();
                    }
                }
                t10Var.dismiss();
                break;
            case 1:
                a20 a20Var = (a20) obj3;
                i10 i10Var = new i10(context, (bqd) obj2, new h10(j, true, null), a20Var.X1);
                i10Var.show();
                i10Var.h2 = (c85) obj;
                a20Var.dismiss();
                break;
            case 2:
                new a20(this.c, (bqd) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final fma fmaVar = (fma) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i = fmaVar.S1;
                ama amaVar = fmaVar.n2;
                y71 y71Var = fmaVar.i2;
                if (!y71Var.U) {
                    if (fmaVar.X1 != null) {
                        i10 i10Var2 = new i10(context, fmaVar.K0, new h10(j, fmaVar.k2, fmaVar.U0()), fmaVar.X1);
                        i10Var2.show();
                        i10Var2.h2 = runnable;
                        an.x1(amaVar);
                        fmaVar.dismiss();
                        if (!fmaVar.r2) {
                            an.i3(new wla(fmaVar, (byte) 5), 500L);
                            break;
                        }
                    } else {
                        y71Var.setLoading(true);
                        int emojiPadding = amaVar.b.getEmojiPadding();
                        a04 a04Var = amaVar.b;
                        if (emojiPadding > 0) {
                            a04Var.m(true);
                        } else if (a04Var.w) {
                            a04Var.l();
                        }
                        final byte b3 = 0;
                        if (starGift != null) {
                            tfb.v(i, false).g(fmaVar.W1, fmaVar.k2, fmaVar.l2, fmaVar.T1, fmaVar.U0(), new ula(fmaVar, b2));
                            break;
                        } else {
                            o75 o75Var = fmaVar.Y1;
                            final TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(fmaVar.T1));
                            if (b22 == null) {
                                y71Var.setLoading(false);
                                break;
                            } else {
                                if (fmaVar.m2) {
                                    TLObject tLObject2 = o75Var.c;
                                    TLObject tLObject3 = o75Var.d;
                                    if (tLObject2 != null || tLObject3 != null) {
                                        if (tLObject2 != null) {
                                            tLObject = tLObject2;
                                        } else if (tLObject3 != null) {
                                            tLObject = tLObject3;
                                        }
                                        byte b4 = 8;
                                        if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency)) {
                                                jq0.m(new ArrayList(Arrays.asList(b22)), tL_premiumGiftCodeOption, null, fmaVar.U0(), new hx0(fmaVar, (byte) 13), new qt9(fmaVar, b22, (byte) 8), new sw9(fmaVar, (byte) 7));
                                                break;
                                            } else {
                                                tfb.v(i, false).e(fmaVar.T1, tL_premiumGiftCodeOption, fmaVar.U0(), new xfe() { // from class: vla
                                                    @Override // xfe
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b2;
                                                        TLRPC.User user = b22;
                                                        fma fmaVar2 = fmaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = fmaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    an.x1(fmaVar2.n2);
                                                                    fmaVar2.dismiss();
                                                                    an.i3(new y59(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new w51(fmaVar2.H, fmaVar2.K0).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fmaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = fmaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    an.x1(fmaVar2.n2);
                                                                    fmaVar2.dismiss();
                                                                    an.i3(new y59(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new w51(fmaVar2.H, fmaVar2.K0).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fmaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else if (tLObject instanceof TLRPC.TL_premiumGiftOption) {
                                            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject;
                                            if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                                if (!z31.b()) {
                                                    if (vk0.h().j() && o75Var.h != null) {
                                                        TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = new TLRPC.TL_inputStorePaymentGiftPremium();
                                                        tL_inputStorePaymentGiftPremium.user_id = wp7.w1(i).u1(b22);
                                                        tL_inputStorePaymentGiftPremium.currency = o75Var.h.a().c;
                                                        tL_inputStorePaymentGiftPremium.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_inputStorePaymentGiftPremium.currency)) * (r2.b / 1000000.0d));
                                                        vk0.h().c(o75Var.a.store_product, new ey(fmaVar, (byte) 16));
                                                        jbd jbdVar = new jbd();
                                                        jbdVar.purpose = tL_inputStorePaymentGiftPremium;
                                                        ConnectionsManager.getInstance(i).sendRequest(jbdVar, new l39(fmaVar, tL_inputStorePaymentGiftPremium, jbdVar, b4));
                                                        break;
                                                    }
                                                } else {
                                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                                    if (launchActivity != null) {
                                                        Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                        if (parse.getHost().equals("t.me")) {
                                                            if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                                launchActivity.b1 = new wla(fmaVar, b3);
                                                            } else {
                                                                launchActivity.a1 = true;
                                                            }
                                                        }
                                                        f31.u(launchActivity, o75Var.a.bot_url);
                                                        fmaVar.dismiss();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                tfb.v(i, false).e(fmaVar.T1, tL_premiumGiftOption, fmaVar.U0(), new xfe() { // from class: vla
                                                    @Override // xfe
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b5 = b3;
                                                        TLRPC.User user = b22;
                                                        fma fmaVar2 = fmaVar;
                                                        Boolean bool = (Boolean) obj4;
                                                        String str = (String) obj5;
                                                        switch (b5) {
                                                            case 0:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable2 = fmaVar2.a2;
                                                                    if (runnable2 != null) {
                                                                        runnable2.run();
                                                                    }
                                                                    an.x1(fmaVar2.n2);
                                                                    fmaVar2.dismiss();
                                                                    an.i3(new y59(user, (byte) 2), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new w51(fmaVar2.H, fmaVar2.K0).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fmaVar2.i2.setLoading(false);
                                                                break;
                                                            default:
                                                                if (bool.booleanValue()) {
                                                                    Runnable runnable3 = fmaVar2.a2;
                                                                    if (runnable3 != null) {
                                                                        runnable3.run();
                                                                    }
                                                                    an.x1(fmaVar2.n2);
                                                                    fmaVar2.dismiss();
                                                                    an.i3(new y59(user, (byte) 3), 250L);
                                                                } else if (!TextUtils.isEmpty(str)) {
                                                                    new w51(fmaVar2.H, fmaVar2.K0).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str)).j();
                                                                }
                                                                fmaVar2.i2.setLoading(false);
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        }
                                    }
                                }
                                tLObject = o75Var.b;
                                if (tLObject == null && (tLObject = o75Var.a) == null) {
                                    y71Var.setLoading(false);
                                    break;
                                }
                                byte b42 = 8;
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
