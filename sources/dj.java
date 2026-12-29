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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class dj implements nbf {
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

    public /* synthetic */ dj(e21 e21Var, tm7 tm7Var, boolean z, boolean[] zArr, e eVar, bxb bxbVar, Activity activity, int i, ule uleVar) {
        this.d = e21Var;
        this.e = tm7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = bxbVar;
        this.i = activity;
        this.b = i;
        this.j = uleVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nbf
    public final void a(Object obj, Object obj2) {
        String str;
        t4d t4dVar;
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
                tm7 tm7Var = (tm7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                bxb bxbVar = (bxb) obj5;
                Activity activity = (Activity) obj4;
                ule uleVar = (ule) obj3;
                k2d k2dVar = (k2d) obj;
                ((e21) obj9).c(false);
                k2d k2dVar2 = k2dVar instanceof t3d ? null : k2dVar;
                if (k2dVar2 != null) {
                    pg pgVar = new pg((Object) activity, (Object) bxbVar, (Object) k2dVar2, this.b, (Object) tm7Var, (Object) uleVar, (byte) 0);
                    rg rgVar = new rg(tm7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && bxbVar != null) {
                        Context context = eVar.getContext();
                        k2d f = t9f.h(eVar.getCurrentAccount()).f();
                        boolean V = qe2.V(bxbVar);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        cg0 cg0Var = new cg0(context);
                        sd0 sd0Var = new sd0((ule) null);
                        sd0Var.p(f);
                        cg0Var.setRoundRadius(nm.M(30.0f));
                        cg0Var.g(f, sd0Var);
                        frameLayout.addView(cg0Var, euh.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        ane.s(imageView, yle.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, euh.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        gj gjVar = new gj(context);
                        sd0 sd0Var2 = new sd0((ule) null);
                        sd0Var2.p(k2dVar2);
                        gjVar.setRoundRadius(nm.M(30.0f));
                        gjVar.g(k2dVar2, sd0Var2);
                        frameLayout.addView(gjVar, euh.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        cg0 cg0Var2 = new cg0(context);
                        sd0 sd0Var3 = new sd0((ule) null);
                        sd0Var3.o(bxbVar);
                        cg0Var2.setRoundRadius(nm.M(12.0f));
                        cg0Var2.g(bxbVar, sd0Var3);
                        frameLayout.addView(cg0Var2, euh.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.P0 = -1.0f;
                        zeVar.Z = frameLayout;
                        zeVar.V = fj6.M0(V ? 2131748636 : 2131748628, null);
                        zeVar.X = nm.X2(fj6.a0(null, null, V ? 2131748637 : 2131748629, faf.r(k2dVar2), bxbVar.title));
                        alertDialog$Builder.g(fj6.M0(2131754163, null), new l0(pgVar, (byte) 12));
                        alertDialog$Builder.h(fj6.M0(2131752532, null), null);
                        alertDialog$Builder.j(fj6.M0(V ? 2131748640 : 2131748626, null), new l0(rgVar, (byte) 13));
                        zeVar.show();
                        View d = zeVar.d(-1);
                        if (d instanceof TextView) {
                            ane.X((TextView) d, yle.k7, null);
                            break;
                        }
                    }
                } else {
                    tm7Var.n(z || zArr[0]);
                    break;
                }
                break;
            default:
                bb5 bb5Var = (bb5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                za5 za5Var = (za5) obj7;
                wa5 wa5Var = (wa5) obj6;
                ya5 ya5Var = (ya5) obj5;
                uvf uvfVar = (uvf) obj4;
                ca5 ca5Var = (ca5) obj3;
                bmd bmdVar = (bmd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (this.b == bb5Var.s) {
                    bb5Var.t = -1;
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else if (bmdVar != null) {
                        String a = za5Var.a(bmdVar);
                        if (a == null) {
                            c F = c.F(bb5Var.a);
                            if (!F.K()) {
                                if (bmdVar.value + 5000000 <= F.C()) {
                                    na5 na5Var = new na5(bmdVar.destination, bmdVar.value, bmdVar.body, null, 3);
                                    switch (wa5Var.a) {
                                        case 1:
                                            t4dVar = t4d.c;
                                            break;
                                        default:
                                            t4dVar = t4d.a;
                                            break;
                                    }
                                    long a2 = ya5Var.a(bmdVar);
                                    na5Var.k = t4dVar;
                                    na5Var.l = a2;
                                    TL_wallet.walletStakingInfo walletstakinginfo = bb5Var.b;
                                    F.w0(na5Var, ca5Var, new xi7(bb5Var, walletstakinginfo, F, (byte) 23), new va5(bb5Var, walletstakinginfo, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    ca5Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                ca5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            ug4.d("wallet staking: prepared value " + bmdVar.value + " refused");
                            ca5Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        ca5Var.a(str);
                        break;
                    } else {
                        qg7 qg7Var = new qg7((Object) bb5Var, (Object) tLMethod, (Object) za5Var, (Object) wa5Var, (Object) ya5Var, (Object) uvfVar, (byte) 12);
                        bb5Var.u = qg7Var;
                        nm.i3(qg7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dj(bb5 bb5Var, int i, boolean z, TLMethod tLMethod, za5 za5Var, wa5 wa5Var, ya5 ya5Var, uvf uvfVar, ca5 ca5Var) {
        this.d = bb5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = za5Var;
        this.g = wa5Var;
        this.h = ya5Var;
        this.i = uvfVar;
        this.j = ca5Var;
    }
}
