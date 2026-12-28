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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj implements w7f {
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

    public /* synthetic */ dj(d21 d21Var, ol7 ol7Var, boolean z, boolean[] zArr, e eVar, tub tubVar, Activity activity, int i, wie wieVar) {
        this.d = d21Var;
        this.e = ol7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = tubVar;
        this.i = activity;
        this.b = i;
        this.j = wieVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7f
    public final void a(Object obj, Object obj2) {
        String str;
        z1d z1dVar;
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
                ol7 ol7Var = (ol7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                tub tubVar = (tub) obj5;
                Activity activity = (Activity) obj4;
                wie wieVar = (wie) obj3;
                qzc qzcVar = (qzc) obj;
                ((d21) obj9).c(false);
                qzc qzcVar2 = qzcVar instanceof z0d ? null : qzcVar;
                if (qzcVar2 != null) {
                    pg pgVar = new pg((Object) activity, (Object) tubVar, (Object) qzcVar2, this.b, (Object) ol7Var, (Object) wieVar, (byte) 0);
                    rg rgVar = new rg(ol7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && tubVar != null) {
                        Context context = eVar.getContext();
                        qzc f = b6f.h(eVar.getCurrentAccount()).f();
                        boolean V = pe2.V(tubVar);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        cg0 cg0Var = new cg0(context);
                        sd0 sd0Var = new sd0((wie) null);
                        sd0Var.p(f);
                        cg0Var.setRoundRadius(nm.M(30.0f));
                        cg0Var.g(f, sd0Var);
                        frameLayout.addView(cg0Var, nqh.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        cke.s(imageView, aje.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, nqh.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        gj gjVar = new gj(context);
                        sd0 sd0Var2 = new sd0((wie) null);
                        sd0Var2.p(qzcVar2);
                        gjVar.setRoundRadius(nm.M(30.0f));
                        gjVar.g(qzcVar2, sd0Var2);
                        frameLayout.addView(gjVar, nqh.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        cg0 cg0Var2 = new cg0(context);
                        sd0 sd0Var3 = new sd0((wie) null);
                        sd0Var3.o(tubVar);
                        cg0Var2.setRoundRadius(nm.M(12.0f));
                        cg0Var2.g(tubVar, sd0Var3);
                        frameLayout.addView(cg0Var2, nqh.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.P0 = -1.0f;
                        zeVar.Z = frameLayout;
                        zeVar.V = ki6.M0(V ? 2131748639 : 2131748631, null);
                        zeVar.X = nm.X2(ki6.a0(null, null, V ? 2131748640 : 2131748632, n6f.r(qzcVar2), tubVar.title));
                        alertDialog$Builder.g(ki6.M0(2131754163, null), new l0(pgVar, (byte) 12));
                        alertDialog$Builder.h(ki6.M0(2131752532, null), null);
                        alertDialog$Builder.j(ki6.M0(V ? 2131748643 : 2131748629, null), new l0(rgVar, (byte) 13));
                        zeVar.show();
                        View d = zeVar.d(-1);
                        if (d instanceof TextView) {
                            cke.X((TextView) d, aje.k7, null);
                            break;
                        }
                    }
                } else {
                    ol7Var.n(z || zArr[0]);
                    break;
                }
                break;
            default:
                za5 za5Var = (za5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                xa5 xa5Var = (xa5) obj7;
                ua5 ua5Var = (ua5) obj6;
                ua5 ua5Var2 = (ua5) obj5;
                bsf bsfVar = (bsf) obj4;
                aa5 aa5Var = (aa5) obj3;
                hjd hjdVar = (hjd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (this.b == za5Var.s) {
                    za5Var.t = -1;
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else if (hjdVar != null) {
                        String a = xa5Var.a(hjdVar);
                        if (a == null) {
                            c F = c.F(za5Var.a);
                            if (!F.K()) {
                                if (hjdVar.value + 5000000 <= F.C()) {
                                    ma5 ma5Var = new ma5(hjdVar.destination, hjdVar.value, hjdVar.body, null, 3);
                                    switch (ua5Var.a) {
                                        case 2:
                                            z1dVar = z1d.c;
                                            break;
                                        default:
                                            z1dVar = z1d.a;
                                            break;
                                    }
                                    switch (ua5Var2.a) {
                                        case 0:
                                            j = -(hjdVar.value - 1000000000);
                                            break;
                                        default:
                                            j = 0;
                                            break;
                                    }
                                    ma5Var.k = z1dVar;
                                    ma5Var.l = j;
                                    TL_wallet.walletStakingInfo walletstakinginfo = za5Var.b;
                                    F.w0(ma5Var, aa5Var, new sh7(za5Var, walletstakinginfo, F, (byte) 22), new va5(za5Var, walletstakinginfo, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    aa5Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                aa5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            tg4.d("wallet staking: prepared value " + hjdVar.value + " refused");
                            aa5Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        aa5Var.a(str);
                        break;
                    } else {
                        jf7 jf7Var = new jf7((Object) za5Var, (Object) tLMethod, (Object) xa5Var, (Object) ua5Var, (Object) ua5Var2, (Object) bsfVar, (byte) 12);
                        za5Var.u = jf7Var;
                        nm.i3(jf7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dj(za5 za5Var, int i, boolean z, TLMethod tLMethod, xa5 xa5Var, ua5 ua5Var, ua5 ua5Var2, bsf bsfVar, aa5 aa5Var) {
        this.d = za5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = xa5Var;
        this.g = ua5Var;
        this.h = ua5Var2;
        this.i = bsfVar;
        this.j = aa5Var;
    }
}
