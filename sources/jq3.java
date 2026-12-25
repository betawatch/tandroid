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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq3 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        e6a e6aVar;
        hk0 hk0Var;
        z6c z6cVar;
        z6c z6cVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        int i2 = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((pq3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                cq7.w1(((wq3) obj2).T).M3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                lea leaVar = (lea) ((cs3) obj2);
                lp3 lp3Var = leaVar.O0;
                if (user != null) {
                    eq3 eq3Var = lp3Var.P0;
                    if (eq3Var != null) {
                        eq3Var.n3();
                    }
                    cq7.w1(lp3Var.N0).M3(null, user, null, 0, null, false, false);
                    leaVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                st3 st3Var = (st3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (st3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(st3Var.B())) {
                            if (st3Var.M == null) {
                                st3Var.M = st3Var.B();
                            }
                            st3Var.G(false);
                            st3Var.y(charSequence2);
                            st3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    st3Var.getClass();
                    break;
                }
                break;
            case 4:
                xw3 xw3Var = (xw3) obj2;
                bzc bzcVar = (bzc) obj;
                qh7 qh7Var = xw3Var.c;
                if (qh7Var != null) {
                    qh7Var.r0 = bzcVar;
                    MediaController.x().e0(xw3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                b24 b24Var = (b24) obj2;
                if (b24Var != null) {
                    b24Var.run();
                    break;
                }
                break;
            case 7:
                ga4 ga4Var = (ga4) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (ga4Var.e ? 2 : ga4Var.d ? 0 : 1)) {
                    ga4Var.d = intValue == 0;
                    ga4Var.e = intValue == 2;
                    or0 or0Var = ga4Var.h;
                    if (or0Var != null) {
                        or0Var.a(Boolean.valueOf(ga4Var.c), Boolean.valueOf(ga4Var.d), Boolean.valueOf(ga4Var.e));
                    }
                    if (ga4Var.d && ga4Var.getParentLayout() != null) {
                        for (e eVar : ga4Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof eq3) {
                                wo3 wo3Var = ((eq3) eVar).K3;
                                if (wo3Var.c()) {
                                    wo3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((eq4) obj2).e.n0(true);
                break;
            case 9:
                lt4 lt4Var = (lt4) obj2;
                lt4Var.h(-1.0f);
                cn.h3(new jn4(lt4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((g35) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + cn.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 11:
                ((r55) obj2).F((TLObject) obj);
                break;
            case 12:
                b95 b95Var = (b95) obj2;
                List list = (List) obj;
                if (b95Var.getContext() != null && !b95Var.L) {
                    ArrayList c = mq0.c(1, list);
                    b95Var.T1 = c;
                    List d = mq0.d(c);
                    b95Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        b95Var.X0();
                        jtc jtcVar = b95Var.S1;
                        if (jtcVar != null) {
                            jtcVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((a95) obj2).a();
                break;
            case 14:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                bh5.m("approve session", str);
                ((pg5) obj2).a(str);
                break;
            case 16:
                th5 th5Var = (th5) obj2;
                th5Var.w = th5Var.d[((Integer) obj).intValue()];
                th5Var.g0(true);
                break;
            case 17:
                ((jl5) obj2).c();
                break;
            case 18:
                ((ms5) obj2).c(true);
                break;
            case 19:
                vs5 vs5Var = (vs5) obj2;
                vs5Var.f = (ArrayList) obj;
                za zaVar = vs5Var.a;
                if (zaVar.K) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                l26 l26Var = (l26) obj2;
                sua suaVar = (sua) obj;
                fr9 fr9Var = l26Var.a;
                if (suaVar != null) {
                    float currentWeight = fr9Var.getCurrentWeight();
                    suaVar.f = currentWeight;
                    double d2 = l26Var.p;
                    if (d2 > 0.0d) {
                        suaVar.f = (float) ((d2 / l26Var.q) * currentWeight);
                    }
                    if (suaVar.a.n() == 4) {
                        suaVar.k *= suaVar.f;
                    }
                }
                hd8 painting = fr9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new dd8(painting, suaVar, b2));
                    break;
                }
                break;
            case 21:
                s sVar = (s) obj2;
                Long l = (Long) obj;
                f6a f6aVar = sVar.V;
                if (f6aVar != null && (e6aVar = sVar.a0) != null && e6aVar.a == 3 && !sVar.s0 && !f6aVar.q()) {
                    int i3 = sVar.t2 + 1;
                    sVar.t2 = i3;
                    if (i3 > 8) {
                        float longValue = l.longValue() / 1000000.0f;
                        float f2 = sVar.s2;
                        if (f2 != 0.0f) {
                            longValue = pl4.z(longValue, f2, 0.1f, f2);
                        }
                        sVar.s2 = longValue;
                        long j = (long) (longValue * 1000000.0f);
                        u4a u4aVar = sVar.V.l.v;
                        if (u4aVar != null) {
                            u4aVar.Z1 = j;
                            break;
                        }
                    }
                }
                break;
            case 22:
                String str2 = LaunchActivity.I1;
                ((yd6) obj2).run();
                break;
            case 23:
                ((ph6) obj2).l1((HashMap) obj);
                break;
            case 24:
                ij6 ij6Var = (ij6) obj2;
                Long l2 = (Long) obj;
                int i4 = ij6Var.b;
                ij6Var.c();
                TLRPC.User b22 = (l2 == null || l2.longValue() <= 0) ? null : cq7.w1(i4).b2(l2);
                if (b22 == null || !b22.bot) {
                    bxb.v(null, 2131747703, ij6.d(), null);
                    break;
                } else {
                    it0.a(LaunchActivity.T(), i4, b22);
                    break;
                }
                break;
            case 25:
                ((ul6) obj2).k0();
                break;
            case 26:
                ku6 ku6Var = (ku6) obj2;
                String str3 = (String) obj;
                rk4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    ku6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                av6 av6Var = (av6) obj2;
                List list2 = (List) obj;
                bv6 bv6Var = av6Var.m0;
                if (av6Var.o()) {
                    if (list2 != null) {
                        int i5 = 0;
                        while (i5 < list2.size()) {
                            hk0Var = zr4.a(av6Var.getContext(), (iyc) list2.get(i5));
                            String str4 = hk0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i6 = an8.i(str4, false);
                                if (!TextUtils.isEmpty(i6)) {
                                    for (0; i < 4; i + 1) {
                                        yuc h = yuc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == bv6Var.I && (f = h.f()) != null && i6.equals(an8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (hk0Var == null) {
                                Context context = av6Var.getContext();
                                z6cVar = ((e) bv6Var).resourceProvider;
                                l2c l2cVar = new l2c(context, z6cVar);
                                if (hk0Var.b != null) {
                                    l2cVar.g(uo6.M0(2131750446, null), hk0Var.b, null, null);
                                }
                                if (hk0Var.a >= 0) {
                                    l2cVar.g(uo6.M0(2131750443, null), uo6.a0(null, null, 2131750442, Integer.valueOf(hk0Var.a + 1)), null, null);
                                }
                                if (hk0Var.c != null) {
                                    l2cVar.g(uo6.M0(2131750444, null), hk0Var.c.startsWith("+") ? an8.g().f(hk0Var.c) : hk0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(l2cVar, eff.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                z6cVar2 = ((e) bv6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, context);
                                alertDialog$Builder.a.V = uo6.M0(2131750440, null);
                                alertDialog$Builder.a.X = uo6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(uo6.M0(2131750445, null), new tu6(av6Var, zArr, r4 ? (byte) 1 : (byte) 0));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.setOnDismissListener(new yg(av6Var, efVar, zArr, (byte) 6));
                                av6Var.i0 = efVar;
                                efVar.show();
                                break;
                            } else {
                                av6Var.t(false);
                                break;
                            }
                        }
                    }
                    hk0Var = null;
                    if (hk0Var == null) {
                    }
                }
                break;
            case 28:
                pc8 pc8Var = (pc8) obj2;
                TextureView textureView = (TextureView) obj;
                pc8Var.B0 = textureView;
                if (textureView != null) {
                    pc8Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                si7 si7Var = (si7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = si7Var.e.a;
                wh7 wh7Var = si7Var.f;
                if (((pi7) arrayList.get(wh7Var.getCurrentPosition())).a != num.intValue()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            if (((pi7) arrayList.get(i7)).a == num.intValue()) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (wh7Var.getCurrentPosition() != i2) {
                        wh7Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
