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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm3 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fm3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0129, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f7  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vi0 vi0Var;
        ewb ewbVar;
        ewb ewbVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((lm3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                li7.s1(((sm3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                v4a v4aVar = (v4a) ((yn3) obj2);
                hl3 hl3Var = v4aVar.L0;
                if (user != null) {
                    am3 am3Var = hl3Var.M0;
                    if (am3Var != null) {
                        am3Var.g3();
                    }
                    li7.s1(hl3Var.K0).H3(null, user, null, 0, null, false, false);
                    v4aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                kp3 kp3Var = (kp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (kp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(kp3Var.B())) {
                            if (kp3Var.J == null) {
                                kp3Var.J = kp3Var.B();
                            }
                            kp3Var.G(false);
                            kp3Var.y(charSequence2);
                            kp3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    kp3Var.getClass();
                    break;
                }
                break;
            case 4:
                ls3 ls3Var = (ls3) obj2;
                wmc wmcVar = (wmc) obj;
                ca7 ca7Var = ls3Var.c;
                if (ca7Var != null) {
                    ca7Var.r0 = wmcVar;
                    MediaController.y().f0(ls3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                fy3 fy3Var = (fy3) obj2;
                if (fy3Var != null) {
                    fy3Var.run();
                    break;
                }
                break;
            case 7:
                r54 r54Var = (r54) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (r54Var.e ? 2 : r54Var.d ? 0 : 1)) {
                    r54Var.d = intValue == 0;
                    r54Var.e = intValue == 2;
                    zp0 zp0Var = r54Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(r54Var.c), Boolean.valueOf(r54Var.d), Boolean.valueOf(r54Var.e));
                    }
                    if (r54Var.d && r54Var.getParentLayout() != null) {
                        for (e eVar : r54Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof am3) {
                                sk3 sk3Var = ((am3) eVar).H3;
                                if (sk3Var.c()) {
                                    sk3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((tk4) obj2).e.h0(true);
                break;
            case 9:
                yn4 yn4Var = (yn4) obj2;
                yn4Var.h(-1.0f);
                am.g3(new ci4(yn4Var, (Runnable) obj, (byte) 8), 80L);
                break;
            case 10:
                ((kx4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + am.M(80.0f)).setDuration(250L).setInterpolator(jb.w).start();
                break;
            case 11:
                ((rz4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((z25) obj2).a();
                break;
            case 13:
                ((ua) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                la5.m("approve session", str);
                ((z95) obj2).a(str);
                break;
            case 15:
                db5 db5Var = (db5) obj2;
                db5Var.w = db5Var.d[((Integer) obj).intValue()];
                db5Var.a0(true);
                break;
            case 16:
                ((me5) obj2).c();
                break;
            case 17:
                ((rl5) obj2).c(true);
                break;
            case 18:
                am5 am5Var = (am5) obj2;
                am5Var.f = (ArrayList) obj;
                ya yaVar = am5Var.a;
                if (yaVar.H) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
            case 19:
                nv5 nv5Var = (nv5) obj2;
                oka okaVar = (oka) obj;
                ji9 ji9Var = nv5Var.a;
                if (okaVar != null) {
                    float currentWeight = ji9Var.getCurrentWeight();
                    okaVar.f = currentWeight;
                    double d = nv5Var.p;
                    if (d > 0.0d) {
                        okaVar.f = (float) ((d / nv5Var.q) * currentWeight);
                    }
                    if (okaVar.a.n() == 4) {
                        okaVar.k *= okaVar.f;
                    }
                }
                x48 painting = ji9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new s48(painting, okaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.D1;
                ((l66) obj2).run();
                break;
            case 21:
                ((da6) obj2).k1((HashMap) obj);
                break;
            case 22:
                wb6 wb6Var = (wb6) obj2;
                Long l = (Long) obj;
                int i3 = wb6Var.b;
                wb6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : li7.s1(i3).X1(l);
                if (X1 == null || !X1.bot) {
                    gwb.x(null, 2131747796, wb6.d(), null);
                    break;
                } else {
                    tr0.a(LaunchActivity.S(), i3, X1);
                    break;
                }
                break;
            case 23:
                ((ie6) obj2).e0();
                break;
            case 24:
                wm6 wm6Var = (wm6) obj2;
                String str3 = (String) obj;
                lf4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    wm6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                mn6 mn6Var = (mn6) obj2;
                List list = (List) obj;
                nn6 nn6Var = mn6Var.h0;
                if (mn6Var.o()) {
                    if (list != null) {
                        int i4 = 0;
                        while (i4 < list.size()) {
                            vi0Var = mm4.a(mn6Var.getContext(), (dmc) list.get(i4));
                            String str4 = vi0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = qe8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        djc h = djc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == nn6Var.F && (f = h.f()) != null && i5.equals(qe8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (vi0Var == null) {
                                Context context = mn6Var.getContext();
                                ewbVar = ((e) nn6Var).resourceProvider;
                                qrb qrbVar = new qrb(context, ewbVar);
                                if (vi0Var.b != null) {
                                    qrbVar.g(jh6.M0(2131750482, null), vi0Var.b, null, null);
                                }
                                if (vi0Var.a >= 0) {
                                    qrbVar.g(jh6.M0(2131750479, null), jh6.a0(null, null, 2131750478, Integer.valueOf(vi0Var.a + 1)), null, null);
                                }
                                if (vi0Var.c != null) {
                                    qrbVar.g(jh6.M0(2131750480, null), vi0Var.c.startsWith("+") ? qe8.g().f(vi0Var.c) : vi0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(qrbVar, b1f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                ewbVar2 = ((e) nn6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, context);
                                String M0 = jh6.M0(2131750476, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131750477, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(jh6.M0(2131750481, null), new e64(mn6Var, zArr, (byte) 27));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                ceVar.setOnDismissListener(new wf(mn6Var, ceVar, zArr, (byte) 6));
                                mn6Var.d0 = ceVar;
                                ceVar.show();
                                break;
                            } else {
                                mn6Var.t(false);
                                break;
                            }
                        }
                    }
                    vi0Var = null;
                    if (vi0Var == null) {
                    }
                }
                break;
            case 26:
                c48 c48Var = (c48) obj2;
                TextureView textureView = (TextureView) obj;
                c48Var.y0 = textureView;
                if (textureView != null) {
                    c48Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                eb7 eb7Var = (eb7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = eb7Var.e.a;
                ia7 ia7Var = eb7Var.f;
                if (((bb7) arrayList.get(ia7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((bb7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (ia7Var.getCurrentPosition() != i2) {
                        ia7Var.C(i2);
                        break;
                    }
                }
                break;
            case 28:
                ya7 ya7Var = (ya7) obj2;
                ya7Var.n.y(ya7Var.f.U((View) obj));
                break;
            default:
                dc7 dc7Var = (dc7) obj2;
                Integer num2 = (Integer) obj;
                dc7Var.getClass();
                boolean z = num2.intValue() - dc7Var.d.d > am.M(20.0f);
                dc7Var.b0 = z;
                float f2 = dc7Var.c0;
                if (z) {
                    f2 = Math.min(f2, (dc7Var.F.getHeight() - num2.intValue()) - dc7Var.d0.getMeasuredHeight());
                }
                dc7Var.d0.animate().translationY(f2 - dc7Var.d0.getTop()).setDuration(250L).setInterpolator(jb.w).start();
                break;
        }
    }
}
