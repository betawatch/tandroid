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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm3 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gm3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0129, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f7  */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ui0 ui0Var;
        iwb iwbVar;
        iwb iwbVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((mm3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                xi7.s1(((tm3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                d5a d5aVar = (d5a) ((zn3) obj2);
                il3 il3Var = d5aVar.L0;
                if (user != null) {
                    bm3 bm3Var = il3Var.M0;
                    if (bm3Var != null) {
                        bm3Var.f3();
                    }
                    xi7.s1(il3Var.K0).H3(null, user, null, 0, null, false, false);
                    d5aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                lp3 lp3Var = (lp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (lp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(lp3Var.B())) {
                            if (lp3Var.J == null) {
                                lp3Var.J = lp3Var.B();
                            }
                            lp3Var.G(false);
                            lp3Var.y(charSequence2);
                            lp3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    lp3Var.getClass();
                    break;
                }
                break;
            case 4:
                ns3 ns3Var = (ns3) obj2;
                gnc gncVar = (gnc) obj;
                pa7 pa7Var = ns3Var.c;
                if (pa7Var != null) {
                    pa7Var.r0 = gncVar;
                    MediaController.z().j0(ns3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                ux3 ux3Var = (ux3) obj2;
                if (ux3Var != null) {
                    ux3Var.run();
                    break;
                }
                break;
            case 7:
                t54 t54Var = (t54) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (t54Var.e ? 2 : t54Var.d ? 0 : 1)) {
                    t54Var.d = intValue == 0;
                    t54Var.e = intValue == 2;
                    yp0 yp0Var = t54Var.h;
                    if (yp0Var != null) {
                        yp0Var.a(Boolean.valueOf(t54Var.c), Boolean.valueOf(t54Var.d), Boolean.valueOf(t54Var.e));
                    }
                    if (t54Var.d && t54Var.getParentLayout() != null) {
                        for (e eVar : t54Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof bm3) {
                                tk3 tk3Var = ((bm3) eVar).H3;
                                if (tk3Var.c()) {
                                    tk3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((uk4) obj2).e.g0(true);
                break;
            case 9:
                zn4 zn4Var = (zn4) obj2;
                zn4Var.h(-1.0f);
                bm.g3(new di4(zn4Var, (Runnable) obj, (byte) 8), 80L);
                break;
            case 10:
                ((mx4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + bm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((tz4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((z25) obj2).a();
                break;
            case 13:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                ma5.m("approve session", str);
                ((aa5) obj2).a(str);
                break;
            case 15:
                db5 db5Var = (db5) obj2;
                db5Var.w = db5Var.d[((Integer) obj).intValue()];
                db5Var.Z(true);
                break;
            case 16:
                ((me5) obj2).c();
                break;
            case 17:
                ((sl5) obj2).c(true);
                break;
            case 18:
                bm5 bm5Var = (bm5) obj2;
                bm5Var.f = (ArrayList) obj;
                za zaVar = bm5Var.a;
                if (zaVar.H) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 19:
                ov5 ov5Var = (ov5) obj2;
                uka ukaVar = (uka) obj;
                si9 si9Var = ov5Var.a;
                if (ukaVar != null) {
                    float currentWeight = si9Var.getCurrentWeight();
                    ukaVar.f = currentWeight;
                    double d = ov5Var.p;
                    if (d > 0.0d) {
                        ukaVar.f = (float) ((d / ov5Var.q) * currentWeight);
                    }
                    if (ukaVar.a.n() == 4) {
                        ukaVar.k *= ukaVar.f;
                    }
                }
                i58 painting = si9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new e58(painting, ukaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((p66) obj2).run();
                break;
            case 21:
                ((fa6) obj2).k1((HashMap) obj);
                break;
            case 22:
                xb6 xb6Var = (xb6) obj2;
                Long l = (Long) obj;
                int i3 = xb6Var.b;
                xb6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : xi7.s1(i3).X1(l);
                if (X1 == null || !X1.bot) {
                    kwb.x(null, 2131747804, xb6.d(), null);
                    break;
                } else {
                    sr0.a(LaunchActivity.S(), i3, X1);
                    break;
                }
                break;
            case 23:
                ((je6) obj2).d0();
                break;
            case 24:
                wm6 wm6Var = (wm6) obj2;
                String str3 = (String) obj;
                mf4.b("LoginBilling purchased done " + str3);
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
                            ui0Var = mm4.a(mn6Var.getContext(), (mmc) list.get(i4));
                            String str4 = ui0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = ze8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        njc h = njc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == nn6Var.F && (f = h.f()) != null && i5.equals(ze8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (ui0Var == null) {
                                Context context = mn6Var.getContext();
                                iwbVar = ((e) nn6Var).resourceProvider;
                                urb urbVar = new urb(context, iwbVar);
                                if (ui0Var.b != null) {
                                    urbVar.g(kh6.M0(2131750481, null), ui0Var.b, null, null);
                                }
                                if (ui0Var.a >= 0) {
                                    urbVar.g(kh6.M0(2131750478, null), kh6.a0(null, null, 2131750477, Integer.valueOf(ui0Var.a + 1)), null, null);
                                }
                                if (ui0Var.c != null) {
                                    urbVar.g(kh6.M0(2131750479, null), ui0Var.c.startsWith("+") ? ze8.g().f(ui0Var.c) : ui0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(urbVar, k1f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                iwbVar2 = ((e) nn6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar2, context);
                                String M0 = kh6.M0(2131750475, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = kh6.M0(2131750476, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(kh6.M0(2131750480, null), new g64(mn6Var, zArr, (byte) 27));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                deVar.setOnDismissListener(new xf(mn6Var, deVar, zArr, (byte) 6));
                                mn6Var.d0 = deVar;
                                deVar.show();
                                break;
                            } else {
                                mn6Var.t(false);
                                break;
                            }
                        }
                    }
                    ui0Var = null;
                    if (ui0Var == null) {
                    }
                }
                break;
            case 26:
                o48 o48Var = (o48) obj2;
                TextureView textureView = (TextureView) obj;
                o48Var.y0 = textureView;
                if (textureView != null) {
                    o48Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                rb7 rb7Var = (rb7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = rb7Var.e.a;
                wa7 wa7Var = rb7Var.f;
                if (((ob7) arrayList.get(wa7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((ob7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (wa7Var.getCurrentPosition() != i2) {
                        wa7Var.E(i2);
                        break;
                    }
                }
                break;
            case 28:
                lb7 lb7Var = (lb7) obj2;
                lb7Var.n.y(lb7Var.f.U((View) obj));
                break;
            default:
                pc7 pc7Var = (pc7) obj2;
                Integer num2 = (Integer) obj;
                pc7Var.getClass();
                boolean z = num2.intValue() - pc7Var.d.d > bm.M(20.0f);
                pc7Var.b0 = z;
                float f2 = pc7Var.c0;
                if (z) {
                    f2 = Math.min(f2, (pc7Var.F.getHeight() - num2.intValue()) - pc7Var.d0.getMeasuredHeight());
                }
                pc7Var.d0.animate().translationY(f2 - pc7Var.d0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
        }
    }
}
