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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements te, lx7, m8, iy2, gb9, wjf, qc, sv7, tv7, ia6, q2a, k22, xq5, hjf, qk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        ((w80) this.b).J0(i * 60, i == 0 ? 71 : 70);
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        gz gzVar = (gz) this.b;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0(gzVar, (byte) 10));
        duration.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // lx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qbg V0(View view, qbg qbgVar) {
        int i;
        int i2;
        o1 o1Var;
        boolean z;
        WindowInsets g;
        ke keVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.z1;
                ut5 J0 = pm.J0(qbgVar, false);
                ut5 J02 = pm.J0(qbgVar, true);
                actionBarLayout.x1 = J0;
                actionBarLayout.y1 = J02;
                actionBarLayout.w1 = qbgVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.n(actionBarLayout.getChildAt(i3), qbgVar);
                }
                break;
            case 10:
                ut5 J03 = pm.J0(qbgVar, true);
                ((we) obj).l.setPadding(J03.a, J03.b, J03.c, J03.d);
                break;
            case 24:
                tz tzVar = (tz) obj;
                kz kzVar = tzVar.K;
                sz szVar = tzVar.W;
                boolean i4 = tzVar.i(qbgVar);
                ut5 J04 = pm.J0(qbgVar, false);
                nbg nbgVar = qbgVar.a;
                int i5 = nbgVar.g(2).d;
                int i6 = i4 ? nbgVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = qbgVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = rz.d(g);
                    i2 = rz.e(g);
                    i = d;
                }
                int i8 = J04.a;
                int i9 = J04.b;
                int i10 = J04.c;
                int i11 = J04.d;
                sz szVar2 = new sz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = szVar.a;
                int i15 = szVar.g;
                boolean z3 = true == z2 && i8 == szVar.b && i9 == szVar.c && i10 == szVar.d && i11 == szVar.e && i5 == szVar.f && i14 == szVar.h && i13 == szVar.i && i12 == i15;
                tzVar.i0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = tzVar.e0;
                    if (i16 < 0 || i12 != i16) {
                        tzVar.f();
                        tzVar.w(i12 > i15, false);
                    } else {
                        tzVar.f();
                        tzVar.i0 = true;
                    }
                }
                if (!z3) {
                    tzVar.W = szVar2;
                    tzVar.J = i12 > pm.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    kzVar.j(qbgVar);
                } else {
                    kzVar.k(qbgVar, false);
                }
                if (!z3) {
                    tzVar.b.requestLayout();
                    c12 c12Var = tzVar.d;
                    if (c12Var != null) {
                        c12Var.requestLayout();
                    }
                    s12 s12Var = (s12) tzVar;
                    boolean z4 = s12Var.o1;
                    int i17 = i12 - i11;
                    if (i17 > pm.M(50.0f)) {
                        if (s12Var.o()) {
                            s12Var.F3 = i17;
                        } else {
                            s12Var.E3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (s12Var.i0 && (r5 = s12Var.K1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        s12Var.y3 = z;
                        if (i12 > 0) {
                            s12Var.t3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = s12Var.J1;
                            o12 o12Var = s12Var.r3;
                            if (o12Var.d != 0) {
                                o12Var.d = 0;
                                c12 c12Var2 = s12Var.d;
                                if (c12Var2 != null) {
                                    c12Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((m22) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        s12Var.s0(s12Var.q0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        s02 s02Var = s12Var.Q1;
                        if (s02Var != null) {
                            s02Var.s(i12 > 0);
                        }
                        u02 u02Var = s12Var.b2;
                        if (u02Var != null) {
                            u02Var.s(i12 > 0);
                        }
                    }
                    poa poaVar = s12Var.k2;
                    if (poaVar != null) {
                        poaVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = s12Var.j2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    cn0 cn0Var = s12Var.M1;
                    if (cn0Var != null) {
                        sz szVar3 = s12Var.W;
                        cn0Var.u(pm.M(29.0f), pm.M(29.0f), szVar3.i, szVar3.h, true);
                    }
                    if (!z2 && (o1Var = tzVar.R) == null && tzVar.S) {
                        tzVar.S = false;
                        if (o1Var != null) {
                            pm.r(o1Var);
                        }
                        tzVar.T = 2;
                        o1 o1Var2 = new o1(tzVar, (byte) 3);
                        tzVar.R = o1Var2;
                        pm.i3(o1Var2, 150L);
                    }
                }
                break;
            default:
                gk4 gk4Var = (gk4) obj;
                gk4Var.getClass();
                ut5 J05 = pm.J0(qbgVar, false);
                pd0 pd0Var = (pd0) gk4Var.e;
                if (pd0Var == view && (keVar = pd0Var.b) != null) {
                    keVar.setPadding(J05.a, J05.b, J05.c, J05.d);
                }
                break;
        }
        return qbg.b;
    }

    @Override // hjf
    public final void b(int i, ArrayList arrayList) {
        pm.i3(new e20((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override // sv7
    public final void c(int i) {
        yf yfVar = (yf) this.b;
        if (i == 0) {
            yfVar.run();
        }
    }

    @Override // k22
    public final void d(boolean z) {
        k kVar = (k) this.b;
        wx wxVar = kVar.P.O;
        if (wxVar != null) {
            kVar.h = true;
            wxVar.a(true);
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
    @Override // gb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        aff G = mbVar.R1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!rf6.a0 ? f > pm.M(60.0f) : f < view.getMeasuredWidth() - pm.M(60.0f)) {
                z = true;
                bh2 bh2Var = (bh2) view;
                if (!z) {
                    bh2Var.c(!bh2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            wpb wpbVar = mbVar.S1;
                            boolean b = bh2Var.b();
                            wpbVar.edit_rank = b;
                            wpbVar.leave = b;
                            wpbVar.join = b;
                            wpbVar.invite = b;
                            wpbVar.demote = b;
                            wpbVar.promote = b;
                            if (mbVar.V1) {
                                wpb wpbVar2 = mbVar.S1;
                                boolean b2 = bh2Var.b();
                                wpbVar2.unban = b2;
                                wpbVar2.unkick = b2;
                                wpbVar2.ban = b2;
                                wpbVar2.kick = b2;
                                break;
                            }
                        } else {
                            mbVar.X1 = !mbVar.X1;
                            break;
                        }
                        break;
                    case 3:
                        wpb wpbVar3 = mbVar.S1;
                        boolean b3 = bh2Var.b();
                        wpbVar3.demote = b3;
                        wpbVar3.promote = b3;
                        break;
                    case 4:
                        wpb wpbVar4 = mbVar.S1;
                        boolean b4 = bh2Var.b();
                        wpbVar4.unban = b4;
                        wpbVar4.unkick = b4;
                        wpbVar4.ban = b4;
                        wpbVar4.kick = b4;
                        break;
                    case 5:
                        wpb wpbVar5 = mbVar.S1;
                        boolean b5 = bh2Var.b();
                        wpbVar5.join = b5;
                        wpbVar5.invite = b5;
                        break;
                    case 6:
                        mbVar.S1.leave = bh2Var.b();
                        break;
                    case 7:
                        mbVar.S1.edit_rank = bh2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            wpb wpbVar6 = mbVar.S1;
                            boolean b6 = bh2Var.b();
                            wpbVar6.group_call = b6;
                            wpbVar6.invites = b6;
                            wpbVar6.settings = b6;
                            wpbVar6.info = b6;
                            break;
                        } else {
                            mbVar.Y1 = !mbVar.Y1;
                            break;
                        }
                    case 9:
                        wpb wpbVar7 = mbVar.S1;
                        boolean b7 = bh2Var.b();
                        wpbVar7.settings = b7;
                        wpbVar7.info = b7;
                        break;
                    case 10:
                        mbVar.S1.invites = bh2Var.b();
                        break;
                    case 11:
                        mbVar.S1.group_call = bh2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            wpb wpbVar8 = mbVar.S1;
                            boolean b8 = bh2Var.b();
                            wpbVar8.pinned = b8;
                            wpbVar8.edit = b8;
                            wpbVar8.delete = b8;
                            break;
                        } else {
                            mbVar.Z1 = !mbVar.Z1;
                            break;
                        }
                    case 13:
                        mbVar.S1.delete = bh2Var.b();
                        break;
                    case 14:
                        mbVar.S1.edit = bh2Var.b();
                        break;
                    case 15:
                        mbVar.S1.pinned = bh2Var.b();
                        break;
                    case 16:
                        bm6 bm6Var = mbVar.U1;
                        if (bm6Var == null) {
                            bm6Var = new bm6();
                            mbVar.U1 = bm6Var;
                        }
                        bm6Var.b();
                        if (bh2Var.b() && (arrayList = mbVar.T1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = nth.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.U1.k(n, gg7.w1(mbVar.a).b2(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.R1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    bh2 bh2Var2 = (bh2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.T1.size()) {
                        return;
                    }
                    long n2 = nth.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i5)).peer);
                    s8d b22 = gg7.w1(mbVar.a).b2(Long.valueOf(n2));
                    bm6 bm6Var2 = mbVar.U1;
                    if (bm6Var2 == null) {
                        bm6Var2 = new bm6();
                        mbVar.U1 = bm6Var2;
                    }
                    boolean d = bm6Var2.d(n2);
                    bm6 bm6Var3 = mbVar.U1;
                    if (d) {
                        bm6Var3.l(n2);
                        bh2Var2.c(false, true);
                    } else {
                        bm6Var3.k(n2, b22);
                        bh2Var2.c(true, true);
                    }
                    mbVar.R1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        bh2 bh2Var3 = (bh2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.R1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // tv7
    public final void f(vv7 vv7Var, int i) {
        ek ekVar = (ek) this.b;
        try {
            if (i == 0) {
                ekVar.setText(rf6.M0(2131751357, null));
            } else {
                ekVar.setText(rf6.M0(2131745063, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // q2a
    public final void g(float f) {
        lv lvVar = (lv) this.b;
        z77 z77Var = lvVar.Q;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(lvVar.Q, f);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lc lcVar = (lc) this.b;
        aff affVar = (aff) obj;
        if (lcVar.k2) {
            return;
        }
        byte b = 1;
        if (affVar.d == 1) {
            Object obj3 = affVar.H;
            if (obj3 instanceof vfd) {
                vfd vfdVar = (vfd) obj3;
                lcVar.j2 = vfdVar;
                lcVar.f2.setText("");
                lcVar.Y0(false);
                lcVar.i2.i(rf6.a0(null, null, 2131754282, vfdVar.title), false, true);
                lcVar.Z0();
                lcVar.a2.j3.O(false);
                lcVar.Y1.b(1, true);
                pm.i3(new ic(lcVar, b), 250L);
            }
        }
    }

    @Override // ia6
    public final void k1() {
        xn xnVar = (xn) this.b;
        xnVar.b();
        xnVar.f();
    }

    @Override // iy2
    public final void l(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((l9) obj).a(j, true);
                break;
            default:
                ((n9) obj).b(j);
                break;
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                t11 h = bfVar.h(-1, true, true);
                h.d();
                zzd zzdVar = new zzd();
                zzdVar.tone = kbi.b(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(zzdVar, new mc(b2), new p((Object) r0Var, (Object) h, (Object) bfVar, (byte) 2));
                break;
            case 6:
                ((sb) obj).run();
                break;
            case 7:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                w1e w1eVar = new w1e();
                w1eVar.bot = fcVar.getMessagesController().s1(fcVar.V);
                w1eVar.commission_permille = 0;
                bf bfVar2 = new bf(3, null, fcVar.getParentActivity());
                bfVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(w1eVar, new tb(fcVar, bfVar2, b2));
                break;
            case 12:
                ((rg) obj).run();
                break;
            case 13:
                ((sg) obj).run();
                break;
            case 14:
                ((uu) obj).run();
                break;
            case 15:
                ((ag3) obj).run();
                break;
            case 16:
                ((n62) obj).run();
                bfVar.dismiss();
                break;
            case 18:
                ((ef2) obj).run();
                break;
            case 19:
                ((ic7) obj).run();
                break;
            default:
                ((t00) obj).run();
                break;
        }
    }

    @Override // ia6
    public final boolean r() {
        return false;
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // ia6
    public final boolean v(float f) {
        return false;
    }

    @Override // ia6
    public final void a() {
    }

    @Override // ia6
    public final void y() {
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // q2a
    public final void h(float f) {
    }

    @Override // ia6
    public final void k(boolean z) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
