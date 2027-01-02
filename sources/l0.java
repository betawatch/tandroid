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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements te, vu7, m8, ix2, p79, vjf, qc, dt7, et7, f86, gy9, x12, zo5, gjf, qk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // f86
    public final void I() {
        xn xnVar = (xn) this.b;
        xnVar.b();
        xnVar.f();
    }

    @Override // gjf
    public final void a(int i, ArrayList arrayList) {
        pm.i3(new d20((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override // dt7
    public final void b(int i) {
        yf yfVar = (yf) this.b;
        if (i == 0) {
            yfVar.run();
        }
    }

    @Override // x12
    public final void d(boolean z) {
        k kVar = (k) this.b;
        wx wxVar = kVar.P.O;
        if (wxVar != null) {
            kVar.h = true;
            wxVar.a(true);
        }
    }

    @Override // gy9
    public final void e(float f) {
        lv lvVar = (lv) this.b;
        n57 n57Var = lvVar.Q;
        if (n57Var == null) {
            return;
        }
        n57Var.b0 = f;
        MediaController.x().f0(lvVar.Q, f);
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        ek ekVar = (ek) this.b;
        try {
            if (i == 0) {
                ekVar.setText(md6.M0(2131751357, null));
            } else {
                ekVar.setText(md6.M0(2131745063, null));
            }
        } catch (Exception unused) {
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
    @Override // p79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        zef G = mbVar.R1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!md6.a0 ? f > pm.M(60.0f) : f < view.getMeasuredWidth() - pm.M(60.0f)) {
                z = true;
                gg2 gg2Var = (gg2) view;
                if (!z) {
                    gg2Var.c(!gg2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            vkb vkbVar = mbVar.S1;
                            boolean b = gg2Var.b();
                            vkbVar.edit_rank = b;
                            vkbVar.leave = b;
                            vkbVar.join = b;
                            vkbVar.invite = b;
                            vkbVar.demote = b;
                            vkbVar.promote = b;
                            if (mbVar.V1) {
                                vkb vkbVar2 = mbVar.S1;
                                boolean b2 = gg2Var.b();
                                vkbVar2.unban = b2;
                                vkbVar2.unkick = b2;
                                vkbVar2.ban = b2;
                                vkbVar2.kick = b2;
                                break;
                            }
                        } else {
                            mbVar.X1 = !mbVar.X1;
                            break;
                        }
                        break;
                    case 3:
                        vkb vkbVar3 = mbVar.S1;
                        boolean b3 = gg2Var.b();
                        vkbVar3.demote = b3;
                        vkbVar3.promote = b3;
                        break;
                    case 4:
                        vkb vkbVar4 = mbVar.S1;
                        boolean b4 = gg2Var.b();
                        vkbVar4.unban = b4;
                        vkbVar4.unkick = b4;
                        vkbVar4.ban = b4;
                        vkbVar4.kick = b4;
                        break;
                    case 5:
                        vkb vkbVar5 = mbVar.S1;
                        boolean b5 = gg2Var.b();
                        vkbVar5.join = b5;
                        vkbVar5.invite = b5;
                        break;
                    case 6:
                        mbVar.S1.leave = gg2Var.b();
                        break;
                    case 7:
                        mbVar.S1.edit_rank = gg2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            vkb vkbVar6 = mbVar.S1;
                            boolean b6 = gg2Var.b();
                            vkbVar6.group_call = b6;
                            vkbVar6.invites = b6;
                            vkbVar6.settings = b6;
                            vkbVar6.info = b6;
                            break;
                        } else {
                            mbVar.Y1 = !mbVar.Y1;
                            break;
                        }
                    case 9:
                        vkb vkbVar7 = mbVar.S1;
                        boolean b7 = gg2Var.b();
                        vkbVar7.settings = b7;
                        vkbVar7.info = b7;
                        break;
                    case 10:
                        mbVar.S1.invites = gg2Var.b();
                        break;
                    case 11:
                        mbVar.S1.group_call = gg2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            vkb vkbVar8 = mbVar.S1;
                            boolean b8 = gg2Var.b();
                            vkbVar8.pinned = b8;
                            vkbVar8.edit = b8;
                            vkbVar8.delete = b8;
                            break;
                        } else {
                            mbVar.Z1 = !mbVar.Z1;
                            break;
                        }
                    case 13:
                        mbVar.S1.delete = gg2Var.b();
                        break;
                    case 14:
                        mbVar.S1.edit = gg2Var.b();
                        break;
                    case 15:
                        mbVar.S1.pinned = gg2Var.b();
                        break;
                    case 16:
                        xj6 xj6Var = mbVar.U1;
                        if (xj6Var == null) {
                            xj6Var = new xj6();
                            mbVar.U1 = xj6Var;
                        }
                        xj6Var.b();
                        if (gg2Var.b() && (arrayList = mbVar.T1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = pth.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.U1.k(n, rd7.w1(mbVar.a).b2(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.R1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    gg2 gg2Var2 = (gg2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.T1.size()) {
                        return;
                    }
                    long n2 = pth.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i5)).peer);
                    w8d b22 = rd7.w1(mbVar.a).b2(Long.valueOf(n2));
                    xj6 xj6Var2 = mbVar.U1;
                    if (xj6Var2 == null) {
                        xj6Var2 = new xj6();
                        mbVar.U1 = xj6Var2;
                    }
                    boolean d = xj6Var2.d(n2);
                    xj6 xj6Var3 = mbVar.U1;
                    if (d) {
                        xj6Var3.l(n2);
                        gg2Var2.c(false, true);
                    } else {
                        xj6Var3.k(n2, b22);
                        gg2Var2.c(true, true);
                    }
                    mbVar.R1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        gg2 gg2Var3 = (gg2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.R1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // f86
    public final boolean j() {
        return false;
    }

    @Override // f86
    public final boolean k(float f) {
        return false;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lc lcVar = (lc) this.b;
        zef zefVar = (zef) obj;
        if (lcVar.k2) {
            return;
        }
        byte b = 1;
        if (zefVar.d == 1) {
            Object obj3 = zefVar.H;
            if (obj3 instanceof yfd) {
                yfd yfdVar = (yfd) obj3;
                lcVar.j2 = yfdVar;
                lcVar.f2.setText("");
                lcVar.Y0(false);
                lcVar.i2.i(md6.a0(null, null, 2131754282, yfdVar.title), false, true);
                lcVar.Z0();
                lcVar.a2.j3.O(false);
                lcVar.Y1.b(1, true);
                pm.i3(new ic(lcVar, b), 250L);
            }
        }
    }

    @Override // ix2
    public final void m(long j) {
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
    public final void p(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                o11 h = bfVar.h(-1, true, true);
                h.d();
                e0e e0eVar = new e0e();
                e0eVar.tone = hci.b(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(e0eVar, new mc(b2), new p((Object) r0Var, (Object) h, (Object) bfVar, (byte) 2));
                break;
            case 6:
                ((sb) obj).run();
                break;
            case 7:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                b2e b2eVar = new b2e();
                b2eVar.bot = fcVar.getMessagesController().s1(fcVar.V);
                b2eVar.commission_permille = 0;
                bf bfVar2 = new bf(3, null, fcVar.getParentActivity());
                bfVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(b2eVar, new tb(fcVar, bfVar2, b2));
                break;
            case 12:
                ((ug) obj).run();
                break;
            case 13:
                ((vg) obj).run();
                break;
            case 14:
                ((uu) obj).run();
                break;
            case 15:
                ((xe3) obj).run();
                break;
            case 16:
                ((a62) obj).run();
                bfVar.dismiss();
                break;
            case 18:
                ((je2) obj).run();
                break;
            case 19:
                ((v97) obj).run();
                break;
            default:
                ((s00) obj).run();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // vu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mbg r2(View view, mbg mbgVar) {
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
                wr5 J0 = pm.J0(mbgVar, false);
                wr5 J02 = pm.J0(mbgVar, true);
                actionBarLayout.x1 = J0;
                actionBarLayout.y1 = J02;
                actionBarLayout.w1 = mbgVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.n(actionBarLayout.getChildAt(i3), mbgVar);
                }
                break;
            case 10:
                wr5 J03 = pm.J0(mbgVar, true);
                ((we) obj).l.setPadding(J03.a, J03.b, J03.c, J03.d);
                break;
            case 24:
                sz szVar = (sz) obj;
                jz jzVar = szVar.K;
                rz rzVar = szVar.W;
                boolean i4 = szVar.i(mbgVar);
                wr5 J04 = pm.J0(mbgVar, false);
                jbg jbgVar = mbgVar.a;
                int i5 = jbgVar.g(2).d;
                int i6 = i4 ? jbgVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = mbgVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = qz.d(g);
                    i2 = qz.e(g);
                    i = d;
                }
                int i8 = J04.a;
                int i9 = J04.b;
                int i10 = J04.c;
                int i11 = J04.d;
                rz rzVar2 = new rz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = rzVar.a;
                int i15 = rzVar.g;
                boolean z3 = true == z2 && i8 == rzVar.b && i9 == rzVar.c && i10 == rzVar.d && i11 == rzVar.e && i5 == rzVar.f && i14 == rzVar.h && i13 == rzVar.i && i12 == i15;
                szVar.i0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = szVar.e0;
                    if (i16 < 0 || i12 != i16) {
                        szVar.f();
                        szVar.w(i12 > i15, false);
                    } else {
                        szVar.f();
                        szVar.i0 = true;
                    }
                }
                if (!z3) {
                    szVar.W = rzVar2;
                    szVar.J = i12 > pm.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    jzVar.j(mbgVar);
                } else {
                    jzVar.k(mbgVar, false);
                }
                if (!z3) {
                    szVar.b.requestLayout();
                    p02 p02Var = szVar.d;
                    if (p02Var != null) {
                        p02Var.requestLayout();
                    }
                    f12 f12Var = (f12) szVar;
                    boolean z4 = f12Var.o1;
                    int i17 = i12 - i11;
                    if (i17 > pm.M(50.0f)) {
                        if (f12Var.o()) {
                            f12Var.F3 = i17;
                        } else {
                            f12Var.E3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (f12Var.i0 && (r5 = f12Var.K1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        f12Var.y3 = z;
                        if (i12 > 0) {
                            f12Var.t3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = f12Var.J1;
                            b12 b12Var = f12Var.r3;
                            if (b12Var.d != 0) {
                                b12Var.d = 0;
                                p02 p02Var2 = f12Var.d;
                                if (p02Var2 != null) {
                                    p02Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((z12) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        f12Var.t0(f12Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        f02 f02Var = f12Var.Q1;
                        if (f02Var != null) {
                            f02Var.s(i12 > 0);
                        }
                        h02 h02Var = f12Var.b2;
                        if (h02Var != null) {
                            h02Var.s(i12 > 0);
                        }
                    }
                    sja sjaVar = f12Var.k2;
                    if (sjaVar != null) {
                        sjaVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = f12Var.j2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    zm0 zm0Var = f12Var.M1;
                    if (zm0Var != null) {
                        rz rzVar3 = f12Var.W;
                        zm0Var.u(pm.M(29.0f), pm.M(29.0f), rzVar3.i, rzVar3.h, true);
                    }
                    if (!z2 && (o1Var = szVar.R) == null && szVar.S) {
                        szVar.S = false;
                        if (o1Var != null) {
                            pm.r(o1Var);
                        }
                        szVar.T = 2;
                        o1 o1Var2 = new o1(szVar, (byte) 3);
                        szVar.R = o1Var2;
                        pm.i3(o1Var2, 150L);
                    }
                }
                break;
            default:
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                wr5 J05 = pm.J0(mbgVar, false);
                od0 od0Var = (od0) mi4Var.e;
                if (od0Var == view && (keVar = od0Var.b) != null) {
                    keVar.setPadding(J05.a, J05.b, J05.c, J05.d);
                }
                break;
        }
        return mbg.b;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        ((v80) this.b).t(i * 60, i == 0 ? 71 : 70);
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        fz fzVar = (fz) this.b;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0(fzVar, (byte) 10));
        duration.start();
    }

    @Override // f86
    public final void c() {
    }

    @Override // f86
    public final void n() {
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // gy9
    public final void h(float f) {
    }

    @Override // f86
    public final void i(boolean z) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
