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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fj implements qjf {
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

    public /* synthetic */ fj(o11 o11Var, yf7 yf7Var, boolean z, boolean[] zArr, e eVar, jlb jlbVar, Activity activity, int i, ave aveVar) {
        this.d = o11Var;
        this.e = yf7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = jlbVar;
        this.i = activity;
        this.b = i;
        this.j = aveVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qjf
    public final void a(Object obj, Object obj2) {
        String str;
        dcd dcdVar;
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
                yf7 yf7Var = (yf7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                jlb jlbVar = (jlb) obj5;
                Activity activity = (Activity) obj4;
                ave aveVar = (ave) obj3;
                w8d w8dVar = (w8d) obj;
                ((o11) obj9).c(false);
                w8d w8dVar2 = w8dVar instanceof jad ? null : w8dVar;
                if (w8dVar2 != null) {
                    ug ugVar = new ug((Object) activity, (Object) jlbVar, (Object) w8dVar2, this.b, (Object) yf7Var, (Object) aveVar, (byte) 0);
                    vg vgVar = new vg(yf7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && jlbVar != null) {
                        Context context = eVar.getContext();
                        w8d f = yhf.h(eVar.getCurrentAccount()).f();
                        boolean V = lc2.V(jlbVar);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        vf0 vf0Var = new vf0(context);
                        md0 md0Var = new md0((ave) null);
                        md0Var.p(f);
                        vf0Var.setRoundRadius(pm.M(30.0f));
                        vf0Var.h(f, md0Var);
                        frameLayout.addView(vf0Var, f2i.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        fwe.s(imageView, eve.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, f2i.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        ij ijVar = new ij(context);
                        md0 md0Var2 = new md0((ave) null);
                        md0Var2.p(w8dVar2);
                        ijVar.setRoundRadius(pm.M(30.0f));
                        ijVar.h(w8dVar2, md0Var2);
                        frameLayout.addView(ijVar, f2i.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        vf0 vf0Var2 = new vf0(context);
                        md0 md0Var3 = new md0((ave) null);
                        md0Var3.o(jlbVar);
                        vf0Var2.setRoundRadius(pm.M(12.0f));
                        vf0Var2.h(jlbVar, md0Var3);
                        frameLayout.addView(vf0Var2, f2i.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.P0 = -1.0f;
                        bfVar.Z = frameLayout;
                        bfVar.V = md6.M0(V ? 2131748636 : 2131748628, null);
                        bfVar.X = pm.X2(md6.a0(null, null, V ? 2131748637 : 2131748629, hif.r(w8dVar2), jlbVar.title));
                        alertDialog$Builder.g(md6.M0(2131754163, null), new l0(ugVar, (byte) 12));
                        alertDialog$Builder.h(md6.M0(2131752532, null), null);
                        alertDialog$Builder.j(md6.M0(V ? 2131748640 : 2131748626, null), new l0(vgVar, (byte) 13));
                        bfVar.show();
                        View d = bfVar.d(-1);
                        if (d instanceof TextView) {
                            fwe.X((TextView) d, eve.k7, null);
                            break;
                        }
                    }
                } else {
                    yf7Var.o(z || zArr[0]);
                    break;
                }
                break;
            default:
                l65 l65Var = (l65) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                j65 j65Var = (j65) obj7;
                g65 g65Var = (g65) obj6;
                i65 i65Var = (i65) obj5;
                o3g o3gVar = (o3g) obj4;
                m55 m55Var = (m55) obj3;
                ivd ivdVar = (ivd) obj;
                bvb bvbVar = (bvb) obj2;
                if (this.b == l65Var.s) {
                    l65Var.t = -1;
                    if (bvbVar != null) {
                        str = bvbVar.text;
                    } else if (ivdVar != null) {
                        String a = j65Var.a(ivdVar);
                        if (a == null) {
                            c F = c.F(l65Var.a);
                            if (!F.K()) {
                                if (ivdVar.value + 5000000 <= F.C()) {
                                    x55 x55Var = new x55(ivdVar.destination, ivdVar.value, ivdVar.body, null, 3);
                                    switch (g65Var.a) {
                                        case 1:
                                            dcdVar = dcd.c;
                                            break;
                                        default:
                                            dcdVar = dcd.a;
                                            break;
                                    }
                                    long a2 = i65Var.a(ivdVar);
                                    x55Var.k = dcdVar;
                                    x55Var.l = a2;
                                    fvd fvdVar = l65Var.b;
                                    F.w0(x55Var, m55Var, new ec7(l65Var, fvdVar, F, (byte) 23), new f65(l65Var, fvdVar, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    m55Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                m55Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            xc4.d("wallet staking: prepared value " + ivdVar.value + " refused");
                            m55Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        m55Var.a(str);
                        break;
                    } else {
                        h97 h97Var = new h97((Object) l65Var, (Object) tLMethod, (Object) j65Var, (Object) g65Var, (Object) i65Var, (Object) o3gVar, (byte) 12);
                        l65Var.u = h97Var;
                        pm.i3(h97Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fj(l65 l65Var, int i, boolean z, TLMethod tLMethod, j65 j65Var, g65 g65Var, i65 i65Var, o3g o3gVar, m55 m55Var) {
        this.d = l65Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = j65Var;
        this.g = g65Var;
        this.h = i65Var;
        this.i = o3gVar;
        this.j = m55Var;
    }
}
