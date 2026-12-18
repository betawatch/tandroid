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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements wd, i68, m8, w13, qm9, p48, q48, ui6, ifa, v42, uy5, hvc, ck {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        ((t80) this.b).e(i * 60, i == 0 ? 71 : 70);
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // i68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cod J0(View view, cod codVar) {
        int i;
        int i2;
        o1 o1Var;
        boolean z;
        WindowInsets g;
        ld ldVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.z1;
                u16 I0 = cm.I0(codVar, false);
                u16 I02 = cm.I0(codVar, true);
                actionBarLayout.x1 = I0;
                actionBarLayout.y1 = I02;
                actionBarLayout.w1 = codVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), codVar);
                }
                break;
            case 8:
                u16 I03 = cm.I0(codVar, true);
                ((zd) obj).l.setPadding(I03.a, I03.b, I03.c, I03.d);
                break;
            case 22:
                mz mzVar = (mz) obj;
                ez ezVar = mzVar.K;
                lz lzVar = mzVar.W;
                boolean i4 = mzVar.i(codVar);
                u16 I04 = cm.I0(codVar, false);
                znd zndVar = codVar.a;
                int i5 = zndVar.g(2).d;
                int i6 = i4 ? zndVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = codVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = kz.d(g);
                    i2 = kz.e(g);
                    i = d;
                }
                int i8 = I04.a;
                int i9 = I04.b;
                int i10 = I04.c;
                int i11 = I04.d;
                lz lzVar2 = new lz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = lzVar.a;
                int i15 = lzVar.g;
                boolean z3 = true == z2 && i8 == lzVar.b && i9 == lzVar.c && i10 == lzVar.d && i11 == lzVar.e && i5 == lzVar.f && i14 == lzVar.h && i13 == lzVar.i && i12 == i15;
                mzVar.i0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = mzVar.e0;
                    if (i16 < 0 || i12 != i16) {
                        mzVar.f();
                        mzVar.w(i12 > i15, false);
                    } else {
                        mzVar.f();
                        mzVar.i0 = true;
                    }
                }
                if (!z3) {
                    mzVar.W = lzVar2;
                    mzVar.J = i12 > cm.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    ezVar.j(codVar);
                } else {
                    ezVar.k(codVar, false);
                }
                if (!z3) {
                    mzVar.b.requestLayout();
                    m32 m32Var = mzVar.d;
                    if (m32Var != null) {
                        m32Var.requestLayout();
                    }
                    d42 d42Var = (d42) mzVar;
                    boolean z4 = d42Var.o1;
                    int i17 = i12 - i11;
                    if (i17 > cm.M(50.0f)) {
                        if (d42Var.o()) {
                            d42Var.F3 = i17;
                        } else {
                            d42Var.E3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (d42Var.i0 && (r5 = d42Var.K1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        d42Var.y3 = z;
                        if (i12 > 0) {
                            d42Var.t3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = d42Var.J1;
                            z32 z32Var = d42Var.r3;
                            if (z32Var.d != 0) {
                                z32Var.d = 0;
                                m32 m32Var2 = d42Var.d;
                                if (m32Var2 != null) {
                                    m32Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((x42) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        d42Var.s0(d42Var.q0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        a32 a32Var = d42Var.Q1;
                        if (a32Var != null) {
                            a32Var.s(i12 > 0);
                        }
                        d32 d32Var = d42Var.b2;
                        if (d32Var != null) {
                            d32Var.s(i12 > 0);
                        }
                    }
                    z2b z2bVar = d42Var.k2;
                    if (z2bVar != null) {
                        z2bVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = d42Var.j2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    hn0 hn0Var = d42Var.M1;
                    if (hn0Var != null) {
                        lz lzVar3 = d42Var.W;
                        hn0Var.u(cm.M(29.0f), cm.M(29.0f), lzVar3.i, lzVar3.h, true);
                    }
                    if (!z2 && (o1Var = mzVar.R) == null && mzVar.S) {
                        mzVar.S = false;
                        if (o1Var != null) {
                            cm.r(o1Var);
                        }
                        mzVar.T = 2;
                        o1 o1Var2 = new o1(mzVar, (byte) 3);
                        mzVar.R = o1Var2;
                        cm.g3(o1Var2, 150L);
                    }
                }
                break;
            default:
                pp4 pp4Var = (pp4) obj;
                pp4Var.getClass();
                u16 I05 = cm.I0(codVar, false);
                nd0 nd0Var = (nd0) pp4Var.d;
                if (nd0Var == view && (ldVar = nd0Var.b) != null) {
                    ldVar.setPadding(I05.a, I05.b, I05.c, I05.d);
                }
                break;
        }
        return cod.b;
    }

    @Override // ui6
    public final void L() {
        kn knVar = (kn) this.b;
        knVar.b();
        knVar.f();
    }

    @Override // hvc
    public final void a(int i, ArrayList arrayList) {
        cm.g3(new n40((o1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override // p48
    public final void b(int i) {
        te teVar = (te) this.b;
        if (i == 0) {
            teVar.run();
        }
    }

    @Override // v42
    public final void d(boolean z) {
        m mVar = (m) this.b;
        rx rxVar = mVar.P.O;
        if (rxVar != null) {
            mVar.h = true;
            rxVar.a(true);
        }
    }

    @Override // ifa
    public final void e(float f) {
        av avVar = (av) this.b;
        ug7 ug7Var = avVar.Q;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        MediaController.x().f0(avVar.Q, f);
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
    @Override // qm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        zqc G = mbVar.R1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!on6.a0 ? f > cm.M(60.0f) : f < view.getMeasuredWidth() - cm.M(60.0f)) {
                z = true;
                gk2 gk2Var = (gk2) view;
                if (!z) {
                    gk2Var.c(!gk2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.S1;
                            boolean b = gk2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (mbVar.V1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.S1;
                                boolean b2 = gk2Var.b();
                                tL_channelAdminLogEventsFilter2.unban = b2;
                                tL_channelAdminLogEventsFilter2.unkick = b2;
                                tL_channelAdminLogEventsFilter2.ban = b2;
                                tL_channelAdminLogEventsFilter2.kick = b2;
                                break;
                            }
                        } else {
                            mbVar.X1 = !mbVar.X1;
                            break;
                        }
                        break;
                    case 3:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = mbVar.S1;
                        boolean b3 = gk2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.S1;
                        boolean b4 = gk2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.S1;
                        boolean b5 = gk2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        mbVar.S1.leave = gk2Var.b();
                        break;
                    case 7:
                        mbVar.S1.edit_rank = gk2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.S1;
                            boolean b6 = gk2Var.b();
                            tL_channelAdminLogEventsFilter6.group_call = b6;
                            tL_channelAdminLogEventsFilter6.invites = b6;
                            tL_channelAdminLogEventsFilter6.settings = b6;
                            tL_channelAdminLogEventsFilter6.info = b6;
                            break;
                        } else {
                            mbVar.Y1 = !mbVar.Y1;
                            break;
                        }
                    case 9:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = mbVar.S1;
                        boolean b7 = gk2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        mbVar.S1.invites = gk2Var.b();
                        break;
                    case 11:
                        mbVar.S1.group_call = gk2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = mbVar.S1;
                            boolean b8 = gk2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            mbVar.Z1 = !mbVar.Z1;
                            break;
                        }
                    case 13:
                        mbVar.S1.delete = gk2Var.b();
                        break;
                    case 14:
                        mbVar.S1.edit = gk2Var.b();
                        break;
                    case 15:
                        mbVar.S1.pinned = gk2Var.b();
                        break;
                    case 16:
                        cu6 cu6Var = mbVar.U1;
                        if (cu6Var == null) {
                            cu6Var = new cu6();
                            mbVar.U1 = cu6Var;
                        }
                        cu6Var.b();
                        if (gk2Var.b() && (arrayList = mbVar.T1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = gl3.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.U1.k(n, ep7.s1(mbVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.R1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    gk2 gk2Var2 = (gk2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.T1.size()) {
                        return;
                    }
                    long n2 = gl3.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i5)).peer);
                    TLRPC.User X1 = ep7.s1(mbVar.a).X1(Long.valueOf(n2));
                    cu6 cu6Var2 = mbVar.U1;
                    if (cu6Var2 == null) {
                        cu6Var2 = new cu6();
                        mbVar.U1 = cu6Var2;
                    }
                    boolean d = cu6Var2.d(n2);
                    cu6 cu6Var3 = mbVar.U1;
                    if (d) {
                        cu6Var3.l(n2);
                        gk2Var2.c(false, true);
                    } else {
                        cu6Var3.k(n2, X1);
                        gk2Var2.c(true, true);
                    }
                    mbVar.R1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        gk2 gk2Var3 = (gk2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.R1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // q48
    public final void h(s48 s48Var, int i) {
        nj njVar = (nj) this.b;
        try {
            if (i == 0) {
                njVar.setText(on6.M0(2131751393, null));
            } else {
                njVar.setText(on6.M0(2131745138, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // ui6
    public final boolean j() {
        return false;
    }

    @Override // ui6
    public final boolean k(float f) {
        return false;
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // w13
    public final void n(long j) {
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
    public final void o(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                k21 h = eeVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(deletetone, new tc(b2), new o((Object) r0Var, (Object) h, (Object) eeVar, (byte) 2));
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
                ((m00) obj).run();
                break;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = fcVar.getMessagesController().o1(fcVar.V);
                updatestarrefprogram.commission_permille = 0;
                ee eeVar2 = new ee(3, null, fcVar.getParentActivity());
                eeVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new tb(fcVar, eeVar2, b2));
                break;
            case 7:
                ((sb) obj).run();
                break;
            case 10:
                ((ju) obj).run();
                break;
            case 11:
                ((pf) obj).run();
                break;
            case 12:
                ((qf) obj).run();
                break;
            case 13:
                ((qj3) obj).run();
                break;
            case 14:
                ((b92) obj).run();
                eeVar.dismiss();
                break;
            case 16:
                ((bi2) obj).run();
                break;
            case 17:
                ((tl7) obj).run();
                break;
        }
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new f0((az) obj, (byte) 9));
                duration.start();
                break;
            default:
                xf0 xf0Var = (xf0) obj;
                if (z && !z2) {
                    xf0Var.b();
                    break;
                }
                break;
        }
    }

    @Override // ui6
    public final void c() {
    }

    @Override // ui6
    public final void q() {
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    @Override // ifa
    public final void g(float f) {
    }

    @Override // ui6
    public final void i(boolean z) {
    }

    private final void m(int i, Drawable drawable) {
    }

    private final void r(int i, Drawable drawable) {
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
