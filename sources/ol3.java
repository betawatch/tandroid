// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.TextureView;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol3 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ol3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0193  */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        jt9 jt9Var;
        fj0 fj0Var;
        wue wueVar;
        wue wueVar2;
        int i;
        s8d f;
        byte b = this.a;
        byte b2 = 2;
        int i2 = 0;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ul3) obj2).M((s8d) obj);
                break;
            case 1:
                gg7.w1(((bm3) obj2).T).L3(null, (s8d) obj, null, 0, null, false, false);
                break;
            case 2:
                s8d s8dVar = (s8d) obj;
                e1a e1aVar = (e1a) ((in3) obj2);
                sk3 sk3Var = e1aVar.O0;
                if (s8dVar != null) {
                    jl3 jl3Var = sk3Var.P0;
                    if (jl3Var != null) {
                        jl3Var.n3();
                    }
                    gg7.w1(sk3Var.N0).L3(null, s8dVar, null, 0, null, false, false);
                    e1aVar.Q(s8dVar.id, s8dVar);
                    break;
                }
                break;
            case 3:
                xo3 xo3Var = (xo3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (xo3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(xo3Var.C())) {
                            if (xo3Var.M == null) {
                                xo3Var.M = xo3Var.C();
                            }
                            xo3Var.H(false);
                            xo3Var.z(charSequence2);
                            xo3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    xo3Var.getClass();
                    break;
                }
                break;
            case 4:
                cs3 cs3Var = (cs3) obj2;
                bmf bmfVar = (bmf) obj;
                z77 z77Var = cs3Var.c;
                if (z77Var != null) {
                    z77Var.r0 = bmfVar;
                    MediaController.x().e0(cs3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                xx3 xx3Var = (xx3) obj2;
                if (xx3Var != null) {
                    xx3Var.run();
                    break;
                }
                break;
            case 7:
                p44 p44Var = (p44) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (p44Var.e ? 2 : p44Var.d ? 0 : 1)) {
                    p44Var.d = intValue == 0;
                    p44Var.e = intValue == 2;
                    eq0 eq0Var = p44Var.h;
                    if (eq0Var != null) {
                        eq0Var.a(Boolean.valueOf(p44Var.c), Boolean.valueOf(p44Var.d), Boolean.valueOf(p44Var.e));
                    }
                    if (p44Var.d && p44Var.getParentLayout() != null) {
                        for (e eVar : p44Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof jl3) {
                                ek3 ek3Var = ((jl3) eVar).K3;
                                if (ek3Var.c()) {
                                    ek3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((rj4) obj2).e.n0(true);
                break;
            case 9:
                xm4 xm4Var = (xm4) obj2;
                xm4Var.h(-1.0f);
                pm.i3(new hh4(xm4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((nw4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + pm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((yy4) obj2).F((TLObject) obj);
                break;
            case 12:
                d25 d25Var = (d25) obj2;
                List list = (List) obj;
                if (d25Var.getContext() != null && !d25Var.L) {
                    ArrayList c = fp0.c(1, list);
                    d25Var.T1 = c;
                    List d = fp0.d(c);
                    d25Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        d25Var.X0();
                        kgf kgfVar = d25Var.S1;
                        if (kgfVar != null) {
                            kgfVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((c25) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                aa5.m("approve session", str);
                ((o95) obj2).a(str);
                break;
            case 16:
                sa5 sa5Var = (sa5) obj2;
                sa5Var.w = sa5Var.d[((Integer) obj).intValue()];
                sa5Var.e0(true);
                break;
            case 17:
                ((gd5) obj2).c();
                break;
            case 18:
                ((qj5) obj2).c(true);
                break;
            case 19:
                zj5 zj5Var = (zj5) obj2;
                zj5Var.f = (ArrayList) obj;
                za zaVar = zj5Var.a;
                if (zaVar.K) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                jt5 jt5Var = (jt5) obj2;
                kga kgaVar = (kga) obj;
                cf9 cf9Var = jt5Var.a;
                if (kgaVar != null) {
                    float currentWeight = cf9Var.getCurrentWeight();
                    kgaVar.f = currentWeight;
                    double d2 = jt5Var.p;
                    if (d2 > 0.0d) {
                        kgaVar.f = (float) ((d2 / jt5Var.q) * currentWeight);
                    }
                    if (kgaVar.a.n() == 4) {
                        kgaVar.k *= kgaVar.f;
                    }
                }
                q38 painting = cf9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new m38(painting, kgaVar, b3));
                    break;
                }
                break;
            case 21:
                s sVar = (s) obj2;
                Long l = (Long) obj;
                kt9 kt9Var = sVar.W;
                if (kt9Var != null && (jt9Var = sVar.b0) != null && jt9Var.a == 3 && !sVar.t0 && !kt9Var.q()) {
                    int i3 = sVar.u2 + 1;
                    sVar.u2 = i3;
                    if (i3 > 8) {
                        float longValue = l.longValue() / 1000000.0f;
                        float f2 = sVar.t2;
                        if (f2 != 0.0f) {
                            longValue = of4.A(longValue, f2, 0.1f, f2);
                        }
                        sVar.t2 = longValue;
                        long j = (long) (longValue * 1000000.0f);
                        zr9 zr9Var = sVar.W.l.v;
                        if (zr9Var != null) {
                            zr9Var.Z1 = j;
                            break;
                        }
                    }
                }
                break;
            case 22:
                String str2 = LaunchActivity.I1;
                ((o46) obj2).run();
                break;
            case 23:
                ((z76) obj2).l1((HashMap) obj);
                break;
            case 24:
                p96 p96Var = (p96) obj2;
                Long l2 = (Long) obj;
                int i4 = p96Var.b;
                p96Var.c();
                s8d b22 = (l2 == null || l2.longValue() <= 0) ? null : gg7.w1(i4).b2(l2);
                if (b22 == null || !b22.bot) {
                    loa.v(null, 2131747670, p96.d(), null);
                    break;
                } else {
                    y3h.a(LaunchActivity.T(), i4, b22);
                    break;
                }
                break;
            case 25:
                ((ac6) obj2).k0();
                break;
            case 26:
                dl6 dl6Var = (dl6) obj2;
                String str3 = (String) obj;
                qe4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    dl6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                sl6 sl6Var = (sl6) obj2;
                List list2 = (List) obj;
                tl6 tl6Var = sl6Var.n0;
                if (sl6Var.o()) {
                    if (list2 != null) {
                        int i5 = 0;
                        while (i5 < list2.size()) {
                            fj0Var = ll4.a(sl6Var.getContext(), (glf) list2.get(i5));
                            String str4 = fj0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i6 = oc8.i(str4, false);
                                if (!TextUtils.isEmpty(i6)) {
                                    for (0; i < 4; i + 1) {
                                        zhf h = zhf.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == tl6Var.I && (f = h.f()) != null && i6.equals(oc8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (fj0Var == null) {
                                Context context = sl6Var.getContext();
                                wueVar = ((e) tl6Var).resourceProvider;
                                mqe mqeVar = new mqe(context, wueVar);
                                if (fj0Var.b != null) {
                                    mqeVar.g(rf6.M0(2131750446, null), fj0Var.b, null, null);
                                }
                                if (fj0Var.a >= 0) {
                                    mqeVar.g(rf6.M0(2131750443, null), rf6.a0(null, null, 2131750442, Integer.valueOf(fj0Var.a + 1)), null, null);
                                }
                                if (fj0Var.c != null) {
                                    mqeVar.g(rf6.M0(2131750444, null), fj0Var.c.startsWith("+") ? oc8.g().f(fj0Var.c) : fj0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(mqeVar, g2i.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                wueVar2 = ((e) tl6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, context);
                                alertDialog$Builder.a.V = rf6.M0(2131750440, null);
                                alertDialog$Builder.a.X = rf6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(rf6.M0(2131750445, null), new jk6(sl6Var, zArr, b2));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.setOnDismissListener(new vg(sl6Var, bfVar, zArr, (byte) 6));
                                sl6Var.j0 = bfVar;
                                bfVar.show();
                                break;
                            } else {
                                sl6Var.t(false);
                                break;
                            }
                        }
                    }
                    fj0Var = null;
                    if (fj0Var == null) {
                    }
                }
                break;
            case 28:
                y28 y28Var = (y28) obj2;
                TextureView textureView = (TextureView) obj;
                y28Var.B0 = textureView;
                if (textureView != null) {
                    y28Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                y87 y87Var = (y87) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = y87Var.e.a;
                tr1 tr1Var = y87Var.f;
                if (((v87) arrayList.get(tr1Var.getCurrentPosition())).a != num.intValue()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            if (((v87) arrayList.get(i7)).a == num.intValue()) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (tr1Var.getCurrentPosition() != i2) {
                        tr1Var.C(i2);
                        break;
                    }
                }
                break;
        }
    }
}
