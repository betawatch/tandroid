// default package

import android.content.Context;
import android.os.Bundle;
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
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik3 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ik3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0193  */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ap9 ap9Var;
        ej0 ej0Var;
        ave aveVar;
        ave aveVar2;
        int i;
        w8d f;
        byte b = this.a;
        byte b2 = 2;
        int i2 = 0;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ok3) obj2).M((w8d) obj);
                break;
            case 1:
                rd7.w1(((vk3) obj2).T).L3(null, (w8d) obj, null, 0, null, false, false);
                break;
            case 2:
                uw9 uw9Var = (uw9) obj2;
                w8d w8dVar = (w8d) obj;
                mj3 mj3Var = uw9Var.O0;
                if (w8dVar != null) {
                    dk3 dk3Var = mj3Var.P0;
                    if (dk3Var != null) {
                        dk3Var.n3();
                    }
                    rd7.w1(mj3Var.N0).L3(null, w8dVar, null, 0, null, false, false);
                    uw9Var.Q(w8dVar.id, w8dVar);
                    break;
                }
                break;
            case 3:
                on3 on3Var = (on3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (on3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(on3Var.C())) {
                            if (on3Var.M == null) {
                                on3Var.M = on3Var.C();
                            }
                            on3Var.H(false);
                            on3Var.z(charSequence2);
                            on3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    on3Var.getClass();
                    break;
                }
                break;
            case 4:
                sq3 sq3Var = (sq3) obj2;
                bmf bmfVar = (bmf) obj;
                n57 n57Var = sq3Var.c;
                if (n57Var != null) {
                    n57Var.r0 = bmfVar;
                    MediaController.x().e0(sq3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                mw3 mw3Var = (mw3) obj2;
                if (mw3Var != null) {
                    mw3Var.run();
                    break;
                }
                break;
            case 7:
                x24 x24Var = (x24) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (x24Var.e ? 2 : x24Var.d ? 0 : 1)) {
                    x24Var.d = intValue == 0;
                    x24Var.e = intValue == 2;
                    bq0 bq0Var = x24Var.h;
                    if (bq0Var != null) {
                        bq0Var.a(Boolean.valueOf(x24Var.c), Boolean.valueOf(x24Var.d), Boolean.valueOf(x24Var.e));
                    }
                    if (x24Var.d && x24Var.getParentLayout() != null) {
                        for (e eVar : x24Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof dk3) {
                                aj3 aj3Var = ((dk3) eVar).K3;
                                if (aj3Var.c()) {
                                    aj3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((FiltersSetupActivity) ((z71) obj2).f).m0(true);
                break;
            case 9:
                dl4 dl4Var = (dl4) obj2;
                dl4Var.h(-1.0f);
                pm.i3(new of4(dl4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((tu4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + pm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                TLObject tLObject = (TLObject) obj;
                fx4 fx4Var = ((ex4) obj2).r;
                gqd gqdVar = fx4Var.R1;
                e eVar2 = fx4Var.q1;
                fx4Var.dismiss();
                if (tLObject instanceof jlb) {
                    eVar2.presentFragment(ku1.ra(-((jlb) tLObject).id));
                    break;
                } else if (tLObject instanceof w8d) {
                    eVar2.presentFragment(ku1.ra(((w8d) tLObject).id));
                    break;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -pth.n(gqdVar.from_id));
                    bundle.putInt("message_id", gqdVar.giveaway_msg_id);
                    eVar2.presentFragment(new ku1(bundle));
                    break;
                }
            case 12:
                h05 h05Var = (h05) obj2;
                List list = (List) obj;
                if (h05Var.getContext() != null && !h05Var.L) {
                    ArrayList c = cp0.c(1, list);
                    h05Var.T1 = c;
                    List d = cp0.d(c);
                    h05Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        h05Var.X0();
                        jgf jgfVar = h05Var.S1;
                        if (jgfVar != null) {
                            jgfVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((g05) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                e85.m("approve session", str);
                ((s75) obj2).a(str);
                break;
            case 16:
                w85 w85Var = (w85) obj2;
                w85Var.w = w85Var.d[((Integer) obj).intValue()];
                w85Var.e0(true);
                break;
            case 17:
                ((kb5) obj2).c();
                break;
            case 18:
                ((sh5) obj2).c(true);
                break;
            case 19:
                bi5 bi5Var = (bi5) obj2;
                bi5Var.f = (ArrayList) obj;
                za zaVar = bi5Var.a;
                if (zaVar.K) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                lr5 lr5Var = (lr5) obj2;
                wba wbaVar = (wba) obj;
                jb9 jb9Var = lr5Var.a;
                if (wbaVar != null) {
                    float currentWeight = jb9Var.getCurrentWeight();
                    wbaVar.f = currentWeight;
                    double d2 = lr5Var.p;
                    if (d2 > 0.0d) {
                        wbaVar.f = (float) ((d2 / lr5Var.q) * currentWeight);
                    }
                    if (wbaVar.a.n() == 4) {
                        wbaVar.k *= wbaVar.f;
                    }
                }
                a18 painting = jb9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new w08(painting, wbaVar, b3));
                    break;
                }
                break;
            case 21:
                s sVar = (s) obj2;
                Long l = (Long) obj;
                bp9 bp9Var = sVar.W;
                if (bp9Var != null && (ap9Var = sVar.b0) != null && ap9Var.a == 3 && !sVar.t0 && !bp9Var.q()) {
                    int i3 = sVar.u2 + 1;
                    sVar.u2 = i3;
                    if (i3 > 8) {
                        float longValue = l.longValue() / 1000000.0f;
                        float f2 = sVar.t2;
                        if (f2 != 0.0f) {
                            longValue = vd4.A(longValue, f2, 0.1f, f2);
                        }
                        sVar.t2 = longValue;
                        long j = (long) (longValue * 1000000.0f);
                        rn9 rn9Var = sVar.W.l.v;
                        if (rn9Var != null) {
                            rn9Var.Z1 = j;
                            break;
                        }
                    }
                }
                break;
            case 22:
                String str2 = LaunchActivity.I1;
                ((k26) obj2).run();
                break;
            case 23:
                ((u56) obj2).l1((HashMap) obj);
                break;
            case 24:
                m76 m76Var = (m76) obj2;
                Long l2 = (Long) obj;
                int i4 = m76Var.b;
                m76Var.c();
                w8d b22 = (l2 == null || l2.longValue() <= 0) ? null : rd7.w1(i4).b2(l2);
                if (b22 == null || !b22.bot) {
                    dja.u(null, 2131747670, m76.d(), null);
                    break;
                } else {
                    r3h.a(LaunchActivity.T(), i4, b22);
                    break;
                }
                break;
            case 25:
                ((x96) obj2).j0();
                break;
            case 26:
                zi6 zi6Var = (zi6) obj2;
                String str3 = (String) obj;
                xc4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    zi6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                oj6 oj6Var = (oj6) obj2;
                List list2 = (List) obj;
                pj6 pj6Var = oj6Var.n0;
                if (oj6Var.o()) {
                    if (list2 != null) {
                        int i5 = 0;
                        while (i5 < list2.size()) {
                            ej0Var = rj4.a(oj6Var.getContext(), (flf) list2.get(i5));
                            String str4 = ej0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i6 = x98.i(str4, false);
                                if (!TextUtils.isEmpty(i6)) {
                                    for (0; i < 4; i + 1) {
                                        yhf h = yhf.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == pj6Var.I && (f = h.f()) != null && i6.equals(x98.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (ej0Var == null) {
                                Context context = oj6Var.getContext();
                                aveVar = ((e) pj6Var).resourceProvider;
                                rqe rqeVar = new rqe(context, aveVar);
                                if (ej0Var.b != null) {
                                    rqeVar.g(md6.M0(2131750446, null), ej0Var.b, null, null);
                                }
                                if (ej0Var.a >= 0) {
                                    rqeVar.g(md6.M0(2131750443, null), md6.a0(null, null, 2131750442, Integer.valueOf(ej0Var.a + 1)), null, null);
                                }
                                if (ej0Var.c != null) {
                                    rqeVar.g(md6.M0(2131750444, null), ej0Var.c.startsWith("+") ? x98.g().f(ej0Var.c) : ej0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(rqeVar, f2i.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                aveVar2 = ((e) pj6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar2, context);
                                alertDialog$Builder.a.V = md6.M0(2131750440, null);
                                alertDialog$Builder.a.X = md6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(md6.M0(2131750445, null), new fi6(oj6Var, zArr, b2));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.setOnDismissListener(new yg(oj6Var, bfVar, zArr, (byte) 6));
                                oj6Var.j0 = bfVar;
                                bfVar.show();
                                break;
                            } else {
                                oj6Var.t(false);
                                break;
                            }
                        }
                    }
                    ej0Var = null;
                    if (ej0Var == null) {
                    }
                }
                break;
            case 28:
                j08 j08Var = (j08) obj2;
                TextureView textureView = (TextureView) obj;
                j08Var.B0 = textureView;
                if (textureView != null) {
                    j08Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                k67 k67Var = (k67) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = k67Var.e.a;
                lr1 lr1Var = k67Var.f;
                if (((h67) arrayList.get(lr1Var.getCurrentPosition())).a != num.intValue()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            if (((h67) arrayList.get(i7)).a == num.intValue()) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (lr1Var.getCurrentPosition() != i2) {
                        lr1Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
