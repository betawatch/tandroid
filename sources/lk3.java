// default package

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk3 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ngc
    public final void a(Object obj) {
        trb trbVar;
        trb trbVar2;
        byte b = this.a;
        byte b2 = 6;
        int i = 0;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((rk3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                ef7.s1(((yk3) obj2).Q).G3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                z0a z0aVar = (z0a) ((fm3) obj2);
                mj3 mj3Var = z0aVar.L0;
                if (user != null) {
                    gk3 gk3Var = mj3Var.M0;
                    if (gk3Var != null) {
                        gk3Var.f3();
                    }
                    ef7.s1(mj3Var.K0).G3(null, user, null, 0, null, false, false);
                    z0aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                on3 on3Var = (on3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (on3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(on3Var.B())) {
                            if (on3Var.J == null) {
                                on3Var.J = on3Var.B();
                            }
                            on3Var.G(false);
                            on3Var.y(charSequence2);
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
                pq3 pq3Var = (pq3) obj2;
                nic nicVar = (nic) obj;
                a77 a77Var = pq3Var.c;
                if (a77Var != null) {
                    a77Var.r0 = nicVar;
                    MediaController.z().j0(pq3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                xw3 xw3Var = (xw3) obj2;
                if (xw3Var != null) {
                    xw3Var.run();
                    break;
                }
                break;
            case 7:
                t34 t34Var = (t34) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (t34Var.e ? 2 : t34Var.d ? 0 : 1)) {
                    t34Var.d = intValue == 0;
                    t34Var.e = intValue == 2;
                    qo0 qo0Var = t34Var.h;
                    if (qo0Var != null) {
                        qo0Var.a(Boolean.valueOf(t34Var.c), Boolean.valueOf(t34Var.d), Boolean.valueOf(t34Var.e));
                    }
                    if (t34Var.d && t34Var.getParentLayout() != null) {
                        for (e eVar : t34Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof gk3) {
                                xi3 xi3Var = ((gk3) eVar).H3;
                                if (xi3Var.c()) {
                                    xi3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((mi4) obj2).e.f0(true);
                break;
            case 9:
                sl4 sl4Var = (sl4) obj2;
                sl4Var.h(-1.0f);
                hl.e3(new vf4(sl4Var, (Runnable) obj, b2), 80L);
                break;
            case 10:
                ((cv4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + hl.M(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                break;
            case 11:
                ((jx4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((pz4) obj2).a();
                break;
            case 13:
                ((sa) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                a75.m("approve session", str);
                ((o65) obj2).a(str);
                break;
            case 15:
                r75 r75Var = (r75) obj2;
                r75Var.w = r75Var.d[((Integer) obj).intValue()];
                r75Var.Y(true);
                break;
            case 16:
                ((ab5) obj2).c();
                break;
            case 17:
                ((hi5) obj2).c(true);
                break;
            case 18:
                ri5 ri5Var = (ri5) obj2;
                ri5Var.f = (ArrayList) obj;
                wa waVar = ri5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 19:
                es5 es5Var = (es5) obj2;
                mga mgaVar = (mga) obj;
                ee9 ee9Var = es5Var.a;
                if (mgaVar != null) {
                    float currentWeight = ee9Var.getCurrentWeight();
                    mgaVar.f = currentWeight;
                    double d = es5Var.p;
                    if (d > 0.0d) {
                        mgaVar.f = (float) ((d / es5Var.q) * currentWeight);
                    }
                    if (mgaVar.a.n() == 4) {
                        mgaVar.k *= mgaVar.f;
                    }
                }
                r08 painting = ee9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new n08(painting, mgaVar, b3));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((b36) obj2).run();
                break;
            case 21:
                ((s66) obj2).q1((HashMap) obj);
                break;
            case 22:
                k86 k86Var = (k86) obj2;
                Long l = (Long) obj;
                int i2 = k86Var.b;
                k86Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : ef7.s1(i2).X1(l);
                if (X1 == null || !X1.bot) {
                    irb.y(null, 2131747857, k86.d(), null);
                    break;
                } else {
                    kq0.a(LaunchActivity.S(), i2, X1);
                    break;
                }
                break;
            case 23:
                ((wa6) obj2).c0();
                break;
            case 24:
                jj6 jj6Var = (jj6) obj2;
                String str3 = (String) obj;
                ed4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    jj6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                zj6 zj6Var = (zj6) obj2;
                List list = (List) obj;
                if (zj6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        uhc uhcVar = (uhc) list.get(0);
                        Context context = zj6Var.getContext();
                        mh0 a = gk4.a(context, uhcVar);
                        ak6 ak6Var = zj6Var.h0;
                        trbVar = ((e) ak6Var).resourceProvider;
                        fnb fnbVar = new fnb(context, trbVar);
                        if (a.b != null) {
                            fnbVar.g(xd6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            fnbVar.g(xd6.M0(2131750477, null), xd6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            fnbVar.g(xd6.M0(2131750478, null), a.c.startsWith("+") ? ka8.f().e(a.c) : a.c, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(fnbVar, rwe.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        trbVar2 = ((e) ak6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, context);
                        String M0 = xd6.M0(2131750474, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(xd6.M0(2131750479, null), new g44(zj6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        idVar.setOnDismissListener(new cf(zj6Var, idVar, zArr, b2));
                        zj6Var.d0 = idVar;
                        idVar.show();
                        break;
                    } else {
                        zj6Var.t(false);
                        break;
                    }
                }
                break;
            case 26:
                yz7 yz7Var = (yz7) obj2;
                TextureView textureView = (TextureView) obj;
                yz7Var.y0 = textureView;
                if (textureView != null) {
                    yz7Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                b87 b87Var = (b87) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = b87Var.e.a;
                g77 g77Var = b87Var.f;
                if (((y77) arrayList.get(g77Var.getCurrentPosition())).a != num.intValue()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (((y77) arrayList.get(i3)).a == num.intValue()) {
                                i = i3;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (g77Var.getCurrentPosition() != i) {
                        g77Var.F(i);
                        break;
                    }
                }
                break;
            case 28:
                v77 v77Var = (v77) obj2;
                v77Var.n.y(v77Var.f.U((View) obj));
                break;
            default:
                z87 z87Var = (z87) obj2;
                Integer num2 = (Integer) obj;
                z87Var.getClass();
                boolean z = num2.intValue() - z87Var.d.d > hl.M(20.0f);
                z87Var.b0 = z;
                float f = z87Var.c0;
                if (z) {
                    f = Math.min(f, (z87Var.F.getHeight() - num2.intValue()) - z87Var.d0.getMeasuredHeight());
                }
                z87Var.d0.animate().translationY(f - z87Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                break;
        }
    }
}
