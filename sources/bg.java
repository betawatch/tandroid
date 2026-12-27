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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg implements xfe {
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

    public /* synthetic */ bg(e31 e31Var, ds7 ds7Var, boolean z, boolean[] zArr, e eVar, TLRPC.Chat chat, Activity activity, int i, bqd bqdVar) {
        this.d = e31Var;
        this.e = ds7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = chat;
        this.i = activity;
        this.b = i;
        this.j = bqdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xfe
    public final void a(Object obj, Object obj2) {
        String str;
        hfc hfcVar;
        long j;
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
                ds7 ds7Var = (ds7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                TLRPC.Chat chat = (TLRPC.Chat) obj5;
                Activity activity = (Activity) obj4;
                bqd bqdVar = (bqd) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ((e31) obj9).c(false);
                TLRPC.User user2 = user instanceof TLRPC.TL_userEmpty ? null : user;
                if (user2 != null) {
                    og ogVar = new og((Object) activity, (Object) chat, (Object) user2, this.b, (Object) ds7Var, (Object) bqdVar, (byte) 0);
                    pg pgVar = new pg(ds7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && chat != null) {
                        Context context = eVar.getContext();
                        TLRPC.User f = aee.h(eVar.getCurrentAccount()).f();
                        boolean V = xg2.V(chat);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        vg0 vg0Var = new vg0(context);
                        je0 je0Var = new je0((bqd) null);
                        je0Var.q(f);
                        vg0Var.setRoundRadius(an.M(30.0f));
                        vg0Var.g(f, je0Var);
                        frameLayout.addView(vg0Var, hyg.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        hrd.s(imageView, fqd.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, hyg.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        lj ljVar = new lj(context);
                        je0 je0Var2 = new je0((bqd) null);
                        je0Var2.q(user2);
                        ljVar.setRoundRadius(an.M(30.0f));
                        ljVar.g(user2, je0Var2);
                        frameLayout.addView(ljVar, hyg.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        vg0 vg0Var2 = new vg0(context);
                        je0 je0Var3 = new je0((bqd) null);
                        je0Var3.p(chat);
                        vg0Var2.setRoundRadius(an.M(12.0f));
                        vg0Var2.g(chat, je0Var3);
                        frameLayout.addView(vg0Var2, hyg.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.P0 = -1.0f;
                        dfVar.Z = frameLayout;
                        dfVar.V = oo6.M0(V ? 2131748639 : 2131748631, null);
                        dfVar.X = an.X2(oo6.a0(null, null, V ? 2131748640 : 2131748632, nee.r(user2), chat.title));
                        alertDialog$Builder.g(oo6.M0(2131754163, null), new l0(ogVar, (byte) 13));
                        alertDialog$Builder.h(oo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(oo6.M0(V ? 2131748643 : 2131748629, null), new l0(pgVar, (byte) 14));
                        dfVar.show();
                        View d = dfVar.d(-1);
                        if (d instanceof TextView) {
                            hrd.X((TextView) d, fqd.k7, null);
                            break;
                        }
                    }
                } else {
                    ds7Var.p(z || zArr[0]);
                    break;
                }
                break;
            default:
                bf5 bf5Var = (bf5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                ze5 ze5Var = (ze5) obj7;
                we5 we5Var = (we5) obj6;
                we5 we5Var2 = (we5) obj5;
                a0f a0fVar = (a0f) obj4;
                de5 de5Var = (de5) obj3;
                qpc qpcVar = (qpc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (this.b == bf5Var.s) {
                    bf5Var.t = -1;
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else if (qpcVar != null) {
                        String a = ze5Var.a(qpcVar);
                        if (a == null) {
                            c F = c.F(bf5Var.a);
                            if (!F.K()) {
                                if (qpcVar.value + 5000000 <= F.C()) {
                                    oe5 oe5Var = new oe5(qpcVar.destination, qpcVar.value, qpcVar.body, null, 3);
                                    switch (we5Var.a) {
                                        case 2:
                                            hfcVar = hfc.c;
                                            break;
                                        default:
                                            hfcVar = hfc.a;
                                            break;
                                    }
                                    switch (we5Var2.a) {
                                        case 0:
                                            j = -(qpcVar.value - 1000000000);
                                            break;
                                        default:
                                            j = 0;
                                            break;
                                    }
                                    oe5Var.k = hfcVar;
                                    oe5Var.l = j;
                                    TL_wallet.walletStakingInfo walletstakinginfo = bf5Var.b;
                                    F.w0(oe5Var, de5Var, new ho7(bf5Var, walletstakinginfo, F, (byte) 22), new xe5(bf5Var, walletstakinginfo, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    de5Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                de5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            lk4.d("wallet staking: prepared value " + qpcVar.value + " refused");
                            de5Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        de5Var.a(str);
                        break;
                    } else {
                        fl7 fl7Var = new fl7((Object) bf5Var, (Object) tLMethod, (Object) ze5Var, (Object) we5Var, (Object) we5Var2, (Object) a0fVar, (byte) 12);
                        bf5Var.u = fl7Var;
                        an.i3(fl7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bg(bf5 bf5Var, int i, boolean z, TLMethod tLMethod, ze5 ze5Var, we5 we5Var, we5 we5Var2, a0f a0fVar, de5 de5Var) {
        this.d = bf5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = ze5Var;
        this.g = we5Var;
        this.h = we5Var2;
        this.i = a0fVar;
        this.j = de5Var;
    }
}
