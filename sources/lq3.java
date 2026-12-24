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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq3 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d1, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019d  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        hk0 hk0Var;
        h8c h8cVar;
        h8c h8cVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((rq3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                pq7.v1(((yq3) obj2).T).L3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                lfa lfaVar = (lfa) ((es3) obj2);
                np3 np3Var = lfaVar.O0;
                if (user != null) {
                    gq3 gq3Var = np3Var.P0;
                    if (gq3Var != null) {
                        gq3Var.n3();
                    }
                    pq7.v1(np3Var.N0).L3(null, user, null, 0, null, false, false);
                    lfaVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                ut3 ut3Var = (ut3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (ut3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(ut3Var.B())) {
                            if (ut3Var.M == null) {
                                ut3Var.M = ut3Var.B();
                            }
                            ut3Var.G(false);
                            ut3Var.y(charSequence2);
                            ut3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    ut3Var.getClass();
                    break;
                }
                break;
            case 4:
                zw3 zw3Var = (zw3) obj2;
                n0d n0dVar = (n0d) obj;
                fi7 fi7Var = zw3Var.c;
                if (fi7Var != null) {
                    fi7Var.r0 = n0dVar;
                    MediaController.x().e0(zw3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                j24 j24Var = (j24) obj2;
                if (j24Var != null) {
                    j24Var.run();
                    break;
                }
                break;
            case 7:
                ia4 ia4Var = (ia4) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (ia4Var.e ? 2 : ia4Var.d ? 0 : 1)) {
                    ia4Var.d = intValue == 0;
                    ia4Var.e = intValue == 2;
                    pr0 pr0Var = ia4Var.h;
                    if (pr0Var != null) {
                        pr0Var.a(Boolean.valueOf(ia4Var.c), Boolean.valueOf(ia4Var.d), Boolean.valueOf(ia4Var.e));
                    }
                    if (ia4Var.d && ia4Var.getParentLayout() != null) {
                        for (e eVar : ia4Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof gq3) {
                                yo3 yo3Var = ((gq3) eVar).K3;
                                if (yo3Var.c()) {
                                    yo3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((gq4) obj2).e.n0(true);
                break;
            case 9:
                nt4 nt4Var = (nt4) obj2;
                nt4Var.h(-1.0f);
                cn.h3(new ln4(nt4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((i35) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + cn.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((t55) obj2).F((TLObject) obj);
                break;
            case 12:
                c95 c95Var = (c95) obj2;
                List list = (List) obj;
                if (c95Var.getContext() != null && !c95Var.L) {
                    ArrayList c = nq0.c(1, list);
                    c95Var.T1 = c;
                    List d = nq0.d(c);
                    c95Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        c95Var.X0();
                        suc sucVar = c95Var.S1;
                        if (sucVar != null) {
                            sucVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((b95) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                fh5.m("approve session", str);
                ((tg5) obj2).a(str);
                break;
            case 16:
                xh5 xh5Var = (xh5) obj2;
                xh5Var.w = xh5Var.d[((Integer) obj).intValue()];
                xh5Var.g0(true);
                break;
            case 17:
                ((nl5) obj2).c();
                break;
            case 18:
                ((qs5) obj2).c(true);
                break;
            case 19:
                zs5 zs5Var = (zs5) obj2;
                zs5Var.f = (ArrayList) obj;
                za zaVar = zs5Var.a;
                if (zaVar.K) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                p26 p26Var = (p26) obj2;
                sva svaVar = (sva) obj;
                fs9 fs9Var = p26Var.a;
                if (svaVar != null) {
                    float currentWeight = fs9Var.getCurrentWeight();
                    svaVar.f = currentWeight;
                    double d2 = p26Var.p;
                    if (d2 > 0.0d) {
                        svaVar.f = (float) ((d2 / p26Var.q) * currentWeight);
                    }
                    if (svaVar.a.n() == 4) {
                        svaVar.k *= svaVar.f;
                    }
                }
                he8 painting = fs9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new de8(painting, svaVar, b2));
                    break;
                }
                break;
            case 21:
                String str2 = LaunchActivity.J1;
                ((zd6) obj2).run();
                break;
            case 22:
                ((rh6) obj2).l1((HashMap) obj);
                break;
            case 23:
                kj6 kj6Var = (kj6) obj2;
                Long l = (Long) obj;
                int i3 = kj6Var.b;
                kj6Var.c();
                TLRPC.User a2 = (l == null || l.longValue() <= 0) ? null : pq7.v1(i3).a2(l);
                if (a2 == null || !a2.bot) {
                    xyb.v(null, 2131747700, kj6.d(), null);
                    break;
                } else {
                    jt0.a(LaunchActivity.T(), i3, a2);
                    break;
                }
                break;
            case 24:
                ((wl6) obj2).k0();
                break;
            case 25:
                nu6 nu6Var = (nu6) obj2;
                String str3 = (String) obj;
                tk4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    nu6Var.b.setLoading(false);
                    break;
                }
                break;
            case 26:
                dv6 dv6Var = (dv6) obj2;
                List list2 = (List) obj;
                ev6 ev6Var = dv6Var.m0;
                if (dv6Var.o()) {
                    if (list2 != null) {
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            hk0Var = bs4.a(dv6Var.getContext(), (tzc) list2.get(i4));
                            String str4 = hk0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = ao8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        hwc h = hwc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == ev6Var.I && (f = h.f()) != null && i5.equals(ao8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (hk0Var == null) {
                                Context context = dv6Var.getContext();
                                h8cVar = ((e) ev6Var).resourceProvider;
                                r3c r3cVar = new r3c(context, h8cVar);
                                if (hk0Var.b != null) {
                                    r3cVar.g(xo6.M0(2131750446, null), hk0Var.b, null, null);
                                }
                                if (hk0Var.a >= 0) {
                                    r3cVar.g(xo6.M0(2131750443, null), xo6.a0(null, null, 2131750442, Integer.valueOf(hk0Var.a + 1)), null, null);
                                }
                                if (hk0Var.c != null) {
                                    r3cVar.g(xo6.M0(2131750444, null), hk0Var.c.startsWith("+") ? ao8.g().f(hk0Var.c) : hk0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(r3cVar, mgf.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                h8cVar2 = ((e) ev6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, context);
                                String M0 = xo6.M0(2131750440, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(xo6.M0(2131750445, null), new wu6(dv6Var, zArr, r3 ? (byte) 1 : (byte) 0));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                efVar.setOnDismissListener(new yg(dv6Var, efVar, zArr, (byte) 6));
                                dv6Var.i0 = efVar;
                                efVar.show();
                                break;
                            } else {
                                dv6Var.t(false);
                                break;
                            }
                        }
                    }
                    hk0Var = null;
                    if (hk0Var == null) {
                    }
                }
                break;
            case 27:
                pd8 pd8Var = (pd8) obj2;
                TextureView textureView = (TextureView) obj;
                pd8Var.B0 = textureView;
                if (textureView != null) {
                    pd8Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            case 28:
                gj7 gj7Var = (gj7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = gj7Var.e.a;
                li7 li7Var = gj7Var.f;
                if (((dj7) arrayList.get(li7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((dj7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (li7Var.getCurrentPosition() != i2) {
                        li7Var.E(i2);
                        break;
                    }
                }
                break;
            default:
                aj7 aj7Var = (aj7) obj2;
                aj7Var.n.y(aj7Var.f.W((View) obj));
                break;
        }
    }
}
