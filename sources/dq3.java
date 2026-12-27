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
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq3 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        x5a x5aVar;
        ek0 ek0Var;
        bqd bqdVar;
        bqd bqdVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((jq3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                wp7.w1(((qq3) obj2).T).N3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                eea eeaVar = (eea) ((xr3) obj2);
                fp3 fp3Var = eeaVar.O0;
                if (user != null) {
                    yp3 yp3Var = fp3Var.P0;
                    if (yp3Var != null) {
                        yp3Var.n3();
                    }
                    wp7.w1(fp3Var.N0).N3(null, user, null, 0, null, false, false);
                    eeaVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                mt3 mt3Var = (mt3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (mt3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(mt3Var.B())) {
                            if (mt3Var.M == null) {
                                mt3Var.M = mt3Var.B();
                            }
                            mt3Var.G(false);
                            mt3Var.y(charSequence2);
                            mt3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    mt3Var.getClass();
                    break;
                }
                break;
            case 4:
                sw3 sw3Var = (sw3) obj2;
                die dieVar = (die) obj;
                hh7 hh7Var = sw3Var.c;
                if (hh7Var != null) {
                    hh7Var.r0 = dieVar;
                    MediaController.x().e0(sw3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                f24 f24Var = (f24) obj2;
                if (f24Var != null) {
                    f24Var.run();
                    break;
                }
                break;
            case 7:
                ba4 ba4Var = (ba4) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (ba4Var.e ? 2 : ba4Var.d ? 0 : 1)) {
                    ba4Var.d = intValue == 0;
                    ba4Var.e = intValue == 2;
                    kr0 kr0Var = ba4Var.h;
                    if (kr0Var != null) {
                        kr0Var.a(Boolean.valueOf(ba4Var.c), Boolean.valueOf(ba4Var.d), Boolean.valueOf(ba4Var.e));
                    }
                    if (ba4Var.d && ba4Var.getParentLayout() != null) {
                        for (e eVar : ba4Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof yp3) {
                                qo3 qo3Var = ((yp3) eVar).K3;
                                if (qo3Var.c()) {
                                    qo3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((wp4) obj2).e.o0(true);
                break;
            case 9:
                ft4 ft4Var = (ft4) obj2;
                ft4Var.h(-1.0f);
                an.i3(new dn4(ft4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((b35) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + an.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((n55) obj2).F((TLObject) obj);
                break;
            case 12:
                w85 w85Var = (w85) obj2;
                List list = (List) obj;
                if (w85Var.getContext() != null && !w85Var.L) {
                    ArrayList c = jq0.c(1, list);
                    w85Var.T1 = c;
                    List d = jq0.d(c);
                    w85Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        w85Var.X0();
                        kce kceVar = w85Var.S1;
                        if (kceVar != null) {
                            kceVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((v85) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                ug5.m("approve session", str);
                ((jg5) obj2).a(str);
                break;
            case 16:
                mh5 mh5Var = (mh5) obj2;
                mh5Var.w = mh5Var.d[((Integer) obj).intValue()];
                mh5Var.h0(true);
                break;
            case 17:
                ((cl5) obj2).c();
                break;
            case 18:
                ((fs5) obj2).c(true);
                break;
            case 19:
                os5 os5Var = (os5) obj2;
                os5Var.f = (ArrayList) obj;
                za zaVar = os5Var.a;
                if (zaVar.K) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                f26 f26Var = (f26) obj2;
                kua kuaVar = (kua) obj;
                ar9 ar9Var = f26Var.a;
                if (kuaVar != null) {
                    float currentWeight = ar9Var.getCurrentWeight();
                    kuaVar.f = currentWeight;
                    double d2 = f26Var.p;
                    if (d2 > 0.0d) {
                        kuaVar.f = (float) ((d2 / f26Var.q) * currentWeight);
                    }
                    if (kuaVar.a.n() == 4) {
                        kuaVar.k *= kuaVar.f;
                    }
                }
                cd8 painting = ar9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new yc8(painting, kuaVar, b2));
                    break;
                }
                break;
            case 21:
                s sVar = (s) obj2;
                Long l = (Long) obj;
                y5a y5aVar = sVar.V;
                if (y5aVar != null && (x5aVar = sVar.a0) != null && x5aVar.a == 3 && !sVar.s0 && !y5aVar.q()) {
                    int i3 = sVar.t2 + 1;
                    sVar.t2 = i3;
                    if (i3 > 8) {
                        float longValue = l.longValue() / 1000000.0f;
                        float f2 = sVar.s2;
                        if (f2 != 0.0f) {
                            longValue = jl4.z(longValue, f2, 0.1f, f2);
                        }
                        sVar.s2 = longValue;
                        long j = (long) (longValue * 1000000.0f);
                        n4a n4aVar = sVar.V.l.v;
                        if (n4aVar != null) {
                            n4aVar.Z1 = j;
                            break;
                        }
                    }
                }
                break;
            case 22:
                String str2 = LaunchActivity.I1;
                ((rd6) obj2).run();
                break;
            case 23:
                ((ih6) obj2).l1((HashMap) obj);
                break;
            case 24:
                cj6 cj6Var = (cj6) obj2;
                Long l2 = (Long) obj;
                int i4 = cj6Var.b;
                cj6Var.c();
                TLRPC.User b22 = (l2 == null || l2.longValue() <= 0) ? null : wp7.w1(i4).b2(l2);
                if (b22 == null || !b22.bot) {
                    uwb.v(null, 2131747703, cj6.d(), null);
                    break;
                } else {
                    et0.a(LaunchActivity.T(), i4, b22);
                    break;
                }
                break;
            case 25:
                ((ol6) obj2).l0();
                break;
            case 26:
                fu6 fu6Var = (fu6) obj2;
                String str3 = (String) obj;
                lk4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    fu6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                uu6 uu6Var = (uu6) obj2;
                List list2 = (List) obj;
                vu6 vu6Var = uu6Var.m0;
                if (uu6Var.o()) {
                    if (list2 != null) {
                        int i5 = 0;
                        while (i5 < list2.size()) {
                            ek0Var = rr4.a(uu6Var.getContext(), (khe) list2.get(i5));
                            String str4 = ek0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i6 = wm8.i(str4, false);
                                if (!TextUtils.isEmpty(i6)) {
                                    for (0; i < 4; i + 1) {
                                        aee h = aee.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == vu6Var.I && (f = h.f()) != null && i6.equals(wm8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (ek0Var == null) {
                                Context context = uu6Var.getContext();
                                bqdVar = ((e) vu6Var).resourceProvider;
                                nld nldVar = new nld(context, bqdVar);
                                if (ek0Var.b != null) {
                                    nldVar.g(oo6.M0(2131750446, null), ek0Var.b, null, null);
                                }
                                if (ek0Var.a >= 0) {
                                    nldVar.g(oo6.M0(2131750443, null), oo6.a0(null, null, 2131750442, Integer.valueOf(ek0Var.a + 1)), null, null);
                                }
                                if (ek0Var.c != null) {
                                    nldVar.g(oo6.M0(2131750444, null), ek0Var.c.startsWith("+") ? wm8.g().f(ek0Var.c) : ek0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(nldVar, hyg.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                bqdVar2 = ((e) vu6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, context);
                                alertDialog$Builder.a.V = oo6.M0(2131750440, null);
                                alertDialog$Builder.a.X = oo6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(oo6.M0(2131750445, null), new rt6(uu6Var, zArr, b2));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.setOnDismissListener(new xg(uu6Var, dfVar, zArr, (byte) 6));
                                uu6Var.i0 = dfVar;
                                dfVar.show();
                                break;
                            } else {
                                uu6Var.t(false);
                                break;
                            }
                        }
                    }
                    ek0Var = null;
                    if (ek0Var == null) {
                    }
                }
                break;
            case 28:
                kc8 kc8Var = (kc8) obj2;
                TextureView textureView = (TextureView) obj;
                kc8Var.B0 = textureView;
                if (textureView != null) {
                    kc8Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                ji7 ji7Var = (ji7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = ji7Var.e.a;
                nh7 nh7Var = ji7Var.f;
                if (((gi7) arrayList.get(nh7Var.getCurrentPosition())).a != num.intValue()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            if (((gi7) arrayList.get(i7)).a == num.intValue()) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (nh7Var.getCurrentPosition() != i2) {
                        nh7Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
