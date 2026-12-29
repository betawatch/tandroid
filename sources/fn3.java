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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn3 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fn3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0193  */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        hz9 hz9Var;
        lj0 lj0Var;
        ule uleVar;
        ule uleVar2;
        int i;
        k2d f;
        byte b = this.a;
        byte b2 = 2;
        int i2 = 0;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ln3) obj2).M((k2d) obj);
                break;
            case 1:
                mk7.w1(((sn3) obj2).T).L3(null, (k2d) obj, null, 0, null, false, false);
                break;
            case 2:
                k2d k2dVar = (k2d) obj;
                e7a e7aVar = (e7a) ((yo3) obj2);
                im3 im3Var = e7aVar.O0;
                if (k2dVar != null) {
                    an3 an3Var = im3Var.P0;
                    if (an3Var != null) {
                        an3Var.n3();
                    }
                    mk7.w1(im3Var.N0).L3(null, k2dVar, null, 0, null, false, false);
                    e7aVar.Q(k2dVar.id, k2dVar);
                    break;
                }
                break;
            case 3:
                nq3 nq3Var = (nq3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (nq3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(nq3Var.A())) {
                            if (nq3Var.M == null) {
                                nq3Var.M = nq3Var.A();
                            }
                            nq3Var.G(false);
                            nq3Var.x(charSequence2);
                            nq3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    nq3Var.getClass();
                    break;
                }
                break;
            case 4:
                st3 st3Var = (st3) obj2;
                ydf ydfVar = (ydf) obj;
                dc7 dc7Var = st3Var.c;
                if (dc7Var != null) {
                    dc7Var.r0 = ydfVar;
                    MediaController.x().e0(st3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                xy3 xy3Var = (xy3) obj2;
                if (xy3Var != null) {
                    xy3Var.run();
                    break;
                }
                break;
            case 7:
                n64 n64Var = (n64) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (n64Var.e ? 2 : n64Var.d ? 0 : 1)) {
                    n64Var.d = intValue == 0;
                    n64Var.e = intValue == 2;
                    mq0 mq0Var = n64Var.h;
                    if (mq0Var != null) {
                        mq0Var.a(Boolean.valueOf(n64Var.c), Boolean.valueOf(n64Var.d), Boolean.valueOf(n64Var.e));
                    }
                    if (n64Var.d && n64Var.getParentLayout() != null) {
                        for (e eVar : n64Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof an3) {
                                ul3 ul3Var = ((an3) eVar).K3;
                                if (ul3Var.c()) {
                                    ul3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((em4) obj2).e.o0(true);
                break;
            case 9:
                jp4 jp4Var = (jp4) obj2;
                jp4Var.h(-1.0f);
                nm.i3(new nj4(jp4Var, (Runnable) obj, (byte) 14), 80L);
                break;
            case 10:
                ((dz4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + nm.M(80.0f)).setDuration(250L).setInterpolator(ib.w).start();
                break;
            case 11:
                ((o15) obj2).F((TLObject) obj);
                break;
            case 12:
                x45 x45Var = (x45) obj2;
                List list = (List) obj;
                if (x45Var.getContext() != null && !x45Var.L) {
                    ArrayList c = mp0.c(1, list);
                    x45Var.T1 = c;
                    List d = mp0.d(c);
                    x45Var.T1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        x45Var.X0();
                        f8f f8fVar = x45Var.S1;
                        if (f8fVar != null) {
                            f8fVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 13:
                ((w45) obj2).a();
                break;
            case 14:
                ((ta) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 15:
                String str = (String) obj;
                uc5.m("approve session", str);
                ((ic5) obj2).a(str);
                break;
            case 16:
                md5 md5Var = (md5) obj2;
                md5Var.w = md5Var.d[((Integer) obj).intValue()];
                md5Var.h0(true);
                break;
            case 17:
                ((dg5) obj2).c();
                break;
            case 18:
                ((um5) obj2).c(true);
                break;
            case 19:
                dn5 dn5Var = (dn5) obj2;
                dn5Var.f = (ArrayList) obj;
                xa xaVar = dn5Var.a;
                if (xaVar.K) {
                    xaVar.j3.O(true);
                    break;
                }
                break;
            case 20:
                tw5 tw5Var = (tw5) obj2;
                vma vmaVar = (vma) obj;
                mk9 mk9Var = tw5Var.a;
                if (vmaVar != null) {
                    float currentWeight = mk9Var.getCurrentWeight();
                    vmaVar.f = currentWeight;
                    double d2 = tw5Var.p;
                    if (d2 > 0.0d) {
                        vmaVar.f = (float) ((d2 / tw5Var.q) * currentWeight);
                    }
                    if (vmaVar.a.n() == 4) {
                        vmaVar.k *= vmaVar.f;
                    }
                }
                a88 painting = mk9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new w78(painting, vmaVar, b3));
                    break;
                }
                break;
            case 21:
                s sVar = (s) obj2;
                Long l = (Long) obj;
                iz9 iz9Var = sVar.W;
                if (iz9Var != null && (hz9Var = sVar.b0) != null && hz9Var.a == 3 && !sVar.t0 && !iz9Var.q()) {
                    int i3 = sVar.u2 + 1;
                    sVar.u2 = i3;
                    if (i3 > 8) {
                        float longValue = l.longValue() / 1000000.0f;
                        float f2 = sVar.t2;
                        if (f2 != 0.0f) {
                            longValue = sh4.z(longValue, f2, 0.1f, f2);
                        }
                        sVar.t2 = longValue;
                        long j = (long) (longValue * 1000000.0f);
                        yx9 yx9Var = sVar.W.l.v;
                        if (yx9Var != null) {
                            yx9Var.Z1 = j;
                            break;
                        }
                    }
                }
                break;
            case 22:
                String str2 = LaunchActivity.I1;
                ((y76) obj2).run();
                break;
            case 23:
                ((kb6) obj2).l1((HashMap) obj);
                break;
            case 24:
                dd6 dd6Var = (dd6) obj2;
                Long l2 = (Long) obj;
                int i4 = dd6Var.b;
                dd6Var.c();
                k2d b22 = (l2 == null || l2.longValue() <= 0) ? null : mk7.w1(i4).b2(l2);
                if (b22 == null || !b22.bot) {
                    mob.w(null, 2131747670, dd6.d(), null);
                    break;
                } else {
                    gs0.a(LaunchActivity.T(), i4, b22);
                    break;
                }
                break;
            case 25:
                ((of6) obj2).l0();
                break;
            case 26:
                uo6 uo6Var = (uo6) obj2;
                String str3 = (String) obj;
                ug4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    uo6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                jp6 jp6Var = (jp6) obj2;
                List list2 = (List) obj;
                kp6 kp6Var = jp6Var.m0;
                if (jp6Var.o()) {
                    if (list2 != null) {
                        int i5 = 0;
                        while (i5 < list2.size()) {
                            lj0Var = yn4.a(jp6Var.getContext(), (ddf) list2.get(i5));
                            String str4 = lj0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i6 = kh8.i(str4, false);
                                if (!TextUtils.isEmpty(i6)) {
                                    for (0; i < 4; i + 1) {
                                        t9f h = t9f.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == kp6Var.I && (f = h.f()) != null && i6.equals(kh8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (lj0Var == null) {
                                Context context = jp6Var.getContext();
                                uleVar = ((e) kp6Var).resourceProvider;
                                jhe jheVar = new jhe(context, uleVar);
                                if (lj0Var.b != null) {
                                    jheVar.g(fj6.M0(2131750446, null), lj0Var.b, null, null);
                                }
                                if (lj0Var.a >= 0) {
                                    jheVar.g(fj6.M0(2131750443, null), fj6.a0(null, null, 2131750442, Integer.valueOf(lj0Var.a + 1)), null, null);
                                }
                                if (lj0Var.c != null) {
                                    jheVar.g(fj6.M0(2131750444, null), lj0Var.c.startsWith("+") ? kh8.g().f(lj0Var.c) : lj0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(jheVar, euh.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                uleVar2 = ((e) kp6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, context);
                                alertDialog$Builder.a.V = fj6.M0(2131750440, null);
                                alertDialog$Builder.a.X = fj6.M0(2131750441, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(fj6.M0(2131750445, null), new ao6(jp6Var, zArr, b2));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.setOnDismissListener(new ug(jp6Var, zeVar, zArr, (byte) 6));
                                jp6Var.i0 = zeVar;
                                zeVar.show();
                                break;
                            } else {
                                jp6Var.u(false);
                                break;
                            }
                        }
                    }
                    lj0Var = null;
                    if (lj0Var == null) {
                    }
                }
                break;
            case 28:
                i78 i78Var = (i78) obj2;
                TextureView textureView = (TextureView) obj;
                i78Var.B0 = textureView;
                if (textureView != null) {
                    i78Var.v0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                cd7 cd7Var = (cd7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = cd7Var.e.a;
                os1 os1Var = cd7Var.f;
                if (((zc7) arrayList.get(os1Var.getCurrentPosition())).a != num.intValue()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            if (((zc7) arrayList.get(i7)).a == num.intValue()) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (os1Var.getCurrentPosition() != i2) {
                        os1Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
