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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements vd, yz7, m8, r03, vf9, oy7, py7, qd6, r7a, u32, au5, lmc, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qd6
    public final void C() {
        jn jnVar = (jn) this.b;
        jnVar.b();
        jnVar.f();
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        ((i80) this.b).v(i * 60, i == 0 ? 71 : 70);
    }

    @Override // lmc
    public final void a(int i, ArrayList arrayList) {
        bm.g3(new d40((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override // oy7
    public final void b(int i) {
        se seVar = (se) this.b;
        if (i == 0) {
            seVar.run();
        }
    }

    @Override // u32
    public final void c(boolean z) {
        m mVar = (m) this.b;
        px pxVar = mVar.M.L;
        if (pxVar != null) {
            mVar.h = true;
            pxVar.a(true);
        }
    }

    @Override // r7a
    public final void f(float f) {
        yu yuVar = (yu) this.b;
        db7 db7Var = yuVar.N;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
        MediaController.y().f0(yuVar.N, f);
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
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        kic G = mbVar.O1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!ki6.a0 ? f > bm.M(60.0f) : f < view.getMeasuredWidth() - bm.M(60.0f)) {
                z = true;
                dj2 dj2Var = (dj2) view;
                if (!z) {
                    dj2Var.c(!dj2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                            boolean b = dj2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (mbVar.S1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                                boolean b2 = dj2Var.b();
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
                        boolean b3 = dj2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.P1;
                        boolean b4 = dj2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.P1;
                        boolean b5 = dj2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        mbVar.P1.leave = dj2Var.b();
                        break;
                    case 7:
                        mbVar.P1.edit_rank = dj2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.P1;
                            boolean b6 = dj2Var.b();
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
                        boolean b7 = dj2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        mbVar.P1.invites = dj2Var.b();
                        break;
                    case 11:
                        mbVar.P1.group_call = dj2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = mbVar.P1;
                            boolean b8 = dj2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            mbVar.W1 = !mbVar.W1;
                            break;
                        }
                    case 13:
                        mbVar.P1.delete = dj2Var.b();
                        break;
                    case 14:
                        mbVar.P1.edit = dj2Var.b();
                        break;
                    case 15:
                        mbVar.P1.pinned = dj2Var.b();
                        break;
                    case 16:
                        wo6 wo6Var = mbVar.R1;
                        if (wo6Var == null) {
                            wo6Var = new wo6();
                            mbVar.R1 = wo6Var;
                        }
                        wo6Var.b();
                        if (dj2Var.b() && (arrayList = mbVar.Q1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = si3.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.R1.k(n, oj7.s1(mbVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.O1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    dj2 dj2Var2 = (dj2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.Q1.size()) {
                        return;
                    }
                    long n2 = si3.n(((TLRPC.ChannelParticipant) mbVar.Q1.get(i5)).peer);
                    TLRPC.User X1 = oj7.s1(mbVar.a).X1(Long.valueOf(n2));
                    wo6 wo6Var2 = mbVar.R1;
                    if (wo6Var2 == null) {
                        wo6Var2 = new wo6();
                        mbVar.R1 = wo6Var2;
                    }
                    boolean d = wo6Var2.d(n2);
                    wo6 wo6Var3 = mbVar.R1;
                    if (d) {
                        wo6Var3.l(n2);
                        dj2Var2.c(false, true);
                    } else {
                        wo6Var3.k(n2, X1);
                        dj2Var2.c(true, true);
                    }
                    mbVar.O1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        dj2 dj2Var3 = (dj2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.O1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // qd6
    public final boolean j() {
        return false;
    }

    @Override // py7
    public final void k(ry7 ry7Var, int i) {
        mj mjVar = (mj) this.b;
        try {
            if (i == 0) {
                mjVar.setText(ki6.M0(2131751393, null));
            } else {
                mjVar.setText(ki6.M0(2131745174, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // r03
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
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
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
                ((hu) obj).run();
                break;
            case 11:
                ((of) obj).run();
                break;
            case 12:
                ((pf) obj).run();
                break;
            case 13:
                ((bh3) obj).run();
                break;
            case 14:
                ((y72) obj).run();
                deVar.dismiss();
                break;
            case 16:
                ((yg2) obj).run();
                break;
            case 17:
                ((eg7) obj).run();
                break;
        }
    }

    @Override // qd6
    public final boolean p(float f) {
        return false;
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // yz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rdd r1(View view, rdd rddVar) {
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
                xw5 I0 = bm.I0(rddVar, false);
                xw5 I02 = bm.I0(rddVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = rddVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), rddVar);
                }
                break;
            case 8:
                xw5 I03 = bm.I0(rddVar, true);
                ((yd) obj).l.setPadding(I03.a, I03.b, I03.c, I03.d);
                break;
            case 22:
                hz hzVar = (hz) obj;
                zy zyVar = hzVar.H;
                gz gzVar = hzVar.T;
                boolean i4 = hzVar.i(rddVar);
                xw5 I04 = bm.I0(rddVar, false);
                odd oddVar = rddVar.a;
                int i5 = oddVar.g(2).d;
                int i6 = i4 ? oddVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = rddVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = fz.d(g);
                    i2 = fz.e(g);
                    i = d;
                }
                int i8 = I04.a;
                int i9 = I04.b;
                int i10 = I04.c;
                int i11 = I04.d;
                gz gzVar2 = new gz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = gzVar.a;
                int i15 = gzVar.g;
                boolean z3 = true == z2 && i8 == gzVar.b && i9 == gzVar.c && i10 == gzVar.d && i11 == gzVar.e && i5 == gzVar.f && i14 == gzVar.h && i13 == gzVar.i && i12 == i15;
                hzVar.f0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = hzVar.b0;
                    if (i16 < 0 || i12 != i16) {
                        hzVar.f();
                        hzVar.x(i12 > i15, false);
                    } else {
                        hzVar.f();
                        hzVar.f0 = true;
                    }
                }
                if (!z3) {
                    hzVar.T = gzVar2;
                    hzVar.G = i12 > bm.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    zyVar.j(rddVar);
                } else {
                    zyVar.k(rddVar, false);
                }
                if (!z3) {
                    hzVar.b.requestLayout();
                    k22 k22Var = hzVar.d;
                    if (k22Var != null) {
                        k22Var.requestLayout();
                    }
                    b32 b32Var = (b32) hzVar;
                    boolean z4 = b32Var.l1;
                    int i17 = i12 - i11;
                    if (i17 > bm.M(50.0f)) {
                        if (b32Var.o()) {
                            b32Var.C3 = i17;
                        } else {
                            b32Var.B3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (b32Var.f0 && (r5 = b32Var.H1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        b32Var.v3 = z;
                        if (i12 > 0) {
                            b32Var.q3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = b32Var.G1;
                            x22 x22Var = b32Var.o3;
                            if (x22Var.d != 0) {
                                x22Var.d = 0;
                                k22 k22Var2 = b32Var.d;
                                if (k22Var2 != null) {
                                    k22Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((w32) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        b32Var.t0(b32Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        y12 y12Var = b32Var.N1;
                        if (y12Var != null) {
                            y12Var.s(i12 > 0);
                        }
                        b22 b22Var = b32Var.Y1;
                        if (b22Var != null) {
                            b22Var.s(i12 > 0);
                        }
                    }
                    eva evaVar = b32Var.h2;
                    if (evaVar != null) {
                        evaVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = b32Var.g2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    rm0 rm0Var = b32Var.J1;
                    if (rm0Var != null) {
                        gz gzVar3 = b32Var.T;
                        rm0Var.u(bm.M(29.0f), bm.M(29.0f), gzVar3.i, gzVar3.h, true);
                    }
                    if (!z2 && (p1Var = hzVar.O) == null && hzVar.P) {
                        hzVar.P = false;
                        if (p1Var != null) {
                            bm.r(p1Var);
                        }
                        hzVar.Q = 2;
                        p1 p1Var2 = new p1(hzVar, (byte) 3);
                        hzVar.O = p1Var2;
                        bm.g3(p1Var2, 150L);
                    }
                }
                break;
            default:
                wl4 wl4Var = (wl4) obj;
                wl4Var.getClass();
                xw5 I05 = bm.I0(rddVar, false);
                cd0 cd0Var = (cd0) wl4Var.d;
                if (cd0Var == view && (kdVar = cd0Var.b) != null) {
                    kdVar.setPadding(I05.a, I05.b, I05.c, I05.d);
                }
                break;
        }
        return rdd.b;
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((vy) obj, (byte) 9));
                duration.start();
                break;
            default:
                mf0 mf0Var = (mf0) obj;
                if (z && !z2) {
                    mf0Var.b();
                    break;
                }
                break;
        }
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    private final void u(ImageReceiver imageReceiver) {
    }

    private final void v(ImageReceiver imageReceiver) {
    }

    @Override // qd6
    public final void e() {
    }

    @Override // r7a
    public final void h(float f) {
    }

    @Override // qd6
    public final void i(boolean z) {
    }

    @Override // qd6
    public final void r() {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void s(int i, Drawable drawable) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
