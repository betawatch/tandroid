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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl3 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // shc
    public final void a(Object obj) {
        ysb ysbVar;
        ysb ysbVar2;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((jl3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                fg7.s1(((ql3) obj2).Q).G3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                b2a b2aVar = (b2a) ((ym3) obj2);
                fk3 fk3Var = b2aVar.L0;
                if (user != null) {
                    yk3 yk3Var = fk3Var.M0;
                    if (yk3Var != null) {
                        yk3Var.f3();
                    }
                    fg7.s1(fk3Var.K0).G3(null, user, null, 0, null, false, false);
                    b2aVar.Q(user.id, user);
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
                kr3 kr3Var = (kr3) obj2;
                sjc sjcVar = (sjc) obj;
                a87 a87Var = kr3Var.c;
                if (a87Var != null) {
                    a87Var.r0 = sjcVar;
                    MediaController.z().j0(kr3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                px3 px3Var = (px3) obj2;
                if (px3Var != null) {
                    px3Var.run();
                    break;
                }
                break;
            case 7:
                q44 q44Var = (q44) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (q44Var.e ? 2 : q44Var.d ? 0 : 1)) {
                    q44Var.d = intValue == 0;
                    q44Var.e = intValue == 2;
                    bp0 bp0Var = q44Var.h;
                    if (bp0Var != null) {
                        bp0Var.a(Boolean.valueOf(q44Var.c), Boolean.valueOf(q44Var.d), Boolean.valueOf(q44Var.e));
                    }
                    if (q44Var.d && q44Var.getParentLayout() != null) {
                        for (e eVar : q44Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof yk3) {
                                qj3 qj3Var = ((yk3) eVar).H3;
                                if (qj3Var.c()) {
                                    qj3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((jj4) obj2).e.f0(true);
                break;
            case 9:
                qm4 qm4Var = (qm4) obj2;
                qm4Var.h(-1.0f);
                gl.e3(new oh4(qm4Var, (Runnable) obj, (byte) 5), 80L);
                break;
            case 10:
                ((zv4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + gl.M(80.0f)).setDuration(250L).setInterpolator(gb.w).start();
                break;
            case 11:
                ((gy4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((m05) obj2).a();
                break;
            case 13:
                ((ra) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                y75.m("approve session", str);
                ((m75) obj2).a(str);
                break;
            case 15:
                p85 p85Var = (p85) obj2;
                p85Var.w = p85Var.d[((Integer) obj).intValue()];
                p85Var.Y(true);
                break;
            case 16:
                ((yb5) obj2).c();
                break;
            case 17:
                ((fj5) obj2).c(true);
                break;
            case 18:
                oj5 oj5Var = (oj5) obj2;
                oj5Var.f = (ArrayList) obj;
                va vaVar = oj5Var.a;
                if (vaVar.H) {
                    vaVar.g3.O(true);
                    break;
                }
                break;
            case 19:
                bt5 bt5Var = (bt5) obj2;
                qha qhaVar = (qha) obj;
                if9 if9Var = bt5Var.a;
                if (qhaVar != null) {
                    float currentWeight = if9Var.getCurrentWeight();
                    qhaVar.f = currentWeight;
                    double d = bt5Var.p;
                    if (d > 0.0d) {
                        qhaVar.f = (float) ((d / bt5Var.q) * currentWeight);
                    }
                    if (qhaVar.a.n() == 4) {
                        qhaVar.k *= qhaVar.f;
                    }
                }
                v18 painting = if9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new r18(painting, qhaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((z36) obj2).run();
                break;
            case 21:
                ((p76) obj2).k1((HashMap) obj);
                break;
            case 22:
                i96 i96Var = (i96) obj2;
                Long l = (Long) obj;
                int i2 = i96Var.b;
                i96Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : fg7.s1(i2).X1(l);
                if (X1 == null || !X1.bot) {
                    nsb.y(null, 2131747857, i96.d(), null);
                    break;
                } else {
                    vq0.a(LaunchActivity.S(), i2, X1);
                    break;
                }
                break;
            case 23:
                ((ub6) obj2).c0();
                break;
            case 24:
                gk6 gk6Var = (gk6) obj2;
                String str3 = (String) obj;
                ae4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    gk6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                xk6 xk6Var = (xk6) obj2;
                List list = (List) obj;
                if (xk6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        zic zicVar = (zic) list.get(0);
                        Context context = xk6Var.getContext();
                        wh0 a = cl4.a(context, zicVar);
                        yk6 yk6Var = xk6Var.h0;
                        ysbVar = ((e) yk6Var).resourceProvider;
                        kob kobVar = new kob(context, ysbVar);
                        if (a.b != null) {
                            kobVar.g(ve6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            kobVar.g(ve6.M0(2131750477, null), ve6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            kobVar.g(ve6.M0(2131750478, null), a.c.startsWith("+") ? ob8.f().e(a.c) : a.c, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(kobVar, uxe.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        ysbVar2 = ((e) yk6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar2, context);
                        String M0 = ve6.M0(2131750474, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ve6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(ve6.M0(2131750479, null), new d54(xk6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        hdVar.setOnDismissListener(new bf(xk6Var, hdVar, zArr, (byte) 6));
                        xk6Var.d0 = hdVar;
                        hdVar.show();
                        break;
                    } else {
                        xk6Var.t(false);
                        break;
                    }
                }
                break;
            case 26:
                c18 c18Var = (c18) obj2;
                TextureView textureView = (TextureView) obj;
                c18Var.y0 = textureView;
                if (textureView != null) {
                    c18Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                c97 c97Var = (c97) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = c97Var.e.a;
                h87 h87Var = c97Var.f;
                if (((z87) arrayList.get(h87Var.getCurrentPosition())).a != num.intValue()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (((z87) arrayList.get(i3)).a == num.intValue()) {
                                i = i3;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (h87Var.getCurrentPosition() != i) {
                        h87Var.E(i);
                        break;
                    }
                }
                break;
            case 28:
                w87 w87Var = (w87) obj2;
                w87Var.n.y(w87Var.f.U((View) obj));
                break;
            default:
                aa7 aa7Var = (aa7) obj2;
                Integer num2 = (Integer) obj;
                aa7Var.getClass();
                boolean z = num2.intValue() - aa7Var.d.d > gl.M(20.0f);
                aa7Var.b0 = z;
                float f = aa7Var.c0;
                if (z) {
                    f = Math.min(f, (aa7Var.F.getHeight() - num2.intValue()) - aa7Var.d0.getMeasuredHeight());
                }
                aa7Var.d0.animate().translationY(f - aa7Var.d0.getTop()).setDuration(250L).setInterpolator(gb.w).start();
                break;
        }
    }
}
