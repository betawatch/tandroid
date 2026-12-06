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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm3 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cm3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mkc
    public final void a(Object obj) {
        nvb nvbVar;
        nvb nvbVar2;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((im3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                qh7.s1(((pm3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                j4a j4aVar = (j4a) ((wn3) obj2);
                el3 el3Var = j4aVar.L0;
                if (user != null) {
                    xl3 xl3Var = el3Var.M0;
                    if (xl3Var != null) {
                        xl3Var.f3();
                    }
                    qh7.s1(el3Var.K0).H3(null, user, null, 0, null, false, false);
                    j4aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                ip3 ip3Var = (ip3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (ip3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(ip3Var.B())) {
                            if (ip3Var.J == null) {
                                ip3Var.J = ip3Var.B();
                            }
                            ip3Var.G(false);
                            ip3Var.y(charSequence2);
                            ip3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    ip3Var.getClass();
                    break;
                }
                break;
            case 4:
                js3 js3Var = (js3) obj2;
                lmc lmcVar = (lmc) obj;
                k97 k97Var = js3Var.c;
                if (k97Var != null) {
                    k97Var.r0 = lmcVar;
                    MediaController.z().j0(js3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                dy3 dy3Var = (dy3) obj2;
                if (dy3Var != null) {
                    dy3Var.run();
                    break;
                }
                break;
            case 7:
                p54 p54Var = (p54) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (p54Var.e ? 2 : p54Var.d ? 0 : 1)) {
                    p54Var.d = intValue == 0;
                    p54Var.e = intValue == 2;
                    tp0 tp0Var = p54Var.h;
                    if (tp0Var != null) {
                        tp0Var.a(Boolean.valueOf(p54Var.c), Boolean.valueOf(p54Var.d), Boolean.valueOf(p54Var.e));
                    }
                    if (p54Var.d && p54Var.getParentLayout() != null) {
                        for (e eVar : p54Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof xl3) {
                                pk3 pk3Var = ((xl3) eVar).H3;
                                if (pk3Var.c()) {
                                    pk3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((pk4) obj2).e.g0(true);
                break;
            case 9:
                un4 un4Var = (un4) obj2;
                un4Var.h(-1.0f);
                ul.f3(new zh4(un4Var, (Runnable) obj, (byte) 7), 80L);
                break;
            case 10:
                ((hx4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + ul.M(80.0f)).setDuration(250L).setInterpolator(jb.w).start();
                break;
            case 11:
                ((pz4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((v15) obj2).a();
                break;
            case 13:
                ((ua) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                h95.m("approve session", str);
                ((v85) obj2).a(str);
                break;
            case 15:
                y95 y95Var = (y95) obj2;
                y95Var.w = y95Var.d[((Integer) obj).intValue()];
                y95Var.Z(true);
                break;
            case 16:
                ((id5) obj2).c();
                break;
            case 17:
                ((ok5) obj2).c(true);
                break;
            case 18:
                xk5 xk5Var = (xk5) obj2;
                xk5Var.f = (ArrayList) obj;
                ya yaVar = xk5Var.a;
                if (yaVar.H) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
            case 19:
                ku5 ku5Var = (ku5) obj2;
                zja zjaVar = (zja) obj;
                ph9 ph9Var = ku5Var.a;
                if (zjaVar != null) {
                    float currentWeight = ph9Var.getCurrentWeight();
                    zjaVar.f = currentWeight;
                    double d = ku5Var.p;
                    if (d > 0.0d) {
                        zjaVar.f = (float) ((d / ku5Var.q) * currentWeight);
                    }
                    if (zjaVar.a.n() == 4) {
                        zjaVar.k *= zjaVar.f;
                    }
                }
                a48 painting = ph9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new w38(painting, zjaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((i56) obj2).run();
                break;
            case 21:
                ((z86) obj2).k1((HashMap) obj);
                break;
            case 22:
                sa6 sa6Var = (sa6) obj2;
                Long l = (Long) obj;
                int i2 = sa6Var.b;
                sa6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : qh7.s1(i2).X1(l);
                if (X1 == null || !X1.bot) {
                    pvb.x(null, 2131747813, sa6.d(), null);
                    break;
                } else {
                    nr0.a(LaunchActivity.S(), i2, X1);
                    break;
                }
                break;
            case 23:
                ((ed6) obj2).d0();
                break;
            case 24:
                rl6 rl6Var = (rl6) obj2;
                String str3 = (String) obj;
                if4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    rl6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                hm6 hm6Var = (hm6) obj2;
                List list = (List) obj;
                if (hm6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        slc slcVar = (slc) list.get(0);
                        Context context = hm6Var.getContext();
                        pi0 a = im4.a(context, slcVar);
                        im6 im6Var = hm6Var.h0;
                        nvbVar = ((e) im6Var).resourceProvider;
                        zqb zqbVar = new zqb(context, nvbVar);
                        if (a.b != null) {
                            zqbVar.g(fg6.M0(2131750481, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            zqbVar.g(fg6.M0(2131750478, null), fg6.a0(null, null, 2131750477, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            zqbVar.g(fg6.M0(2131750479, null), a.c.startsWith("+") ? ud8.g().f(a.c) : a.c, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(zqbVar, n0f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        nvbVar2 = ((e) im6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, context);
                        String M0 = fg6.M0(2131750475, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131750476, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(fg6.M0(2131750480, null), new c64(hm6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        wdVar.setOnDismissListener(new rf(hm6Var, wdVar, zArr, (byte) 6));
                        hm6Var.d0 = wdVar;
                        wdVar.show();
                        break;
                    } else {
                        hm6Var.t(false);
                        break;
                    }
                }
                break;
            case 26:
                h38 h38Var = (h38) obj2;
                TextureView textureView = (TextureView) obj;
                h38Var.y0 = textureView;
                if (textureView != null) {
                    h38Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                ma7 ma7Var = (ma7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = ma7Var.e.a;
                r97 r97Var = ma7Var.f;
                if (((ja7) arrayList.get(r97Var.getCurrentPosition())).a != num.intValue()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (((ja7) arrayList.get(i3)).a == num.intValue()) {
                                i = i3;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (r97Var.getCurrentPosition() != i) {
                        r97Var.E(i);
                        break;
                    }
                }
                break;
            case 28:
                ga7 ga7Var = (ga7) obj2;
                ga7Var.n.y(ga7Var.f.U((View) obj));
                break;
            default:
                kb7 kb7Var = (kb7) obj2;
                Integer num2 = (Integer) obj;
                kb7Var.getClass();
                boolean z = num2.intValue() - kb7Var.d.d > ul.M(20.0f);
                kb7Var.b0 = z;
                float f = kb7Var.c0;
                if (z) {
                    f = Math.min(f, (kb7Var.F.getHeight() - num2.intValue()) - kb7Var.d0.getMeasuredHeight());
                }
                kb7Var.d0.animate().translationY(f - kb7Var.d0.getTop()).setDuration(250L).setInterpolator(jb.w).start();
                break;
        }
    }
}
