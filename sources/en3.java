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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ en3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        nx9 nx9Var;
        lj0 lj0Var;
        wie wieVar;
        wie wieVar2;
        int i;
        qzc f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((kn3) obj2).M((qzc) obj);
                break;
            case 1:
                gj7.w1(((rn3) obj2).T).N3(null, (qzc) obj, null, 0, null, false, false);
                break;
            case 2:
                qzc qzcVar = (qzc) obj;
                i5a i5aVar = (i5a) ((xo3) obj2);
                hm3 hm3Var = i5aVar.O0;
                if (qzcVar != null) {
                    zm3 zm3Var = hm3Var.P0;
                    if (zm3Var != null) {
                        zm3Var.n3();
                    }
                    gj7.w1(hm3Var.N0).N3(null, qzcVar, null, 0, null, false, false);
                    i5aVar.Q(qzcVar.id, qzcVar);
                    break;
                }
                break;
            case 3:
                mq3 mq3Var = (mq3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (mq3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(mq3Var.z())) {
                            if (mq3Var.M == null) {
                                mq3Var.M = mq3Var.z();
                            }
                            mq3Var.E(false);
                            mq3Var.w(charSequence2);
                            mq3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    mq3Var.getClass();
                    break;
                }
                break;
            case 4:
                rt3 rt3Var = (rt3) obj2;
                daf dafVar = (daf) obj;
                xa7 xa7Var = rt3Var.c;
                if (xa7Var != null) {
                    xa7Var.r0 = dafVar;
                    MediaController.x().e0(rt3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                wy3 wy3Var = (wy3) obj2;
                if (wy3Var != null) {
                    wy3Var.run();
                    break;
                }
                break;
            case 7:
                m64 m64Var = (m64) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (m64Var.e ? 2 : m64Var.d ? 0 : 1)) {
                    m64Var.d = intValue == 0;
                    m64Var.e = intValue == 2;
                    mq0 mq0Var = m64Var.h;
                    if (mq0Var != null) {
                        mq0Var.a(Boolean.valueOf(m64Var.c), Boolean.valueOf(m64Var.d), Boolean.valueOf(m64Var.e));
                    }
                    if (m64Var.d && m64Var.getParentLayout() != null) {
                        for (e eVar : m64Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof zm3) {
                                tl3 tl3Var = ((zm3) eVar).K3;
                                if (tl3Var.c()) {
                                    tl3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((dm4) obj2).e.o0(true);
                break;
            case 9:
                ip4 ip4Var = (ip4) obj2;
                ip4Var.h(-1.0f);
                nm.i3(new mj4(ip4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((cz4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + nm.M(80.0f)).setDuration(250L).setInterpolator(ib.w).start();
                break;
            case 11:
                ((n15) obj2).F((TLObject) obj);
                break;
            case 12:
                w45 w45Var = (w45) obj2;
                List list = (List) obj;
                if (w45Var.getContext() != null && !w45Var.L) {
                    ArrayList c = mp0.c(1, list);
                    w45Var.T1 = c;
                    List d = mp0.d(c);
                    w45Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        w45Var.X0();
                        o4f o4fVar = w45Var.S1;
                        if (o4fVar != null) {
                            o4fVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((v45) obj2).a();
                break;
            case 14:
                ((ta) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                sc5.m("approve session", str);
                ((gc5) obj2).a(str);
                break;
            case 16:
                kd5 kd5Var = (kd5) obj2;
                kd5Var.w = kd5Var.d[((Integer) obj).intValue()];
                kd5Var.h0(true);
                break;
            case 17:
                ((bg5) obj2).c();
                break;
            case 18:
                ((sm5) obj2).c(true);
                break;
            case 19:
                bn5 bn5Var = (bn5) obj2;
                bn5Var.f = (ArrayList) obj;
                xa xaVar = bn5Var.a;
                if (xaVar.K) {
                    xaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                rw5 rw5Var = (rw5) obj2;
                ala alaVar = (ala) obj;
                ui9 ui9Var = rw5Var.a;
                if (alaVar != null) {
                    float currentWeight = ui9Var.getCurrentWeight();
                    alaVar.f = currentWeight;
                    double d2 = rw5Var.p;
                    if (d2 > 0.0d) {
                        alaVar.f = (float) ((d2 / rw5Var.q) * currentWeight);
                    }
                    if (alaVar.a.n() == 4) {
                        alaVar.k *= alaVar.f;
                    }
                }
                i68 painting = ui9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new e68(painting, alaVar, b2));
                    break;
                }
                break;
            case 21:
                s sVar = (s) obj2;
                Long l = (Long) obj;
                ox9 ox9Var = sVar.V;
                if (ox9Var != null && (nx9Var = sVar.a0) != null && nx9Var.a == 3 && !sVar.s0 && !ox9Var.q()) {
                    int i3 = sVar.t2 + 1;
                    sVar.t2 = i3;
                    if (i3 > 8) {
                        float longValue = l.longValue() / 1000000.0f;
                        float f2 = sVar.s2;
                        if (f2 != 0.0f) {
                            longValue = rh4.z(longValue, f2, 0.1f, f2);
                        }
                        sVar.s2 = longValue;
                        long j = (long) (longValue * 1000000.0f);
                        ew9 ew9Var = sVar.V.l.v;
                        if (ew9Var != null) {
                            ew9Var.Z1 = j;
                            break;
                        }
                    }
                }
                break;
            case 22:
                String str2 = LaunchActivity.I1;
                ((v76) obj2).run();
                break;
            case 23:
                ((gb6) obj2).l1((HashMap) obj);
                break;
            case 24:
                zc6 zc6Var = (zc6) obj2;
                Long l2 = (Long) obj;
                int i4 = zc6Var.b;
                zc6Var.c();
                qzc b22 = (l2 == null || l2.longValue() <= 0) ? null : gj7.w1(i4).b2(l2);
                if (b22 == null || !b22.bot) {
                    emb.w(null, 2131747703, zc6.d(), null);
                    break;
                } else {
                    gs0.a(LaunchActivity.T(), i4, b22);
                    break;
                }
                break;
            case 25:
                ((kf6) obj2).l0();
                break;
            case 26:
                zn6 zn6Var = (zn6) obj2;
                String str3 = (String) obj;
                tg4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    zn6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                oo6 oo6Var = (oo6) obj2;
                List list2 = (List) obj;
                po6 po6Var = oo6Var.m0;
                if (oo6Var.o()) {
                    if (list2 != null) {
                        int i5 = 0;
                        while (i5 < list2.size()) {
                            lj0Var = xn4.a(oo6Var.getContext(), (j9f) list2.get(i5));
                            String str4 = lj0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i6 = sf8.i(str4, false);
                                if (!TextUtils.isEmpty(i6)) {
                                    for (0; i < 4; i + 1) {
                                        b6f h = b6f.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == po6Var.I && (f = h.f()) != null && i6.equals(sf8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (lj0Var == null) {
                                Context context = oo6Var.getContext();
                                wieVar = ((e) po6Var).resourceProvider;
                                nee neeVar = new nee(context, wieVar);
                                if (lj0Var.b != null) {
                                    neeVar.g(ki6.M0(2131750446, null), lj0Var.b, null, null);
                                }
                                if (lj0Var.a >= 0) {
                                    neeVar.g(ki6.M0(2131750443, null), ki6.a0(null, null, 2131750442, Integer.valueOf(lj0Var.a + 1)), null, null);
                                }
                                if (lj0Var.c != null) {
                                    neeVar.g(ki6.M0(2131750444, null), lj0Var.c.startsWith("+") ? sf8.g().f(lj0Var.c) : lj0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(neeVar, nqh.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                wieVar2 = ((e) po6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, context);
                                alertDialog$Builder.a.V = ki6.M0(2131750440, null);
                                alertDialog$Builder.a.X = ki6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(ki6.M0(2131750445, null), new ln6(oo6Var, zArr, b2));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.setOnDismissListener(new ug(oo6Var, zeVar, zArr, (byte) 6));
                                oo6Var.i0 = zeVar;
                                zeVar.show();
                                break;
                            } else {
                                oo6Var.u(false);
                                break;
                            }
                        }
                    }
                    lj0Var = null;
                    if (lj0Var == null) {
                    }
                }
                break;
            case 28:
                q58 q58Var = (q58) obj2;
                TextureView textureView = (TextureView) obj;
                q58Var.B0 = textureView;
                if (textureView != null) {
                    q58Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                wb7 wb7Var = (wb7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = wb7Var.e.a;
                ms1 ms1Var = wb7Var.f;
                if (((tb7) arrayList.get(ms1Var.getCurrentPosition())).a != num.intValue()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            if (((tb7) arrayList.get(i7)).a == num.intValue()) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (ms1Var.getCurrentPosition() != i2) {
                        ms1Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
