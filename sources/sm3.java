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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm3 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sm3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d2, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019f  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vi0 vi0Var;
        rxb rxbVar;
        rxb rxbVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        byte b2 = 6;
        int i2 = 0;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ym3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                ij7.s1(((fn3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                z5a z5aVar = (z5a) ((lo3) obj2);
                ul3 ul3Var = z5aVar.L0;
                if (user != null) {
                    nm3 nm3Var = ul3Var.M0;
                    if (nm3Var != null) {
                        nm3Var.g3();
                    }
                    ij7.s1(ul3Var.K0).H3(null, user, null, 0, null, false, false);
                    z5aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                xp3 xp3Var = (xp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (xp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(xp3Var.B())) {
                            if (xp3Var.J == null) {
                                xp3Var.J = xp3Var.B();
                            }
                            xp3Var.G(false);
                            xp3Var.y(charSequence2);
                            xp3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    xp3Var.getClass();
                    break;
                }
                break;
            case 4:
                zs3 zs3Var = (zs3) obj2;
                qoc qocVar = (qoc) obj;
                xa7 xa7Var = zs3Var.c;
                if (xa7Var != null) {
                    xa7Var.r0 = qocVar;
                    MediaController.y().e0(zs3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                ty3 ty3Var = (ty3) obj2;
                if (ty3Var != null) {
                    ty3Var.run();
                    break;
                }
                break;
            case 7:
                f64 f64Var = (f64) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (f64Var.e ? 2 : f64Var.d ? 0 : 1)) {
                    f64Var.d = intValue == 0;
                    f64Var.e = intValue == 2;
                    zp0 zp0Var = f64Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(f64Var.c), Boolean.valueOf(f64Var.d), Boolean.valueOf(f64Var.e));
                    }
                    if (f64Var.d && f64Var.getParentLayout() != null) {
                        for (e eVar : f64Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof nm3) {
                                fl3 fl3Var = ((nm3) eVar).H3;
                                if (fl3Var.c()) {
                                    fl3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((fl4) obj2).e.h0(true);
                break;
            case 9:
                mo4 mo4Var = (mo4) obj2;
                mo4Var.h(-1.0f);
                bm.g3(new pi4(mo4Var, (Runnable) obj, b2), 80L);
                break;
            case 10:
                ((yx4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + bm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((h05) obj2).F((TLObject) obj);
                break;
            case 12:
                n35 n35Var = (n35) obj2;
                List list = (List) obj;
                if (n35Var.getContext() != null && !n35Var.I) {
                    ArrayList c = xo0.c(1, list);
                    n35Var.Q1 = c;
                    List d = xo0.d(c);
                    n35Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        n35Var.W0();
                        kjc kjcVar = n35Var.P1;
                        if (kjcVar != null) {
                            kjcVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((m35) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                cb5.m("approve session", str);
                ((qa5) obj2).a(str);
                break;
            case 16:
                vb5 vb5Var = (vb5) obj2;
                vb5Var.w = vb5Var.d[((Integer) obj).intValue()];
                vb5Var.a0(true);
                break;
            case 17:
                ((hf5) obj2).c();
                break;
            case 18:
                ((mm5) obj2).c(true);
                break;
            case 19:
                vm5 vm5Var = (vm5) obj2;
                vm5Var.f = (ArrayList) obj;
                za zaVar = vm5Var.a;
                if (zaVar.H) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 20:
                iw5 iw5Var = (iw5) obj2;
                yla ylaVar = (yla) obj;
                lj9 lj9Var = iw5Var.a;
                if (ylaVar != null) {
                    float currentWeight = lj9Var.getCurrentWeight();
                    ylaVar.f = currentWeight;
                    double d2 = iw5Var.p;
                    if (d2 > 0.0d) {
                        ylaVar.f = (float) ((d2 / iw5Var.q) * currentWeight);
                    }
                    if (ylaVar.a.n() == 4) {
                        ylaVar.k *= ylaVar.f;
                    }
                }
                y58 painting = lj9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new u58(painting, ylaVar, b3));
                    break;
                }
                break;
            case 21:
                String str2 = LaunchActivity.D1;
                ((h76) obj2).run();
                break;
            case 22:
                ((za6) obj2).k1((HashMap) obj);
                break;
            case 23:
                sc6 sc6Var = (sc6) obj2;
                Long l = (Long) obj;
                int i3 = sc6Var.b;
                sc6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : ij7.s1(i3).X1(l);
                if (X1 == null || !X1.bot) {
                    c4c.x(null, 2131747780, sc6.d(), null);
                    break;
                } else {
                    tr0.a(LaunchActivity.S(), i3, X1);
                    break;
                }
                break;
            case 24:
                ((ef6) obj2).e0();
                break;
            case 25:
                sn6 sn6Var = (sn6) obj2;
                String str3 = (String) obj;
                zf4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    sn6Var.b.setLoading(false);
                    break;
                }
                break;
            case 26:
                ho6 ho6Var = (ho6) obj2;
                List list2 = (List) obj;
                io6 io6Var = ho6Var.h0;
                if (ho6Var.o()) {
                    if (list2 != null) {
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            vi0Var = an4.a(ho6Var.getContext(), (wnc) list2.get(i4));
                            String str4 = vi0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = sf8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        wkc h = wkc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == io6Var.F && (f = h.f()) != null && i5.equals(sf8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (vi0Var == null) {
                                Context context = ho6Var.getContext();
                                rxbVar = ((e) io6Var).resourceProvider;
                                ctb ctbVar = new ctb(context, rxbVar);
                                if (vi0Var.b != null) {
                                    ctbVar.g(fi6.M0(2131750482, null), vi0Var.b, null, null);
                                }
                                if (vi0Var.a >= 0) {
                                    ctbVar.g(fi6.M0(2131750479, null), fi6.a0(null, null, 2131750478, Integer.valueOf(vi0Var.a + 1)), null, null);
                                }
                                if (vi0Var.c != null) {
                                    ctbVar.g(fi6.M0(2131750480, null), vi0Var.c.startsWith("+") ? sf8.g().f(vi0Var.c) : vi0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(ctbVar, x2f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                rxbVar2 = ((e) io6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, context);
                                String M0 = fi6.M0(2131750476, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = fi6.M0(2131750477, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(fi6.M0(2131750481, null), new s64(ho6Var, zArr, (byte) 28));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                deVar.setOnDismissListener(new xf(ho6Var, deVar, zArr, b2));
                                ho6Var.d0 = deVar;
                                deVar.show();
                                break;
                            } else {
                                ho6Var.t(false);
                                break;
                            }
                        }
                    }
                    vi0Var = null;
                    if (vi0Var == null) {
                    }
                }
                break;
            case 27:
                f58 f58Var = (f58) obj2;
                TextureView textureView = (TextureView) obj;
                f58Var.y0 = textureView;
                if (textureView != null) {
                    f58Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 28:
                yb7 yb7Var = (yb7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = yb7Var.e.a;
                db7 db7Var = yb7Var.f;
                if (((vb7) arrayList.get(db7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((vb7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (db7Var.getCurrentPosition() != i2) {
                        db7Var.E(i2);
                        break;
                    }
                }
                break;
            default:
                sb7 sb7Var = (sb7) obj2;
                sb7Var.n.y(sb7Var.f.V((View) obj));
                break;
        }
    }
}
