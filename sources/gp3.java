// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp3 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gp3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d1, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019d  */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        hj0 hj0Var;
        f6c f6cVar;
        f6c f6cVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((mp3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                ep7.s1(((tp3) obj2).T).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                wda wdaVar = (wda) ((ar3) obj2);
                io3 io3Var = wdaVar.O0;
                if (user != null) {
                    bp3 bp3Var = io3Var.P0;
                    if (bp3Var != null) {
                        bp3Var.n3();
                    }
                    ep7.s1(io3Var.N0).H3(null, user, null, 0, null, false, false);
                    wdaVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                ns3 ns3Var = (ns3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (ns3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(ns3Var.B())) {
                            if (ns3Var.M == null) {
                                ns3Var.M = ns3Var.B();
                            }
                            ns3Var.G(false);
                            ns3Var.y(charSequence2);
                            ns3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    ns3Var.getClass();
                    break;
                }
                break;
            case 4:
                sv3 sv3Var = (sv3) obj2;
                byc bycVar = (byc) obj;
                ug7 ug7Var = sv3Var.c;
                if (ug7Var != null) {
                    ug7Var.r0 = bycVar;
                    MediaController.x().e0(sv3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                b24 b24Var = (b24) obj2;
                if (b24Var != null) {
                    b24Var.run();
                    break;
                }
                break;
            case 7:
                b94 b94Var = (b94) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (b94Var.e ? 2 : b94Var.d ? 0 : 1)) {
                    b94Var.d = intValue == 0;
                    b94Var.e = intValue == 2;
                    pq0 pq0Var = b94Var.h;
                    if (pq0Var != null) {
                        pq0Var.a(Boolean.valueOf(b94Var.c), Boolean.valueOf(b94Var.d), Boolean.valueOf(b94Var.e));
                    }
                    if (b94Var.d && b94Var.getParentLayout() != null) {
                        for (e eVar : b94Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof bp3) {
                                tn3 tn3Var = ((bp3) eVar).K3;
                                if (tn3Var.c()) {
                                    tn3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((zo4) obj2).e.n0(true);
                break;
            case 9:
                hs4 hs4Var = (hs4) obj2;
                hs4Var.h(-1.0f);
                cm.g3(new hm4(hs4Var, (Runnable) obj, (byte) 13), 80L);
                break;
            case 10:
                ((e25) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + cm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((n45) obj2).F((TLObject) obj);
                break;
            case 12:
                u75 u75Var = (u75) obj2;
                List list = (List) obj;
                if (u75Var.getContext() != null && !u75Var.L) {
                    ArrayList c = np0.c(1, list);
                    u75Var.T1 = c;
                    List d = np0.d(c);
                    u75Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        u75Var.W0();
                        ksc kscVar = u75Var.S1;
                        if (kscVar != null) {
                            kscVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((t75) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                wf5.m("approve session", str);
                ((kf5) obj2).a(str);
                break;
            case 16:
                qg5 qg5Var = (qg5) obj2;
                qg5Var.w = qg5Var.d[((Integer) obj).intValue()];
                qg5Var.g0(true);
                break;
            case 17:
                ((gk5) obj2).c();
                break;
            case 18:
                ((jr5) obj2).c(true);
                break;
            case 19:
                sr5 sr5Var = (sr5) obj2;
                sr5Var.f = (ArrayList) obj;
                za zaVar = sr5Var.a;
                if (zaVar.K) {
                    zaVar.k3.O(true);
                    break;
                }
                break;
            case 20:
                i16 i16Var = (i16) obj2;
                cua cuaVar = (cua) obj;
                nq9 nq9Var = i16Var.a;
                if (cuaVar != null) {
                    float currentWeight = nq9Var.getCurrentWeight();
                    cuaVar.f = currentWeight;
                    double d2 = i16Var.p;
                    if (d2 > 0.0d) {
                        cuaVar.f = (float) ((d2 / i16Var.q) * currentWeight);
                    }
                    if (cuaVar.a.n() == 4) {
                        cuaVar.k *= cuaVar.f;
                    }
                }
                sc8 painting = nq9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new oc8(painting, cuaVar, b2));
                    break;
                }
                break;
            case 21:
                String str2 = LaunchActivity.G1;
                ((sc6) obj2).run();
                break;
            case 22:
                ((ig6) obj2).k1((HashMap) obj);
                break;
            case 23:
                bi6 bi6Var = (bi6) obj2;
                Long l = (Long) obj;
                int i3 = bi6Var.b;
                bi6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : ep7.s1(i3).X1(l);
                if (X1 == null || !X1.bot) {
                    cyb.v(null, 2131747744, bi6.d(), null);
                    break;
                } else {
                    js0.a(LaunchActivity.S(), i3, X1);
                    break;
                }
                break;
            case 24:
                ((nk6) obj2).k0();
                break;
            case 25:
                dt6 dt6Var = (dt6) obj2;
                String str3 = (String) obj;
                pj4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    dt6Var.b.setLoading(false);
                    break;
                }
                break;
            case 26:
                tt6 tt6Var = (tt6) obj2;
                List list2 = (List) obj;
                ut6 ut6Var = tt6Var.k0;
                if (tt6Var.o()) {
                    if (list2 != null) {
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            hj0Var = uq4.a(tt6Var.getContext(), (hxc) list2.get(i4));
                            String str4 = hj0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = om8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        ztc h = ztc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == ut6Var.I && (f = h.f()) != null && i5.equals(om8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (hj0Var == null) {
                                Context context = tt6Var.getContext();
                                f6cVar = ((e) ut6Var).resourceProvider;
                                q1c q1cVar = new q1c(context, f6cVar);
                                if (hj0Var.b != null) {
                                    q1cVar.g(on6.M0(2131750482, null), hj0Var.b, null, null);
                                }
                                if (hj0Var.a >= 0) {
                                    q1cVar.g(on6.M0(2131750479, null), on6.a0(null, null, 2131750478, Integer.valueOf(hj0Var.a + 1)), null, null);
                                }
                                if (hj0Var.c != null) {
                                    q1cVar.g(on6.M0(2131750480, null), hj0Var.c.startsWith("+") ? om8.g().f(hj0Var.c) : hj0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(q1cVar, zdf.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                f6cVar2 = ((e) ut6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, context);
                                String M0 = on6.M0(2131750476, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131750477, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(on6.M0(2131750481, null), new mt6(tt6Var, zArr, r3 ? (byte) 1 : (byte) 0));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                eeVar.setOnDismissListener(new yf(tt6Var, eeVar, zArr, (byte) 6));
                                tt6Var.g0 = eeVar;
                                eeVar.show();
                                break;
                            } else {
                                tt6Var.t(false);
                                break;
                            }
                        }
                    }
                    hj0Var = null;
                    if (hj0Var == null) {
                    }
                }
                break;
            case 27:
                zb8 zb8Var = (zb8) obj2;
                TextureView textureView = (TextureView) obj;
                zb8Var.B0 = textureView;
                if (textureView != null) {
                    zb8Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            case 28:
                vh7 vh7Var = (vh7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = vh7Var.e.a;
                ah7 ah7Var = vh7Var.f;
                if (((sh7) arrayList.get(ah7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((sh7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (ah7Var.getCurrentPosition() != i2) {
                        ah7Var.E(i2);
                        break;
                    }
                }
                break;
            default:
                ph7 ph7Var = (ph7) obj2;
                ph7Var.n.y(ph7Var.f.W((View) obj));
                break;
        }
    }
}
