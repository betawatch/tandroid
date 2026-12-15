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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi3 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bi3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018f  */
    @Override // xmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vi0 vi0Var;
        yxb yxbVar;
        yxb yxbVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        byte b2 = 6;
        int i2 = 0;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ki3) obj2).k0(true);
                break;
            case 1:
                ((ym3) obj2).M((TLRPC.User) obj);
                break;
            case 2:
                lj7.s1(((fn3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 3:
                TLRPC.User user = (TLRPC.User) obj;
                c6a c6aVar = (c6a) ((lo3) obj2);
                vl3 vl3Var = c6aVar.L0;
                if (user != null) {
                    om3 om3Var = vl3Var.M0;
                    if (om3Var != null) {
                        om3Var.g3();
                    }
                    lj7.s1(vl3Var.K0).H3(null, user, null, 0, null, false, false);
                    c6aVar.Q(user.id, user);
                    break;
                }
                break;
            case 4:
                zp3 zp3Var = (zp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (zp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(zp3Var.B())) {
                            if (zp3Var.J == null) {
                                zp3Var.J = zp3Var.B();
                            }
                            zp3Var.G(false);
                            zp3Var.y(charSequence2);
                            zp3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    zp3Var.getClass();
                    break;
                }
                break;
            case 5:
                bt3 bt3Var = (bt3) obj2;
                xoc xocVar = (xoc) obj;
                ab7 ab7Var = bt3Var.c;
                if (ab7Var != null) {
                    ab7Var.r0 = xocVar;
                    MediaController.y().e0(bt3Var.c, false, true, false);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                break;
            case 7:
                vy3 vy3Var = (vy3) obj2;
                if (vy3Var != null) {
                    vy3Var.run();
                    break;
                }
                break;
            case 8:
                h64 h64Var = (h64) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (h64Var.e ? 2 : h64Var.d ? 0 : 1)) {
                    h64Var.d = intValue == 0;
                    h64Var.e = intValue == 2;
                    zp0 zp0Var = h64Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(h64Var.c), Boolean.valueOf(h64Var.d), Boolean.valueOf(h64Var.e));
                    }
                    if (h64Var.d && h64Var.getParentLayout() != null) {
                        for (e eVar : h64Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof om3) {
                                gl3 gl3Var = ((om3) eVar).H3;
                                if (gl3Var.c()) {
                                    gl3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 9:
                ((hl4) obj2).e.h0(true);
                break;
            case 10:
                oo4 oo4Var = (oo4) obj2;
                oo4Var.h(-1.0f);
                bm.g3(new ri4(oo4Var, (Runnable) obj, b2), 80L);
                break;
            case 11:
                ((ay4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + bm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 12:
                ((j05) obj2).F((TLObject) obj);
                break;
            case 13:
                p35 p35Var = (p35) obj2;
                List list = (List) obj;
                if (p35Var.getContext() != null && !p35Var.I) {
                    ArrayList c = xo0.c(1, list);
                    p35Var.Q1 = c;
                    List d = xo0.d(c);
                    p35Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        p35Var.W0();
                        rjc rjcVar = p35Var.P1;
                        if (rjcVar != null) {
                            rjcVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 14:
                ((o35) obj2).a();
                break;
            case 15:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 16:
                String str = (String) obj;
                eb5.m("approve session", str);
                ((sa5) obj2).a(str);
                break;
            case 17:
                xb5 xb5Var = (xb5) obj2;
                xb5Var.w = xb5Var.d[((Integer) obj).intValue()];
                xb5Var.a0(true);
                break;
            case 18:
                ((jf5) obj2).c();
                break;
            case 19:
                ((om5) obj2).c(true);
                break;
            case 20:
                xm5 xm5Var = (xm5) obj2;
                xm5Var.f = (ArrayList) obj;
                za zaVar = xm5Var.a;
                if (zaVar.H) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 21:
                kw5 kw5Var = (kw5) obj2;
                bma bmaVar = (bma) obj;
                oj9 oj9Var = kw5Var.a;
                if (bmaVar != null) {
                    float currentWeight = oj9Var.getCurrentWeight();
                    bmaVar.f = currentWeight;
                    double d2 = kw5Var.p;
                    if (d2 > 0.0d) {
                        bmaVar.f = (float) ((d2 / kw5Var.q) * currentWeight);
                    }
                    if (bmaVar.a.n() == 4) {
                        bmaVar.k *= bmaVar.f;
                    }
                }
                b68 painting = oj9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new x58(painting, bmaVar, b3));
                    break;
                }
                break;
            case 22:
                String str2 = LaunchActivity.D1;
                ((j76) obj2).run();
                break;
            case 23:
                ((bb6) obj2).k1((HashMap) obj);
                break;
            case 24:
                uc6 uc6Var = (uc6) obj2;
                Long l = (Long) obj;
                int i3 = uc6Var.b;
                uc6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : lj7.s1(i3).X1(l);
                if (X1 == null || !X1.bot) {
                    j4c.x(null, 2131747780, uc6.d(), null);
                    break;
                } else {
                    tr0.a(LaunchActivity.S(), i3, X1);
                    break;
                }
                break;
            case 25:
                ((gf6) obj2).e0();
                break;
            case 26:
                un6 un6Var = (un6) obj2;
                String str3 = (String) obj;
                bg4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    un6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                jo6 jo6Var = (jo6) obj2;
                List list2 = (List) obj;
                ko6 ko6Var = jo6Var.h0;
                if (jo6Var.o()) {
                    if (list2 != null) {
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            vi0Var = cn4.a(jo6Var.getContext(), (doc) list2.get(i4));
                            String str4 = vi0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = vf8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        dlc h = dlc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == ko6Var.F && (f = h.f()) != null && i5.equals(vf8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (vi0Var == null) {
                                Context context = jo6Var.getContext();
                                yxbVar = ((e) ko6Var).resourceProvider;
                                jtb jtbVar = new jtb(context, yxbVar);
                                if (vi0Var.b != null) {
                                    jtbVar.g(hi6.M0(2131750482, null), vi0Var.b, null, null);
                                }
                                if (vi0Var.a >= 0) {
                                    jtbVar.g(hi6.M0(2131750479, null), hi6.a0(null, null, 2131750478, Integer.valueOf(vi0Var.a + 1)), null, null);
                                }
                                if (vi0Var.c != null) {
                                    jtbVar.g(hi6.M0(2131750480, null), vi0Var.c.startsWith("+") ? vf8.g().f(vi0Var.c) : vi0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(jtbVar, h3f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                yxbVar2 = ((e) ko6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar2, context);
                                String M0 = hi6.M0(2131750476, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = hi6.M0(2131750477, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(hi6.M0(2131750481, null), new u64(jo6Var, zArr, (byte) 28));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                deVar.setOnDismissListener(new xf(jo6Var, deVar, zArr, b2));
                                jo6Var.d0 = deVar;
                                deVar.show();
                                break;
                            } else {
                                jo6Var.t(false);
                                break;
                            }
                        }
                    }
                    vi0Var = null;
                    if (vi0Var == null) {
                    }
                }
                break;
            case 28:
                i58 i58Var = (i58) obj2;
                TextureView textureView = (TextureView) obj;
                i58Var.y0 = textureView;
                if (textureView != null) {
                    i58Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                cc7 cc7Var = (cc7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = cc7Var.e.a;
                gb7 gb7Var = cc7Var.f;
                if (((zb7) arrayList.get(gb7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((zb7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (gb7Var.getCurrentPosition() != i2) {
                        gb7Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
