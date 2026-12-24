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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af implements vpc {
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

    public /* synthetic */ af(r11 r11Var, vm7 vm7Var, boolean z, boolean[] zArr, e eVar, TLRPC.Chat chat, Activity activity, int i, k0c k0cVar) {
        this.d = r11Var;
        this.e = vm7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = chat;
        this.i = activity;
        this.b = i;
        this.j = k0cVar;
    }

    @Override // vpc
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
        switch (b) {
            case 0:
                vm7 vm7Var = (vm7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                TLRPC.Chat chat = (TLRPC.Chat) obj5;
                Activity activity = (Activity) obj4;
                k0c k0cVar = (k0c) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ((r11) obj9).c(false);
                TLRPC.User user2 = user instanceof TLRPC.TL_userEmpty ? null : user;
                if (user2 != null) {
                    of ofVar = new of((Object) activity, (Object) chat, (Object) user2, this.b, (Object) vm7Var, (Object) k0cVar, (byte) 0);
                    pf pfVar = new pf(vm7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && chat != null) {
                        Context context = eVar.getContext();
                        TLRPC.User f = znc.h(eVar.getCurrentAccount()).f();
                        boolean V = bf2.V(chat);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        mf0 mf0Var = new mf0(context);
                        ad0 ad0Var = new ad0((k0c) null);
                        ad0Var.q(f);
                        mf0Var.setRoundRadius(bm.M(30.0f));
                        mf0Var.g(f, ad0Var);
                        frameLayout.addView(mf0Var, n6f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        r1c.s(imageView, p0c.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, n6f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        li liVar = new li(context);
                        ad0 ad0Var2 = new ad0((k0c) null);
                        ad0Var2.q(user2);
                        liVar.setRoundRadius(bm.M(30.0f));
                        liVar.g(user2, ad0Var2);
                        frameLayout.addView(liVar, n6f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        mf0 mf0Var2 = new mf0(context);
                        ad0 ad0Var3 = new ad0((k0c) null);
                        ad0Var3.p(chat);
                        mf0Var2.setRoundRadius(bm.M(12.0f));
                        mf0Var2.g(chat, ad0Var3);
                        frameLayout.addView(mf0Var2, n6f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        de deVar = alertDialog$Builder.a;
                        deVar.M0 = -1.0f;
                        deVar.W = frameLayout;
                        deVar.S = wi6.M0(V ? 2131748669 : 2131748661, null);
                        deVar.U = bm.W2(wi6.a0(null, null, V ? 2131748670 : 2131748662, moc.r(user2), chat.title));
                        alertDialog$Builder.g(wi6.M0(2131754195, null), new m0(ofVar, (byte) 11));
                        alertDialog$Builder.h(wi6.M0(2131752564, null), null);
                        alertDialog$Builder.j(wi6.M0(V ? 2131748673 : 2131748659, null), new m0(pfVar, (byte) 12));
                        deVar.show();
                        View d = deVar.d(-1);
                        if (d instanceof TextView) {
                            r1c.X((TextView) d, p0c.k7, null);
                            break;
                        }
                    }
                } else {
                    vm7Var.p(z || zArr[0]);
                    break;
                }
                break;
            default:
                u95 u95Var = (u95) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                s95 s95Var = (s95) obj7;
                q95 q95Var = (q95) obj6;
                r95 r95Var = (r95) obj5;
                r8d r8dVar = (r8d) obj4;
                w85 w85Var = (w85) obj3;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (this.b == u95Var.n) {
                    u95Var.o = -1;
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else if (walletstakingprepared != null) {
                        String a = s95Var.a(walletstakingprepared);
                        if (a == null) {
                            c F = c.F(u95Var.a);
                            if (!F.K()) {
                                if (walletstakingprepared.value + 5000000 <= F.C()) {
                                    h95 h95Var = new h95(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                                    TL_wallet.WalletStakingAction run = q95Var.run();
                                    long a2 = r95Var.a(walletstakingprepared);
                                    h95Var.k = run;
                                    h95Var.l = a2;
                                    TL_wallet.walletStakingInfo walletstakinginfo = u95Var.b;
                                    F.w0(h95Var, w85Var, new rd(u95Var, walletstakinginfo, F, (byte) 21), new pi4(u95Var, walletstakinginfo, (byte) 22));
                                    break;
                                } else {
                                    w85Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                w85Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            zf4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            w85Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        w85Var.a(str);
                        break;
                    } else {
                        gg7 gg7Var = new gg7((Object) u95Var, (Object) tLMethod, (Object) s95Var, (Object) q95Var, (Object) r95Var, (Object) r8dVar, (byte) 12);
                        u95Var.p = gg7Var;
                        bm.h3(gg7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ af(u95 u95Var, int i, boolean z, TLMethod tLMethod, s95 s95Var, q95 q95Var, r95 r95Var, r8d r8dVar, w85 w85Var) {
        this.d = u95Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = s95Var;
        this.g = q95Var;
        this.h = r95Var;
        this.i = r8dVar;
        this.j = w85Var;
    }
}
