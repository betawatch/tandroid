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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi3 implements cnc {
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
    @Override // cnc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vi0 vi0Var;
        cyb cybVar;
        cyb cybVar2;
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
                oj7.s1(((fn3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 3:
                TLRPC.User user = (TLRPC.User) obj;
                f6a f6aVar = (f6a) ((lo3) obj2);
                vl3 vl3Var = f6aVar.L0;
                if (user != null) {
                    om3 om3Var = vl3Var.M0;
                    if (om3Var != null) {
                        om3Var.g3();
                    }
                    oj7.s1(vl3Var.K0).H3(null, user, null, 0, null, false, false);
                    f6aVar.Q(user.id, user);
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
                ct3 ct3Var = (ct3) obj2;
                bpc bpcVar = (bpc) obj;
                db7 db7Var = ct3Var.c;
                if (db7Var != null) {
                    db7Var.r0 = bpcVar;
                    MediaController.y().e0(ct3Var.c, false, true, false);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                break;
            case 7:
                wy3 wy3Var = (wy3) obj2;
                if (wy3Var != null) {
                    wy3Var.run();
                    break;
                }
                break;
            case 8:
                i64 i64Var = (i64) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (i64Var.e ? 2 : i64Var.d ? 0 : 1)) {
                    i64Var.d = intValue == 0;
                    i64Var.e = intValue == 2;
                    zp0 zp0Var = i64Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(i64Var.c), Boolean.valueOf(i64Var.d), Boolean.valueOf(i64Var.e));
                    }
                    if (i64Var.d && i64Var.getParentLayout() != null) {
                        for (e eVar : i64Var.getParentLayout().getFragmentStack()) {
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
                ((il4) obj2).e.h0(true);
                break;
            case 10:
                po4 po4Var = (po4) obj2;
                po4Var.h(-1.0f);
                bm.g3(new si4(po4Var, (Runnable) obj, b2), 80L);
                break;
            case 11:
                ((dy4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + bm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 12:
                ((m05) obj2).F((TLObject) obj);
                break;
            case 13:
                s35 s35Var = (s35) obj2;
                List list = (List) obj;
                if (s35Var.getContext() != null && !s35Var.I) {
                    ArrayList c = xo0.c(1, list);
                    s35Var.Q1 = c;
                    List d = xo0.d(c);
                    s35Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        s35Var.W0();
                        vjc vjcVar = s35Var.P1;
                        if (vjcVar != null) {
                            vjcVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 14:
                ((r35) obj2).a();
                break;
            case 15:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 16:
                String str = (String) obj;
                ib5.m("approve session", str);
                ((wa5) obj2).a(str);
                break;
            case 17:
                ac5 ac5Var = (ac5) obj2;
                ac5Var.w = ac5Var.d[((Integer) obj).intValue()];
                ac5Var.a0(true);
                break;
            case 18:
                ((mf5) obj2).c();
                break;
            case 19:
                ((rm5) obj2).c(true);
                break;
            case 20:
                an5 an5Var = (an5) obj2;
                an5Var.f = (ArrayList) obj;
                za zaVar = an5Var.a;
                if (zaVar.H) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 21:
                nw5 nw5Var = (nw5) obj2;
                ema emaVar = (ema) obj;
                rj9 rj9Var = nw5Var.a;
                if (emaVar != null) {
                    float currentWeight = rj9Var.getCurrentWeight();
                    emaVar.f = currentWeight;
                    double d2 = nw5Var.p;
                    if (d2 > 0.0d) {
                        emaVar.f = (float) ((d2 / nw5Var.q) * currentWeight);
                    }
                    if (emaVar.a.n() == 4) {
                        emaVar.k *= emaVar.f;
                    }
                }
                e68 painting = rj9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new a68(painting, emaVar, b3));
                    break;
                }
                break;
            case 22:
                String str2 = LaunchActivity.D1;
                ((n76) obj2).run();
                break;
            case 23:
                ((eb6) obj2).k1((HashMap) obj);
                break;
            case 24:
                xc6 xc6Var = (xc6) obj2;
                Long l = (Long) obj;
                int i3 = xc6Var.b;
                xc6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : oj7.s1(i3).X1(l);
                if (X1 == null || !X1.bot) {
                    n4c.x(null, 2131747780, xc6.d(), null);
                    break;
                } else {
                    tr0.a(LaunchActivity.S(), i3, X1);
                    break;
                }
                break;
            case 25:
                ((jf6) obj2).e0();
                break;
            case 26:
                xn6 xn6Var = (xn6) obj2;
                String str3 = (String) obj;
                cg4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    xn6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                mo6 mo6Var = (mo6) obj2;
                List list2 = (List) obj;
                no6 no6Var = mo6Var.h0;
                if (mo6Var.o()) {
                    if (list2 != null) {
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            vi0Var = dn4.a(mo6Var.getContext(), (ioc) list2.get(i4));
                            String str4 = vi0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = yf8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        ilc h = ilc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == no6Var.F && (f = h.f()) != null && i5.equals(yf8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (vi0Var == null) {
                                Context context = mo6Var.getContext();
                                cybVar = ((e) no6Var).resourceProvider;
                                ptb ptbVar = new ptb(context, cybVar);
                                if (vi0Var.b != null) {
                                    ptbVar.g(ki6.M0(2131750482, null), vi0Var.b, null, null);
                                }
                                if (vi0Var.a >= 0) {
                                    ptbVar.g(ki6.M0(2131750479, null), ki6.a0(null, null, 2131750478, Integer.valueOf(vi0Var.a + 1)), null, null);
                                }
                                if (vi0Var.c != null) {
                                    ptbVar.g(ki6.M0(2131750480, null), vi0Var.c.startsWith("+") ? yf8.g().f(vi0Var.c) : vi0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(ptbVar, l3f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                cybVar2 = ((e) no6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar2, context);
                                String M0 = ki6.M0(2131750476, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ki6.M0(2131750477, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(ki6.M0(2131750481, null), new v64(mo6Var, zArr, (byte) 28));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                deVar.setOnDismissListener(new xf(mo6Var, deVar, zArr, b2));
                                mo6Var.d0 = deVar;
                                deVar.show();
                                break;
                            } else {
                                mo6Var.t(false);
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
                l58 l58Var = (l58) obj2;
                TextureView textureView = (TextureView) obj;
                l58Var.y0 = textureView;
                if (textureView != null) {
                    l58Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                fc7 fc7Var = (fc7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = fc7Var.e.a;
                jb7 jb7Var = fc7Var.f;
                if (((cc7) arrayList.get(jb7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((cc7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (jb7Var.getCurrentPosition() != i2) {
                        jb7Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
