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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gj implements rjf {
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

    public /* synthetic */ gj(t11 t11Var, ni7 ni7Var, boolean z, boolean[] zArr, e eVar, iqb iqbVar, Activity activity, int i, wue wueVar) {
        this.d = t11Var;
        this.e = ni7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = iqbVar;
        this.i = activity;
        this.b = i;
        this.j = wueVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rjf
    public final void a(Object obj, Object obj2) {
        String str;
        zbd zbdVar;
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
                ni7 ni7Var = (ni7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                iqb iqbVar = (iqb) obj5;
                Activity activity = (Activity) obj4;
                wue wueVar = (wue) obj3;
                s8d s8dVar = (s8d) obj;
                ((t11) obj9).c(false);
                s8d s8dVar2 = s8dVar instanceof fad ? null : s8dVar;
                if (s8dVar2 != null) {
                    rg rgVar = new rg((Object) activity, (Object) iqbVar, (Object) s8dVar2, this.b, (Object) ni7Var, (Object) wueVar, (byte) 0);
                    sg sgVar = new sg(ni7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && iqbVar != null) {
                        Context context = eVar.getContext();
                        s8d f = zhf.h(eVar.getCurrentAccount()).f();
                        boolean V = gd2.V(iqbVar);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        wf0 wf0Var = new wf0(context);
                        nd0 nd0Var = new nd0((wue) null);
                        nd0Var.p(f);
                        wf0Var.setRoundRadius(pm.M(30.0f));
                        wf0Var.g(f, nd0Var);
                        frameLayout.addView(wf0Var, g2i.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        bwe.s(imageView, ave.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, g2i.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        ij ijVar = new ij(context);
                        nd0 nd0Var2 = new nd0((wue) null);
                        nd0Var2.p(s8dVar2);
                        ijVar.setRoundRadius(pm.M(30.0f));
                        ijVar.g(s8dVar2, nd0Var2);
                        frameLayout.addView(ijVar, g2i.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        wf0 wf0Var2 = new wf0(context);
                        nd0 nd0Var3 = new nd0((wue) null);
                        nd0Var3.o(iqbVar);
                        wf0Var2.setRoundRadius(pm.M(12.0f));
                        wf0Var2.g(iqbVar, nd0Var3);
                        frameLayout.addView(wf0Var2, g2i.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.P0 = -1.0f;
                        bfVar.Z = frameLayout;
                        bfVar.V = rf6.M0(V ? 2131748636 : 2131748628, null);
                        bfVar.X = pm.X2(rf6.a0(null, null, V ? 2131748637 : 2131748629, iif.r(s8dVar2), iqbVar.title));
                        alertDialog$Builder.g(rf6.M0(2131754163, null), new l0(rgVar, (byte) 12));
                        alertDialog$Builder.h(rf6.M0(2131752532, null), null);
                        alertDialog$Builder.j(rf6.M0(V ? 2131748640 : 2131748626, null), new l0(sgVar, (byte) 13));
                        bfVar.show();
                        View d = bfVar.d(-1);
                        if (d instanceof TextView) {
                            bwe.X((TextView) d, ave.k7, null);
                            break;
                        }
                    }
                } else {
                    ni7Var.s(z || zArr[0]);
                    break;
                }
                break;
            default:
                h85 h85Var = (h85) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                f85 f85Var = (f85) obj7;
                c85 c85Var = (c85) obj6;
                e85 e85Var = (e85) obj5;
                r3g r3gVar = (r3g) obj4;
                i75 i75Var = (i75) obj3;
                dvd dvdVar = (dvd) obj;
                jxb jxbVar = (jxb) obj2;
                if (this.b == h85Var.s) {
                    h85Var.t = -1;
                    if (jxbVar != null) {
                        str = jxbVar.text;
                    } else if (dvdVar != null) {
                        String a = f85Var.a(dvdVar);
                        if (a == null) {
                            c F = c.F(h85Var.a);
                            if (!F.K()) {
                                if (dvdVar.value + 5000000 <= F.C()) {
                                    t75 t75Var = new t75(dvdVar.destination, dvdVar.value, dvdVar.body, null, 3);
                                    switch (c85Var.a) {
                                        case 1:
                                            zbdVar = zbd.c;
                                            break;
                                        default:
                                            zbdVar = zbd.a;
                                            break;
                                    }
                                    long a2 = e85Var.a(dvdVar);
                                    t75Var.k = zbdVar;
                                    t75Var.l = a2;
                                    avd avdVar = h85Var.b;
                                    F.w0(t75Var, i75Var, new se7(h85Var, avdVar, F, (byte) 23), new b85(h85Var, avdVar, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    i75Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                i75Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            qe4.d("wallet staking: prepared value " + dvdVar.value + " refused");
                            i75Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        i75Var.a(str);
                        break;
                    } else {
                        vb7 vb7Var = new vb7((Object) h85Var, (Object) tLMethod, (Object) f85Var, (Object) c85Var, (Object) e85Var, (Object) r3gVar, (byte) 12);
                        h85Var.u = vb7Var;
                        pm.i3(vb7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ gj(h85 h85Var, int i, boolean z, TLMethod tLMethod, f85 f85Var, c85 c85Var, e85 e85Var, r3g r3gVar, i75 i75Var) {
        this.d = h85Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = f85Var;
        this.g = c85Var;
        this.h = e85Var;
        this.i = r3gVar;
        this.j = i75Var;
    }
}
