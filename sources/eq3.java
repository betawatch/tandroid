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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq3 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        x6a x6aVar;
        ek0 ek0Var;
        krd krdVar;
        krd krdVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((kq3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                kq7.w1(((rq3) obj2).T).N3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                dfa dfaVar = (dfa) ((yr3) obj2);
                gp3 gp3Var = dfaVar.O0;
                if (user != null) {
                    zp3 zp3Var = gp3Var.P0;
                    if (zp3Var != null) {
                        zp3Var.n3();
                    }
                    kq7.w1(gp3Var.N0).N3(null, user, null, 0, null, false, false);
                    dfaVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                nt3 nt3Var = (nt3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (nt3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(nt3Var.B())) {
                            if (nt3Var.M == null) {
                                nt3Var.M = nt3Var.B();
                            }
                            nt3Var.G(false);
                            nt3Var.y(charSequence2);
                            nt3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    nt3Var.getClass();
                    break;
                }
                break;
            case 4:
                tw3 tw3Var = (tw3) obj2;
                sje sjeVar = (sje) obj;
                vh7 vh7Var = tw3Var.c;
                if (vh7Var != null) {
                    vh7Var.r0 = sjeVar;
                    MediaController.x().e0(tw3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                g24 g24Var = (g24) obj2;
                if (g24Var != null) {
                    g24Var.run();
                    break;
                }
                break;
            case 7:
                ca4 ca4Var = (ca4) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (ca4Var.e ? 2 : ca4Var.d ? 0 : 1)) {
                    ca4Var.d = intValue == 0;
                    ca4Var.e = intValue == 2;
                    kr0 kr0Var = ca4Var.h;
                    if (kr0Var != null) {
                        kr0Var.a(Boolean.valueOf(ca4Var.c), Boolean.valueOf(ca4Var.d), Boolean.valueOf(ca4Var.e));
                    }
                    if (ca4Var.d && ca4Var.getParentLayout() != null) {
                        for (e eVar : ca4Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof zp3) {
                                ro3 ro3Var = ((zp3) eVar).K3;
                                if (ro3Var.c()) {
                                    ro3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((xp4) obj2).e.o0(true);
                break;
            case 9:
                gt4 gt4Var = (gt4) obj2;
                gt4Var.h(-1.0f);
                an.i3(new en4(gt4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((c35) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + an.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((o55) obj2).F((TLObject) obj);
                break;
            case 12:
                x85 x85Var = (x85) obj2;
                List list = (List) obj;
                if (x85Var.getContext() != null && !x85Var.L) {
                    ArrayList c = jq0.c(1, list);
                    x85Var.T1 = c;
                    List d = jq0.d(c);
                    x85Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        x85Var.X0();
                        wde wdeVar = x85Var.S1;
                        if (wdeVar != null) {
                            wdeVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((w85) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                wg5.m("approve session", str);
                ((lg5) obj2).a(str);
                break;
            case 16:
                oh5 oh5Var = (oh5) obj2;
                oh5Var.w = oh5Var.d[((Integer) obj).intValue()];
                oh5Var.h0(true);
                break;
            case 17:
                ((el5) obj2).c();
                break;
            case 18:
                ((hs5) obj2).c(true);
                break;
            case 19:
                qs5 qs5Var = (qs5) obj2;
                qs5Var.f = (ArrayList) obj;
                za zaVar = qs5Var.a;
                if (zaVar.K) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                h26 h26Var = (h26) obj2;
                kva kvaVar = (kva) obj;
                zr9 zr9Var = h26Var.a;
                if (kvaVar != null) {
                    float currentWeight = zr9Var.getCurrentWeight();
                    kvaVar.f = currentWeight;
                    double d2 = h26Var.p;
                    if (d2 > 0.0d) {
                        kvaVar.f = (float) ((d2 / h26Var.q) * currentWeight);
                    }
                    if (kvaVar.a.n() == 4) {
                        kvaVar.k *= kvaVar.f;
                    }
                }
                ce8 painting = zr9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new yd8(painting, kvaVar, b2));
                    break;
                }
                break;
            case 21:
                s sVar = (s) obj2;
                Long l = (Long) obj;
                y6a y6aVar = sVar.V;
                if (y6aVar != null && (x6aVar = sVar.a0) != null && x6aVar.a == 3 && !sVar.s0 && !y6aVar.q()) {
                    int i3 = sVar.t2 + 1;
                    sVar.t2 = i3;
                    if (i3 > 8) {
                        float longValue = l.longValue() / 1000000.0f;
                        float f2 = sVar.s2;
                        if (f2 != 0.0f) {
                            longValue = kl4.z(longValue, f2, 0.1f, f2);
                        }
                        sVar.s2 = longValue;
                        long j = (long) (longValue * 1000000.0f);
                        m5a m5aVar = sVar.V.l.v;
                        if (m5aVar != null) {
                            m5aVar.Z1 = j;
                            break;
                        }
                    }
                }
                break;
            case 22:
                String str2 = LaunchActivity.I1;
                ((td6) obj2).run();
                break;
            case 23:
                ((kh6) obj2).l1((HashMap) obj);
                break;
            case 24:
                ej6 ej6Var = (ej6) obj2;
                Long l2 = (Long) obj;
                int i4 = ej6Var.b;
                ej6Var.c();
                TLRPC.User b22 = (l2 == null || l2.longValue() <= 0) ? null : kq7.w1(i4).b2(l2);
                if (b22 == null || !b22.bot) {
                    ayb.v(null, 2131747703, ej6.d(), null);
                    break;
                } else {
                    et0.a(LaunchActivity.T(), i4, b22);
                    break;
                }
                break;
            case 25:
                ((ql6) obj2).l0();
                break;
            case 26:
                hu6 hu6Var = (hu6) obj2;
                String str3 = (String) obj;
                mk4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    hu6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                wu6 wu6Var = (wu6) obj2;
                List list2 = (List) obj;
                xu6 xu6Var = wu6Var.m0;
                if (wu6Var.o()) {
                    if (list2 != null) {
                        int i5 = 0;
                        while (i5 < list2.size()) {
                            ek0Var = sr4.a(wu6Var.getContext(), (zie) list2.get(i5));
                            String str4 = ek0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i6 = wn8.i(str4, false);
                                if (!TextUtils.isEmpty(i6)) {
                                    for (0; i < 4; i + 1) {
                                        mfe h = mfe.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == xu6Var.I && (f = h.f()) != null && i6.equals(wn8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (ek0Var == null) {
                                Context context = wu6Var.getContext();
                                krdVar = ((e) xu6Var).resourceProvider;
                                wmd wmdVar = new wmd(context, krdVar);
                                if (ek0Var.b != null) {
                                    wmdVar.g(qo6.M0(2131750446, null), ek0Var.b, null, null);
                                }
                                if (ek0Var.a >= 0) {
                                    wmdVar.g(qo6.M0(2131750443, null), qo6.a0(null, null, 2131750442, Integer.valueOf(ek0Var.a + 1)), null, null);
                                }
                                if (ek0Var.c != null) {
                                    wmdVar.g(qo6.M0(2131750444, null), ek0Var.c.startsWith("+") ? wn8.g().f(ek0Var.c) : ek0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(wmdVar, tzg.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                krdVar2 = ((e) xu6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, context);
                                alertDialog$Builder.a.V = qo6.M0(2131750440, null);
                                alertDialog$Builder.a.X = qo6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(qo6.M0(2131750445, null), new tt6(wu6Var, zArr, b2));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.setOnDismissListener(new xg(wu6Var, dfVar, zArr, (byte) 6));
                                wu6Var.i0 = dfVar;
                                dfVar.show();
                                break;
                            } else {
                                wu6Var.t(false);
                                break;
                            }
                        }
                    }
                    ek0Var = null;
                    if (ek0Var == null) {
                    }
                }
                break;
            case 28:
                kd8 kd8Var = (kd8) obj2;
                TextureView textureView = (TextureView) obj;
                kd8Var.B0 = textureView;
                if (textureView != null) {
                    kd8Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                xi7 xi7Var = (xi7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = xi7Var.e.a;
                bi7 bi7Var = xi7Var.f;
                if (((ui7) arrayList.get(bi7Var.getCurrentPosition())).a != num.intValue()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            if (((ui7) arrayList.get(i7)).a == num.intValue()) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (bi7Var.getCurrentPosition() != i2) {
                        bi7Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
