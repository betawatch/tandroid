// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.k;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements re, t18, k8, xz2, rg9, sbf, pc, zz7, a08, wd6, r8a, o32, fu5, ebf, ok {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        kz kzVar = (kz) this.b;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0(kzVar, (byte) 10));
        duration.start();
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        ((b90) this.b).x(i * 60, i == 0 ? 71 : 70);
    }

    @Override // wd6
    public final void K0() {
        vn vnVar = (vn) this.b;
        vnVar.b();
        vnVar.f();
    }

    @Override // ebf
    public final void a(int i, ArrayList arrayList) {
        nm.i3(new j20((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override // zz7
    public final void c(int i) {
        wf wfVar = (wf) this.b;
        if (i == 0) {
            wfVar.run();
        }
    }

    @Override // o32
    public final void d(boolean z) {
        k kVar = (k) this.b;
        ay ayVar = kVar.P.O;
        if (ayVar != null) {
            kVar.h = true;
            ayVar.a(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r10 == 35) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0169  */
    @Override // rg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        kb kbVar = (kb) this.b;
        v6f G = kbVar.R1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!fj6.a0 ? f > nm.M(60.0f) : f < view.getMeasuredWidth() - nm.M(60.0f)) {
                z = true;
                oi2 oi2Var = (oi2) view;
                if (!z) {
                    oi2Var.c(!oi2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            pwb pwbVar = kbVar.S1;
                            boolean b = oi2Var.b();
                            pwbVar.edit_rank = b;
                            pwbVar.leave = b;
                            pwbVar.join = b;
                            pwbVar.invite = b;
                            pwbVar.demote = b;
                            pwbVar.promote = b;
                            if (kbVar.V1) {
                                pwb pwbVar2 = kbVar.S1;
                                boolean b2 = oi2Var.b();
                                pwbVar2.unban = b2;
                                pwbVar2.unkick = b2;
                                pwbVar2.ban = b2;
                                pwbVar2.kick = b2;
                                break;
                            }
                        } else {
                            kbVar.X1 = !kbVar.X1;
                            break;
                        }
                        break;
                    case 3:
                        pwb pwbVar3 = kbVar.S1;
                        boolean b3 = oi2Var.b();
                        pwbVar3.demote = b3;
                        pwbVar3.promote = b3;
                        break;
                    case 4:
                        pwb pwbVar4 = kbVar.S1;
                        boolean b4 = oi2Var.b();
                        pwbVar4.unban = b4;
                        pwbVar4.unkick = b4;
                        pwbVar4.ban = b4;
                        pwbVar4.kick = b4;
                        break;
                    case 5:
                        pwb pwbVar5 = kbVar.S1;
                        boolean b5 = oi2Var.b();
                        pwbVar5.join = b5;
                        pwbVar5.invite = b5;
                        break;
                    case 6:
                        kbVar.S1.leave = oi2Var.b();
                        break;
                    case 7:
                        kbVar.S1.edit_rank = oi2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            pwb pwbVar6 = kbVar.S1;
                            boolean b6 = oi2Var.b();
                            pwbVar6.group_call = b6;
                            pwbVar6.invites = b6;
                            pwbVar6.settings = b6;
                            pwbVar6.info = b6;
                            break;
                        } else {
                            kbVar.Y1 = !kbVar.Y1;
                            break;
                        }
                    case 9:
                        pwb pwbVar7 = kbVar.S1;
                        boolean b7 = oi2Var.b();
                        pwbVar7.settings = b7;
                        pwbVar7.info = b7;
                        break;
                    case 10:
                        kbVar.S1.invites = oi2Var.b();
                        break;
                    case 11:
                        kbVar.S1.group_call = oi2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            pwb pwbVar8 = kbVar.S1;
                            boolean b8 = oi2Var.b();
                            pwbVar8.pinned = b8;
                            pwbVar8.edit = b8;
                            pwbVar8.delete = b8;
                            break;
                        } else {
                            kbVar.Z1 = !kbVar.Z1;
                            break;
                        }
                    case 13:
                        kbVar.S1.delete = oi2Var.b();
                        break;
                    case 14:
                        kbVar.S1.edit = oi2Var.b();
                        break;
                    case 15:
                        kbVar.S1.pinned = oi2Var.b();
                        break;
                    case 16:
                        sp6 sp6Var = kbVar.U1;
                        if (sp6Var == null) {
                            sp6Var = new sp6();
                            kbVar.U1 = sp6Var;
                        }
                        sp6Var.b();
                        if (oi2Var.b() && (arrayList = kbVar.T1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = gj3.n(((TLRPC.ChannelParticipant) obj).peer);
                                kbVar.U1.k(n, mk7.w1(kbVar.a).b2(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                kbVar.R1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    oi2 oi2Var2 = (oi2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= kbVar.T1.size()) {
                        return;
                    }
                    long n2 = gj3.n(((TLRPC.ChannelParticipant) kbVar.T1.get(i5)).peer);
                    k2d b22 = mk7.w1(kbVar.a).b2(Long.valueOf(n2));
                    sp6 sp6Var2 = kbVar.U1;
                    if (sp6Var2 == null) {
                        sp6Var2 = new sp6();
                        kbVar.U1 = sp6Var2;
                    }
                    boolean d = sp6Var2.d(n2);
                    sp6 sp6Var3 = kbVar.U1;
                    if (d) {
                        sp6Var3.l(n2);
                        oi2Var2.c(false, true);
                    } else {
                        sp6Var3.k(n2, b22);
                        oi2Var2.c(true, true);
                    }
                    kbVar.R1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        oi2 oi2Var3 = (oi2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        kbVar.R1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // a08
    public final void f(c08 c08Var, int i) {
        ck ckVar = (ck) this.b;
        try {
            if (i == 0) {
                ckVar.setText(fj6.M0(2131751357, null));
            } else {
                ckVar.setText(fj6.M0(2131745063, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // r8a
    public final void g(float f) {
        kv kvVar = (kv) this.b;
        dc7 dc7Var = kvVar.Q;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
        MediaController.x().f0(kvVar.Q, f);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kc kcVar = (kc) this.b;
        v6f v6fVar = (v6f) obj;
        if (kcVar.k2) {
            return;
        }
        byte b = 1;
        if (v6fVar.d == 1) {
            Object obj3 = v6fVar.H;
            if (obj3 instanceof t7d) {
                t7d t7dVar = (t7d) obj3;
                kcVar.j2 = t7dVar;
                kcVar.f2.setText("");
                kcVar.Y0(false);
                kcVar.i2.i(fj6.a0(null, null, 2131754282, t7dVar.title), false, true);
                kcVar.Z0();
                kcVar.a2.j3.O(false);
                kcVar.Y1.b(1, true);
                nm.i3(new hc(kcVar, b), 250L);
            }
        }
    }

    @Override // xz2
    public final void m(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((j9) obj).a(j, true);
                break;
            default:
                ((l9) obj).b(j);
                break;
        }
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override // wd6
    public final boolean s() {
        return false;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                e21 h = zeVar.h(-1, true, true);
                h.d();
                xqd xqdVar = new xqd();
                xqdVar.tone = e3i.b(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(xqdVar, new lc(b2), new p((Object) r0Var, (Object) h, (Object) zeVar, (byte) 2));
                break;
            case 6:
                ((qb) obj).run();
                break;
            case 7:
                dc dcVar = (dc) obj;
                dcVar.getClass();
                usd usdVar = new usd();
                usdVar.bot = dcVar.getMessagesController().s1(dcVar.V);
                usdVar.commission_permille = 0;
                ze zeVar2 = new ze(3, null, dcVar.getParentActivity());
                zeVar2.r(150L);
                dcVar.getConnectionsManager().sendRequest(usdVar, new rb(dcVar, zeVar2, b2));
                break;
            case 12:
                ((pg) obj).run();
                break;
            case 13:
                ((rg) obj).run();
                break;
            case 14:
                ((tu) obj).run();
                break;
            case 15:
                ((rh3) obj).run();
                break;
            case 16:
                ((s72) obj).run();
                zeVar.dismiss();
                break;
            case 18:
                ((lg2) obj).run();
                break;
            case 19:
                ((jg7) obj).run();
                break;
            default:
                ((v00) obj).run();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // t18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b4g w1(View view, b4g b4gVar) {
        int i;
        int i2;
        o1 o1Var;
        boolean z;
        WindowInsets g;
        ie ieVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.z1;
                ex5 J0 = nm.J0(b4gVar, false);
                ex5 J02 = nm.J0(b4gVar, true);
                actionBarLayout.x1 = J0;
                actionBarLayout.y1 = J02;
                actionBarLayout.w1 = b4gVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.n(actionBarLayout.getChildAt(i3), b4gVar);
                }
                break;
            case 10:
                ex5 J03 = nm.J0(b4gVar, true);
                ((ue) obj).l.setPadding(J03.a, J03.b, J03.c, J03.d);
                break;
            case 24:
                xz xzVar = (xz) obj;
                oz ozVar = xzVar.K;
                wz wzVar = xzVar.W;
                boolean i4 = xzVar.i(b4gVar);
                ex5 J04 = nm.J0(b4gVar, false);
                y3g y3gVar = b4gVar.a;
                int i5 = y3gVar.g(2).d;
                int i6 = i4 ? y3gVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = b4gVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = vz.d(g);
                    i2 = vz.e(g);
                    i = d;
                }
                int i8 = J04.a;
                int i9 = J04.b;
                int i10 = J04.c;
                int i11 = J04.d;
                wz wzVar2 = new wz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = wzVar.a;
                int i15 = wzVar.g;
                boolean z3 = true == z2 && i8 == wzVar.b && i9 == wzVar.c && i10 == wzVar.d && i11 == wzVar.e && i5 == wzVar.f && i14 == wzVar.h && i13 == wzVar.i && i12 == i15;
                xzVar.i0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = xzVar.e0;
                    if (i16 < 0 || i12 != i16) {
                        xzVar.f();
                        xzVar.w(i12 > i15, false);
                    } else {
                        xzVar.f();
                        xzVar.i0 = true;
                    }
                }
                if (!z3) {
                    xzVar.W = wzVar2;
                    xzVar.J = i12 > nm.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    ozVar.j(b4gVar);
                } else {
                    ozVar.k(b4gVar, false);
                }
                if (!z3) {
                    xzVar.b.requestLayout();
                    g22 g22Var = xzVar.d;
                    if (g22Var != null) {
                        g22Var.requestLayout();
                    }
                    w22 w22Var = (w22) xzVar;
                    boolean z4 = w22Var.o1;
                    int i17 = i12 - i11;
                    if (i17 > nm.M(50.0f)) {
                        if (w22Var.o()) {
                            w22Var.F3 = i17;
                        } else {
                            w22Var.E3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (w22Var.i0 && (r5 = w22Var.K1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        w22Var.y3 = z;
                        if (i12 > 0) {
                            w22Var.t3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = w22Var.J1;
                            s22 s22Var = w22Var.r3;
                            if (s22Var.d != 0) {
                                s22Var.d = 0;
                                g22 g22Var2 = w22Var.d;
                                if (g22Var2 != null) {
                                    g22Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((q32) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        w22Var.t0(w22Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        w12 w12Var = w22Var.Q1;
                        if (w12Var != null) {
                            w12Var.s(i12 > 0);
                        }
                        y12 y12Var = w22Var.b2;
                        if (y12Var != null) {
                            y12Var.s(i12 > 0);
                        }
                    }
                    gva gvaVar = w22Var.k2;
                    if (gvaVar != null) {
                        gvaVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = w22Var.j2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    in0 in0Var = w22Var.M1;
                    if (in0Var != null) {
                        wz wzVar3 = w22Var.W;
                        in0Var.u(nm.M(29.0f), nm.M(29.0f), wzVar3.i, wzVar3.h, true);
                    }
                    if (!z2 && (o1Var = xzVar.R) == null && xzVar.S) {
                        xzVar.S = false;
                        if (o1Var != null) {
                            nm.r(o1Var);
                        }
                        xzVar.T = 2;
                        o1 o1Var2 = new o1(xzVar, (byte) 3);
                        xzVar.R = o1Var2;
                        nm.i3(o1Var2, 150L);
                    }
                }
                break;
            default:
                tm4 tm4Var = (tm4) obj;
                tm4Var.getClass();
                ex5 J05 = nm.J0(b4gVar, false);
                ud0 ud0Var = (ud0) tm4Var.e;
                if (ud0Var == view && (ieVar = ud0Var.b) != null) {
                    ieVar.setPadding(J05.a, J05.b, J05.c, J05.d);
                }
                break;
        }
        return b4g.b;
    }

    @Override // wd6
    public final boolean y(float f) {
        return false;
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // wd6
    public final void B() {
    }

    @Override // wd6
    public final void b() {
    }

    @Override // r8a
    public final void i(float f) {
    }

    @Override // wd6
    public final void o(boolean z) {
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
