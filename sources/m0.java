// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.m;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements vd, gz7, m8, h03, we9, yx7, zx7, qc6, n6a, y32, bt5, pkc, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        ((h80) this.b).l(i * 60, i == 0 ? 71 : 70);
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((vy) obj, (byte) 9));
                duration.start();
                break;
            default:
                lf0 lf0Var = (lf0) obj;
                if (z && !z2) {
                    lf0Var.b();
                    break;
                }
                break;
        }
    }

    @Override // yx7
    public final void b(int i) {
        se seVar = (se) this.b;
        if (i == 0) {
            seVar.run();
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
    @Override // we9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        sgc G = mbVar.O1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!kh6.a0 ? f > bm.M(60.0f) : f < view.getMeasuredWidth() - bm.M(60.0f)) {
                z = true;
                ri2 ri2Var = (ri2) view;
                if (!z) {
                    ri2Var.c(!ri2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                            boolean b = ri2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (mbVar.S1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                                boolean b2 = ri2Var.b();
                                tL_channelAdminLogEventsFilter2.unban = b2;
                                tL_channelAdminLogEventsFilter2.unkick = b2;
                                tL_channelAdminLogEventsFilter2.ban = b2;
                                tL_channelAdminLogEventsFilter2.kick = b2;
                                break;
                            }
                        } else {
                            mbVar.U1 = !mbVar.U1;
                            break;
                        }
                        break;
                    case 3:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = mbVar.P1;
                        boolean b3 = ri2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.P1;
                        boolean b4 = ri2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.P1;
                        boolean b5 = ri2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        mbVar.P1.leave = ri2Var.b();
                        break;
                    case 7:
                        mbVar.P1.edit_rank = ri2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.P1;
                            boolean b6 = ri2Var.b();
                            tL_channelAdminLogEventsFilter6.group_call = b6;
                            tL_channelAdminLogEventsFilter6.invites = b6;
                            tL_channelAdminLogEventsFilter6.settings = b6;
                            tL_channelAdminLogEventsFilter6.info = b6;
                            break;
                        } else {
                            mbVar.V1 = !mbVar.V1;
                            break;
                        }
                    case 9:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = mbVar.P1;
                        boolean b7 = ri2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        mbVar.P1.invites = ri2Var.b();
                        break;
                    case 11:
                        mbVar.P1.group_call = ri2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = mbVar.P1;
                            boolean b8 = ri2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            mbVar.W1 = !mbVar.W1;
                            break;
                        }
                    case 13:
                        mbVar.P1.delete = ri2Var.b();
                        break;
                    case 14:
                        mbVar.P1.edit = ri2Var.b();
                        break;
                    case 15:
                        mbVar.P1.pinned = ri2Var.b();
                        break;
                    case 16:
                        wn6 wn6Var = mbVar.R1;
                        if (wn6Var == null) {
                            wn6Var = new wn6();
                            mbVar.R1 = wn6Var;
                        }
                        wn6Var.b();
                        if (ri2Var.b() && (arrayList = mbVar.Q1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = gi3.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.R1.k(n, xi7.s1(mbVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.O1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    ri2 ri2Var2 = (ri2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.Q1.size()) {
                        return;
                    }
                    long n2 = gi3.n(((TLRPC.ChannelParticipant) mbVar.Q1.get(i5)).peer);
                    TLRPC.User X1 = xi7.s1(mbVar.a).X1(Long.valueOf(n2));
                    wn6 wn6Var2 = mbVar.R1;
                    if (wn6Var2 == null) {
                        wn6Var2 = new wn6();
                        mbVar.R1 = wn6Var2;
                    }
                    boolean d = wn6Var2.d(n2);
                    wn6 wn6Var3 = mbVar.R1;
                    if (d) {
                        wn6Var3.l(n2);
                        ri2Var2.c(false, true);
                    } else {
                        wn6Var3.k(n2, X1);
                        ri2Var2.c(true, true);
                    }
                    mbVar.O1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        ri2 ri2Var3 = (ri2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.O1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // pkc
    public final void d(int i, ArrayList arrayList) {
        bm.g3(new f40((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override // y32
    public final void e(boolean z) {
        m mVar = (m) this.b;
        px pxVar = mVar.M.L;
        if (pxVar != null) {
            mVar.h = true;
            pxVar.a(true);
        }
    }

    @Override // n6a
    public final void f(float f) {
        yu yuVar = (yu) this.b;
        pa7 pa7Var = yuVar.N;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(yuVar.N, f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // gz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sbd f0(View view, sbd sbdVar) {
        int i;
        int i2;
        p1 p1Var;
        boolean z;
        WindowInsets g;
        kd kdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                yv5 I0 = bm.I0(sbdVar, false);
                yv5 I02 = bm.I0(sbdVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = sbdVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), sbdVar);
                }
                break;
            case 8:
                yv5 I03 = bm.I0(sbdVar, true);
                ((yd) obj).l.setPadding(I03.a, I03.b, I03.c, I03.d);
                break;
            case 22:
                iz izVar = (iz) obj;
                zy zyVar = izVar.H;
                hz hzVar = izVar.T;
                boolean i4 = izVar.i(sbdVar);
                yv5 I04 = bm.I0(sbdVar, false);
                pbd pbdVar = sbdVar.a;
                int i5 = pbdVar.g(2).d;
                int i6 = i4 ? pbdVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = sbdVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = gz.d(g);
                    i2 = gz.e(g);
                    i = d;
                }
                int i8 = I04.a;
                int i9 = I04.b;
                int i10 = I04.c;
                int i11 = I04.d;
                hz hzVar2 = new hz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = hzVar.a;
                int i15 = hzVar.g;
                boolean z3 = true == z2 && i8 == hzVar.b && i9 == hzVar.c && i10 == hzVar.d && i11 == hzVar.e && i5 == hzVar.f && i14 == hzVar.h && i13 == hzVar.i && i12 == i15;
                izVar.f0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = izVar.b0;
                    if (i16 < 0 || i12 != i16) {
                        izVar.f();
                        izVar.x(i12 > i15, false);
                    } else {
                        izVar.f();
                        izVar.f0 = true;
                    }
                }
                if (!z3) {
                    izVar.T = hzVar2;
                    izVar.G = i12 > bm.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    zyVar.j(sbdVar);
                } else {
                    zyVar.k(sbdVar, false);
                }
                if (!z3) {
                    izVar.b.requestLayout();
                    o22 o22Var = izVar.d;
                    if (o22Var != null) {
                        o22Var.requestLayout();
                    }
                    f32 f32Var = (f32) izVar;
                    boolean z4 = f32Var.l1;
                    int i17 = i12 - i11;
                    if (i17 > bm.M(50.0f)) {
                        if (f32Var.o()) {
                            f32Var.C3 = i17;
                        } else {
                            f32Var.B3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (f32Var.f0 && (r5 = f32Var.H1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        f32Var.v3 = z;
                        if (i12 > 0) {
                            f32Var.q3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = f32Var.G1;
                            b32 b32Var = f32Var.o3;
                            if (b32Var.d != 0) {
                                b32Var.d = 0;
                                o22 o22Var2 = f32Var.d;
                                if (o22Var2 != null) {
                                    o22Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((a42) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        f32Var.t0(f32Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        c22 c22Var = f32Var.N1;
                        if (c22Var != null) {
                            c22Var.s(i12 > 0);
                        }
                        f22 f22Var = f32Var.Y1;
                        if (f22Var != null) {
                            f22Var.s(i12 > 0);
                        }
                    }
                    xta xtaVar = f32Var.h2;
                    if (xtaVar != null) {
                        xtaVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = f32Var.g2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    qm0 qm0Var = f32Var.J1;
                    if (qm0Var != null) {
                        hz hzVar3 = f32Var.T;
                        qm0Var.u(bm.M(29.0f), bm.M(29.0f), hzVar3.i, hzVar3.h, true);
                    }
                    if (!z2 && (p1Var = izVar.O) == null && izVar.P) {
                        izVar.P = false;
                        if (p1Var != null) {
                            bm.r(p1Var);
                        }
                        izVar.Q = 2;
                        p1 p1Var2 = new p1(izVar, (byte) 3);
                        izVar.O = p1Var2;
                        bm.g3(p1Var2, 150L);
                    }
                }
                break;
            default:
                hl4 hl4Var = (hl4) obj;
                hl4Var.getClass();
                yv5 I05 = bm.I0(sbdVar, false);
                bd0 bd0Var = (bd0) hl4Var.d;
                if (bd0Var == view && (kdVar = bd0Var.b) != null) {
                    kdVar.setPadding(I05.a, I05.b, I05.c, I05.d);
                }
                break;
        }
        return sbd.b;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // zx7
    public final void i(by7 by7Var, int i) {
        mj mjVar = (mj) this.b;
        try {
            if (i == 0) {
                mjVar.setText(kh6.M0(2131751392, null));
            } else {
                mjVar.setText(kh6.M0(2131745204, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // h03
    public final void k(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((k9) obj).a(j, true);
                break;
            default:
                ((m9) obj).b(j);
                break;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new tc(b2), new p((Object) s0Var, (Object) h, (Object) deVar, (byte) 2));
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 15:
            default:
                ((g00) obj).run();
                break;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = fcVar.getMessagesController().o1(fcVar.S);
                updatestarrefprogram.commission_permille = 0;
                de deVar2 = new de(3, null, fcVar.getParentActivity());
                deVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new tb(fcVar, deVar2, b2));
                break;
            case 7:
                ((sb) obj).run();
                break;
            case 10:
                ((gu) obj).run();
                break;
            case 11:
                ((of) obj).run();
                break;
            case 12:
                ((pf) obj).run();
                break;
            case 13:
                ((qg3) obj).run();
                break;
            case 14:
                ((b82) obj).run();
                deVar.dismiss();
                break;
            case 16:
                ((qg2) obj).run();
                break;
            case 17:
                ((nf7) obj).run();
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // qc6
    public final void q0() {
        jn jnVar = (jn) this.b;
        jnVar.b();
        jnVar.f();
    }

    @Override // qc6
    public final boolean u() {
        return false;
    }

    @Override // qc6
    public final boolean v(float f) {
        return false;
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    @Override // qc6
    public final void a() {
    }

    @Override // n6a
    public final void g(float f) {
    }

    @Override // qc6
    public final void s(boolean z) {
    }

    @Override // qc6
    public final void z() {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
