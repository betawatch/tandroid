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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi3 implements zmc {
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
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vi0 vi0Var;
        ayb aybVar;
        ayb aybVar2;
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
                mj7.s1(((fn3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 3:
                TLRPC.User user = (TLRPC.User) obj;
                d6a d6aVar = (d6a) ((lo3) obj2);
                vl3 vl3Var = d6aVar.L0;
                if (user != null) {
                    om3 om3Var = vl3Var.M0;
                    if (om3Var != null) {
                        om3Var.g3();
                    }
                    mj7.s1(vl3Var.K0).H3(null, user, null, 0, null, false, false);
                    d6aVar.Q(user.id, user);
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
                zoc zocVar = (zoc) obj;
                bb7 bb7Var = ct3Var.c;
                if (bb7Var != null) {
                    bb7Var.r0 = zocVar;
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
                ((by4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + bm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 12:
                ((k05) obj2).F((TLObject) obj);
                break;
            case 13:
                q35 q35Var = (q35) obj2;
                List list = (List) obj;
                if (q35Var.getContext() != null && !q35Var.I) {
                    ArrayList c = xo0.c(1, list);
                    q35Var.Q1 = c;
                    List d = xo0.d(c);
                    q35Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        q35Var.W0();
                        tjc tjcVar = q35Var.P1;
                        if (tjcVar != null) {
                            tjcVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 14:
                ((p35) obj2).a();
                break;
            case 15:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 16:
                String str = (String) obj;
                fb5.m("approve session", str);
                ((ta5) obj2).a(str);
                break;
            case 17:
                yb5 yb5Var = (yb5) obj2;
                yb5Var.w = yb5Var.d[((Integer) obj).intValue()];
                yb5Var.a0(true);
                break;
            case 18:
                ((kf5) obj2).c();
                break;
            case 19:
                ((pm5) obj2).c(true);
                break;
            case 20:
                ym5 ym5Var = (ym5) obj2;
                ym5Var.f = (ArrayList) obj;
                za zaVar = ym5Var.a;
                if (zaVar.H) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 21:
                lw5 lw5Var = (lw5) obj2;
                cma cmaVar = (cma) obj;
                pj9 pj9Var = lw5Var.a;
                if (cmaVar != null) {
                    float currentWeight = pj9Var.getCurrentWeight();
                    cmaVar.f = currentWeight;
                    double d2 = lw5Var.p;
                    if (d2 > 0.0d) {
                        cmaVar.f = (float) ((d2 / lw5Var.q) * currentWeight);
                    }
                    if (cmaVar.a.n() == 4) {
                        cmaVar.k *= cmaVar.f;
                    }
                }
                c68 painting = pj9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new y58(painting, cmaVar, b3));
                    break;
                }
                break;
            case 22:
                String str2 = LaunchActivity.D1;
                ((k76) obj2).run();
                break;
            case 23:
                ((cb6) obj2).k1((HashMap) obj);
                break;
            case 24:
                vc6 vc6Var = (vc6) obj2;
                Long l = (Long) obj;
                int i3 = vc6Var.b;
                vc6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : mj7.s1(i3).X1(l);
                if (X1 == null || !X1.bot) {
                    l4c.x(null, 2131747780, vc6.d(), null);
                    break;
                } else {
                    tr0.a(LaunchActivity.S(), i3, X1);
                    break;
                }
                break;
            case 25:
                ((hf6) obj2).e0();
                break;
            case 26:
                vn6 vn6Var = (vn6) obj2;
                String str3 = (String) obj;
                cg4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    vn6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                ko6 ko6Var = (ko6) obj2;
                List list2 = (List) obj;
                lo6 lo6Var = ko6Var.h0;
                if (ko6Var.o()) {
                    if (list2 != null) {
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            vi0Var = dn4.a(ko6Var.getContext(), (foc) list2.get(i4));
                            String str4 = vi0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = wf8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        glc h = glc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == lo6Var.F && (f = h.f()) != null && i5.equals(wf8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (vi0Var == null) {
                                Context context = ko6Var.getContext();
                                aybVar = ((e) lo6Var).resourceProvider;
                                mtb mtbVar = new mtb(context, aybVar);
                                if (vi0Var.b != null) {
                                    mtbVar.g(ii6.M0(2131750482, null), vi0Var.b, null, null);
                                }
                                if (vi0Var.a >= 0) {
                                    mtbVar.g(ii6.M0(2131750479, null), ii6.a0(null, null, 2131750478, Integer.valueOf(vi0Var.a + 1)), null, null);
                                }
                                if (vi0Var.c != null) {
                                    mtbVar.g(ii6.M0(2131750480, null), vi0Var.c.startsWith("+") ? wf8.g().f(vi0Var.c) : vi0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(mtbVar, j3f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                aybVar2 = ((e) lo6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, context);
                                String M0 = ii6.M0(2131750476, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = ii6.M0(2131750477, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(ii6.M0(2131750481, null), new v64(ko6Var, zArr, (byte) 28));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                deVar.setOnDismissListener(new xf(ko6Var, deVar, zArr, b2));
                                ko6Var.d0 = deVar;
                                deVar.show();
                                break;
                            } else {
                                ko6Var.t(false);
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
                j58 j58Var = (j58) obj2;
                TextureView textureView = (TextureView) obj;
                j58Var.y0 = textureView;
                if (textureView != null) {
                    j58Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                dc7 dc7Var = (dc7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = dc7Var.e.a;
                hb7 hb7Var = dc7Var.f;
                if (((ac7) arrayList.get(hb7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((ac7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (hb7Var.getCurrentPosition() != i2) {
                        hb7Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
