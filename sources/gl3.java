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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl3 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rfc
    public final void a(Object obj) {
        wqb wqbVar;
        wqb wqbVar2;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ml3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                ye7.t1(((tl3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                a0a a0aVar = (a0a) ((an3) obj2);
                hk3 hk3Var = a0aVar.L0;
                if (user != null) {
                    bl3 bl3Var = hk3Var.M0;
                    if (bl3Var != null) {
                        bl3Var.g3();
                    }
                    ye7.t1(hk3Var.K0).H3(null, user, null, 0, null, false, false);
                    a0aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                io3 io3Var = (io3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (io3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(io3Var.B())) {
                            if (io3Var.J == null) {
                                io3Var.J = io3Var.B();
                            }
                            io3Var.G(false);
                            io3Var.y(charSequence2);
                            io3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    io3Var.getClass();
                    break;
                }
                break;
            case 4:
                jr3 jr3Var = (jr3) obj2;
                qhc qhcVar = (qhc) obj;
                s67 s67Var = jr3Var.c;
                if (s67Var != null) {
                    s67Var.r0 = qhcVar;
                    MediaController.z().j0(jr3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                zw3 zw3Var = (zw3) obj2;
                if (zw3Var != null) {
                    zw3Var.run();
                    break;
                }
                break;
            case 7:
                m44 m44Var = (m44) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (m44Var.e ? 2 : m44Var.d ? 0 : 1)) {
                    m44Var.d = intValue == 0;
                    m44Var.e = intValue == 2;
                    qp0 qp0Var = m44Var.h;
                    if (qp0Var != null) {
                        qp0Var.a(Boolean.valueOf(m44Var.c), Boolean.valueOf(m44Var.d), Boolean.valueOf(m44Var.e));
                    }
                    if (m44Var.d && m44Var.getParentLayout() != null) {
                        for (e eVar : m44Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof bl3) {
                                sj3 sj3Var = ((bl3) eVar).H3;
                                if (sj3Var.c()) {
                                    sj3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((ni4) obj2).e.g0(true);
                break;
            case 9:
                vl4 vl4Var = (vl4) obj2;
                vl4Var.h(-1.0f);
                hm.d3(new vf4(vl4Var, (Runnable) obj, (byte) 7), 80L);
                break;
            case 10:
                ((cv4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + hm.L(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                break;
            case 11:
                ((jx4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((qz4) obj2).a();
                break;
            case 13:
                ((sa) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                s65.m("approve session", str);
                ((g65) obj2).a(str);
                break;
            case 15:
                j75 j75Var = (j75) obj2;
                j75Var.w = j75Var.d[((Integer) obj).intValue()];
                j75Var.Z(true);
                break;
            case 16:
                ((sa5) obj2).c();
                break;
            case 17:
                ((yh5) obj2).c(true);
                break;
            case 18:
                ii5 ii5Var = (ii5) obj2;
                ii5Var.f = (ArrayList) obj;
                wa waVar = ii5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 19:
                wr5 wr5Var = (wr5) obj2;
                mfa mfaVar = (mfa) obj;
                hd9 hd9Var = wr5Var.a;
                if (mfaVar != null) {
                    float currentWeight = hd9Var.getCurrentWeight();
                    mfaVar.f = currentWeight;
                    double d = wr5Var.p;
                    if (d > 0.0d) {
                        mfaVar.f = (float) ((d / wr5Var.q) * currentWeight);
                    }
                    if (mfaVar.a.n() == 4) {
                        mfaVar.k *= mfaVar.f;
                    }
                }
                wz7 painting = hd9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new sz7(painting, mfaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((t26) obj2).run();
                break;
            case 21:
                ((j66) obj2).q1((HashMap) obj);
                break;
            case 22:
                c86 c86Var = (c86) obj2;
                Long l = (Long) obj;
                int i2 = c86Var.b;
                c86Var.c();
                TLRPC.User Y1 = (l == null || l.longValue() <= 0) ? null : ye7.t1(i2).Y1(l);
                if (Y1 == null || !Y1.bot) {
                    yqb.x(null, 2131747833, c86.d(), null);
                    break;
                } else {
                    kr0.a(LaunchActivity.S(), i2, Y1);
                    break;
                }
                break;
            case 23:
                ((oa6) obj2).d0();
                break;
            case 24:
                bj6 bj6Var = (bj6) obj2;
                String str3 = (String) obj;
                fd4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    bj6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                qj6 qj6Var = (qj6) obj2;
                List list = (List) obj;
                if (qj6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        xgc xgcVar = (xgc) list.get(0);
                        Context context = qj6Var.getContext();
                        mi0 a = ik4.a(context, xgcVar);
                        rj6 rj6Var = qj6Var.h0;
                        wqbVar = ((e) rj6Var).resourceProvider;
                        hmb hmbVar = new hmb(context, wqbVar);
                        if (a.b != null) {
                            hmbVar.g(nd6.M0(2131750456, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            hmbVar.g(nd6.M0(2131750453, null), nd6.a0(null, null, 2131750452, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            hmbVar.g(nd6.M0(2131750454, null), a.c.startsWith("+") ? o98.f().e(a.c) : a.c, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(hmbVar, dve.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        wqbVar2 = ((e) rj6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, context);
                        String M0 = nd6.M0(2131750450, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131750451, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(nd6.M0(2131750455, null), new z44(qj6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        ieVar.setOnDismissListener(new dg(qj6Var, ieVar, zArr, (byte) 6));
                        qj6Var.d0 = ieVar;
                        ieVar.show();
                        break;
                    } else {
                        qj6Var.t(false);
                        break;
                    }
                }
                break;
            case 26:
                cz7 cz7Var = (cz7) obj2;
                TextureView textureView = (TextureView) obj;
                cz7Var.y0 = textureView;
                if (textureView != null) {
                    cz7Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                t77 t77Var = (t77) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = t77Var.e.a;
                y67 y67Var = t77Var.f;
                if (((q77) arrayList.get(y67Var.getCurrentPosition())).a != num.intValue()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (((q77) arrayList.get(i3)).a == num.intValue()) {
                                i = i3;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (y67Var.getCurrentPosition() != i) {
                        y67Var.F(i);
                        break;
                    }
                }
                break;
            case 28:
                n77 n77Var = (n77) obj2;
                n77Var.n.y(n77Var.f.U((View) obj));
                break;
            default:
                r87 r87Var = (r87) obj2;
                Integer num2 = (Integer) obj;
                r87Var.getClass();
                boolean z = num2.intValue() - r87Var.d.d > hm.L(20.0f);
                r87Var.b0 = z;
                float f = r87Var.c0;
                if (z) {
                    f = Math.min(f, (r87Var.F.getHeight() - num2.intValue()) - r87Var.d0.getMeasuredHeight());
                }
                r87Var.d0.animate().translationY(f - r87Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                break;
        }
    }
}
