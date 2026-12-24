// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements dyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ cg(l31 l31Var, vs7 vs7Var, boolean z, boolean[] zArr, e eVar, TLRPC.Chat chat, Activity activity, int i, h8c h8cVar) {
        this.d = l31Var;
        this.e = vs7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = chat;
        this.i = activity;
        this.b = i;
        this.j = h8cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dyc
    public final void a(Object obj, Object obj2) {
        String str;
        byte b = this.a;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        boolean z = this.c;
        Object obj9 = this.d;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                vs7 vs7Var = (vs7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                TLRPC.Chat chat = (TLRPC.Chat) obj5;
                Activity activity = (Activity) obj4;
                h8c h8cVar = (h8c) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ((l31) obj9).c(false);
                TLRPC.User user2 = user instanceof TLRPC.TL_userEmpty ? null : user;
                if (user2 != null) {
                    pg pgVar = new pg((Object) activity, (Object) chat, (Object) user2, this.b, (Object) vs7Var, (Object) h8cVar, (byte) 0);
                    qg qgVar = new qg(vs7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && chat != null) {
                        Context context = eVar.getContext();
                        TLRPC.User f = hwc.h(eVar.getCurrentAccount()).f();
                        boolean V = hh2.V(chat);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        yg0 yg0Var = new yg0(context);
                        le0 le0Var = new le0((h8c) null);
                        le0Var.q(f);
                        yg0Var.setRoundRadius(cn.M(30.0f));
                        yg0Var.g(f, le0Var);
                        frameLayout.addView(yg0Var, mgf.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        n9c.s(imageView, l8c.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, mgf.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        mj mjVar = new mj(context);
                        le0 le0Var2 = new le0((h8c) null);
                        le0Var2.q(user2);
                        mjVar.setRoundRadius(cn.M(30.0f));
                        mjVar.g(user2, le0Var2);
                        frameLayout.addView(mjVar, mgf.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        yg0 yg0Var2 = new yg0(context);
                        le0 le0Var3 = new le0((h8c) null);
                        le0Var3.p(chat);
                        yg0Var2.setRoundRadius(cn.M(12.0f));
                        yg0Var2.g(chat, le0Var3);
                        frameLayout.addView(yg0Var2, mgf.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        ef efVar = alertDialog$Builder.a;
                        efVar.P0 = -1.0f;
                        efVar.Z = frameLayout;
                        efVar.V = xo6.M0(V ? 2131748636 : 2131748628, null);
                        efVar.X = cn.W2(xo6.a0(null, null, V ? 2131748637 : 2131748629, uwc.r(user2), chat.title));
                        alertDialog$Builder.g(xo6.M0(2131754163, null), new l0(pgVar, (byte) 13));
                        alertDialog$Builder.h(xo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(xo6.M0(V ? 2131748640 : 2131748626, null), new l0(qgVar, (byte) 14));
                        efVar.show();
                        View d = efVar.d(-1);
                        if (d instanceof TextView) {
                            n9c.X((TextView) d, l8c.k7, null);
                            break;
                        }
                    }
                } else {
                    vs7Var.p(z || zArr[0]);
                    break;
                }
                break;
            default:
                lf5 lf5Var = (lf5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                jf5 jf5Var = (jf5) obj7;
                hf5 hf5Var = (hf5) obj6;
                if5 if5Var = (if5) obj5;
                hid hidVar = (hid) obj4;
                je5 je5Var = (je5) obj3;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (this.b == lf5Var.n) {
                    lf5Var.o = -1;
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else if (walletstakingprepared != null) {
                        String a = jf5Var.a(walletstakingprepared);
                        if (a == null) {
                            c F = c.F(lf5Var.a);
                            if (!F.K()) {
                                if (walletstakingprepared.value + 5000000 <= F.C()) {
                                    we5 we5Var = new we5(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                                    TL_wallet.WalletStakingAction run = hf5Var.run();
                                    long a2 = if5Var.a(walletstakingprepared);
                                    we5Var.k = run;
                                    we5Var.l = a2;
                                    TL_wallet.walletStakingInfo walletstakinginfo = lf5Var.b;
                                    F.w0(we5Var, je5Var, new se(lf5Var, walletstakinginfo, F, (byte) 21), new ef5(lf5Var, walletstakinginfo, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    je5Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                je5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            tk4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            je5Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        je5Var.a(str);
                        break;
                    } else {
                        gm7 gm7Var = new gm7((Object) lf5Var, (Object) tLMethod, (Object) jf5Var, (Object) hf5Var, (Object) if5Var, (Object) hidVar, (byte) 12);
                        lf5Var.p = gm7Var;
                        cn.h3(gm7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cg(lf5 lf5Var, int i, boolean z, TLMethod tLMethod, jf5 jf5Var, hf5 hf5Var, if5 if5Var, hid hidVar, je5 je5Var) {
        this.d = lf5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = jf5Var;
        this.g = hf5Var;
        this.h = if5Var;
        this.i = hidVar;
        this.j = je5Var;
    }
}
