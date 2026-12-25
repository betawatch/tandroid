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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements vwc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ cg(j31 j31Var, hs7 hs7Var, boolean z, boolean[] zArr, e eVar, TLRPC.Chat chat, Activity activity, int i, z6c z6cVar) {
        this.d = j31Var;
        this.e = hs7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = chat;
        this.i = activity;
        this.b = i;
        this.j = z6cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vwc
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
                hs7 hs7Var = (hs7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                TLRPC.Chat chat = (TLRPC.Chat) obj5;
                Activity activity = (Activity) obj4;
                z6c z6cVar = (z6c) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ((j31) obj9).c(false);
                TLRPC.User user2 = user instanceof TLRPC.TL_userEmpty ? null : user;
                if (user2 != null) {
                    pg pgVar = new pg((Object) activity, (Object) chat, (Object) user2, this.b, (Object) hs7Var, (Object) z6cVar, (byte) 0);
                    qg qgVar = new qg(hs7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && chat != null) {
                        Context context = eVar.getContext();
                        TLRPC.User f = yuc.h(eVar.getCurrentAccount()).f();
                        boolean V = fh2.V(chat);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        yg0 yg0Var = new yg0(context);
                        le0 le0Var = new le0((z6c) null);
                        le0Var.q(f);
                        yg0Var.setRoundRadius(cn.M(30.0f));
                        yg0Var.g(f, le0Var);
                        frameLayout.addView(yg0Var, eff.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        f8c.s(imageView, d7c.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, eff.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        mj mjVar = new mj(context);
                        le0 le0Var2 = new le0((z6c) null);
                        le0Var2.q(user2);
                        mjVar.setRoundRadius(cn.M(30.0f));
                        mjVar.g(user2, le0Var2);
                        frameLayout.addView(mjVar, eff.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        yg0 yg0Var2 = new yg0(context);
                        le0 le0Var3 = new le0((z6c) null);
                        le0Var3.p(chat);
                        yg0Var2.setRoundRadius(cn.M(12.0f));
                        yg0Var2.g(chat, le0Var3);
                        frameLayout.addView(yg0Var2, eff.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        ef efVar = alertDialog$Builder.a;
                        efVar.P0 = -1.0f;
                        efVar.Z = frameLayout;
                        efVar.V = uo6.M0(V ? 2131748639 : 2131748631, null);
                        efVar.X = cn.W2(uo6.a0(null, null, V ? 2131748640 : 2131748632, lvc.r(user2), chat.title));
                        alertDialog$Builder.g(uo6.M0(2131754163, null), new l0(pgVar, (byte) 13));
                        alertDialog$Builder.h(uo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(uo6.M0(V ? 2131748643 : 2131748629, null), new l0(qgVar, (byte) 14));
                        efVar.show();
                        View d = efVar.d(-1);
                        if (d instanceof TextView) {
                            f8c.X((TextView) d, d7c.k7, null);
                            break;
                        }
                    }
                } else {
                    hs7Var.p(z || zArr[0]);
                    break;
                }
                break;
            default:
                hf5 hf5Var = (hf5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                ff5 ff5Var = (ff5) obj7;
                df5 df5Var = (df5) obj6;
                ef5 ef5Var = (ef5) obj5;
                ygd ygdVar = (ygd) obj4;
                fe5 fe5Var = (fe5) obj3;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (this.b == hf5Var.n) {
                    hf5Var.o = -1;
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else if (walletstakingprepared != null) {
                        String a = ff5Var.a(walletstakingprepared);
                        if (a == null) {
                            c F = c.F(hf5Var.a);
                            if (!F.K()) {
                                if (walletstakingprepared.value + 5000000 <= F.C()) {
                                    se5 se5Var = new se5(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                                    TL_wallet.WalletStakingAction run = df5Var.run();
                                    long a2 = ef5Var.a(walletstakingprepared);
                                    se5Var.k = run;
                                    se5Var.l = a2;
                                    TL_wallet.walletStakingInfo walletstakinginfo = hf5Var.b;
                                    F.w0(se5Var, fe5Var, new se(hf5Var, walletstakinginfo, F, (byte) 21), new af5(hf5Var, walletstakinginfo, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    fe5Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                fe5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            rk4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            fe5Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        fe5Var.a(str);
                        break;
                    } else {
                        ol7 ol7Var = new ol7((Object) hf5Var, (Object) tLMethod, (Object) ff5Var, (Object) df5Var, (Object) ef5Var, (Object) ygdVar, (byte) 12);
                        hf5Var.p = ol7Var;
                        cn.h3(ol7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cg(hf5 hf5Var, int i, boolean z, TLMethod tLMethod, ff5 ff5Var, df5 df5Var, ef5 ef5Var, ygd ygdVar, fe5 fe5Var) {
        this.d = hf5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = ff5Var;
        this.g = df5Var;
        this.h = ef5Var;
        this.i = ygdVar;
        this.j = fe5Var;
    }
}
