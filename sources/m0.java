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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements ud, ty7, m8, e03, ne9, lx7, mx7, pc6, h6a, u32, at5, gkc, ak {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // ty7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kbd F0(View view, kbd kbdVar) {
        int i;
        int i2;
        p1 p1Var;
        boolean z;
        WindowInsets g;
        jd jdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                xv5 I0 = am.I0(kbdVar, false);
                xv5 I02 = am.I0(kbdVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = kbdVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), kbdVar);
                }
                break;
            case 8:
                xv5 I03 = am.I0(kbdVar, true);
                ((xd) obj).l.setPadding(I03.a, I03.b, I03.c, I03.d);
                break;
            case 22:
                gz gzVar = (gz) obj;
                yy yyVar = gzVar.H;
                fz fzVar = gzVar.T;
                boolean i4 = gzVar.i(kbdVar);
                xv5 I04 = am.I0(kbdVar, false);
                hbd hbdVar = kbdVar.a;
                int i5 = hbdVar.g(2).d;
                int i6 = i4 ? hbdVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = kbdVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = ez.d(g);
                    i2 = ez.e(g);
                    i = d;
                }
                int i8 = I04.a;
                int i9 = I04.b;
                int i10 = I04.c;
                int i11 = I04.d;
                fz fzVar2 = new fz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = fzVar.a;
                int i15 = fzVar.g;
                boolean z3 = true == z2 && i8 == fzVar.b && i9 == fzVar.c && i10 == fzVar.d && i11 == fzVar.e && i5 == fzVar.f && i14 == fzVar.h && i13 == fzVar.i && i12 == i15;
                gzVar.f0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = gzVar.b0;
                    if (i16 < 0 || i12 != i16) {
                        gzVar.f();
                        gzVar.x(i12 > i15, false);
                    } else {
                        gzVar.f();
                        gzVar.f0 = true;
                    }
                }
                if (!z3) {
                    gzVar.T = fzVar2;
                    gzVar.G = i12 > am.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    yyVar.j(kbdVar);
                } else {
                    yyVar.k(kbdVar, false);
                }
                if (!z3) {
                    gzVar.b.requestLayout();
                    k22 k22Var = gzVar.d;
                    if (k22Var != null) {
                        k22Var.requestLayout();
                    }
                    b32 b32Var = (b32) gzVar;
                    boolean z4 = b32Var.l1;
                    int i17 = i12 - i11;
                    if (i17 > am.M(50.0f)) {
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
                    qta qtaVar = b32Var.h2;
                    if (qtaVar != null) {
                        qtaVar.setStatusBarInset(z4 ? 0 : i9);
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
                        fz fzVar3 = b32Var.T;
                        rm0Var.u(am.M(29.0f), am.M(29.0f), fzVar3.i, fzVar3.h, true);
                    }
                    if (!z2 && (p1Var = gzVar.O) == null && gzVar.P) {
                        gzVar.P = false;
                        if (p1Var != null) {
                            am.r(p1Var);
                        }
                        gzVar.Q = 2;
                        p1 p1Var2 = new p1(gzVar, (byte) 3);
                        gzVar.O = p1Var2;
                        am.g3(p1Var2, 150L);
                    }
                }
                break;
            default:
                hl4 hl4Var = (hl4) obj;
                hl4Var.getClass();
                xv5 I05 = am.I0(kbdVar, false);
                bd0 bd0Var = (bd0) hl4Var.d;
                if (bd0Var == view && (jdVar = bd0Var.b) != null) {
                    jdVar.setPadding(I05.a, I05.b, I05.c, I05.d);
                }
                break;
        }
        return kbd.b;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((uy) obj, (byte) 9));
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

    @Override // lx7
    public final void b(int i) {
        re reVar = (re) this.b;
        if (i == 0) {
            reVar.run();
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
    @Override // ne9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        lb lbVar = (lb) this.b;
        ggc G = lbVar.O1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!jh6.a0 ? f > am.M(60.0f) : f < view.getMeasuredWidth() - am.M(60.0f)) {
                z = true;
                ri2 ri2Var = (ri2) view;
                if (!z) {
                    ri2Var.c(!ri2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = lbVar.P1;
                            boolean b = ri2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (lbVar.S1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = lbVar.P1;
                                boolean b2 = ri2Var.b();
                                tL_channelAdminLogEventsFilter2.unban = b2;
                                tL_channelAdminLogEventsFilter2.unkick = b2;
                                tL_channelAdminLogEventsFilter2.ban = b2;
                                tL_channelAdminLogEventsFilter2.kick = b2;
                                break;
                            }
                        } else {
                            lbVar.U1 = !lbVar.U1;
                            break;
                        }
                        break;
                    case 3:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = lbVar.P1;
                        boolean b3 = ri2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = lbVar.P1;
                        boolean b4 = ri2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = lbVar.P1;
                        boolean b5 = ri2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        lbVar.P1.leave = ri2Var.b();
                        break;
                    case 7:
                        lbVar.P1.edit_rank = ri2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = lbVar.P1;
                            boolean b6 = ri2Var.b();
                            tL_channelAdminLogEventsFilter6.group_call = b6;
                            tL_channelAdminLogEventsFilter6.invites = b6;
                            tL_channelAdminLogEventsFilter6.settings = b6;
                            tL_channelAdminLogEventsFilter6.info = b6;
                            break;
                        } else {
                            lbVar.V1 = !lbVar.V1;
                            break;
                        }
                    case 9:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = lbVar.P1;
                        boolean b7 = ri2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        lbVar.P1.invites = ri2Var.b();
                        break;
                    case 11:
                        lbVar.P1.group_call = ri2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = lbVar.P1;
                            boolean b8 = ri2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            lbVar.W1 = !lbVar.W1;
                            break;
                        }
                    case 13:
                        lbVar.P1.delete = ri2Var.b();
                        break;
                    case 14:
                        lbVar.P1.edit = ri2Var.b();
                        break;
                    case 15:
                        lbVar.P1.pinned = ri2Var.b();
                        break;
                    case 16:
                        vn6 vn6Var = lbVar.R1;
                        if (vn6Var == null) {
                            vn6Var = new vn6();
                            lbVar.R1 = vn6Var;
                        }
                        vn6Var.b();
                        if (ri2Var.b() && (arrayList = lbVar.Q1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = fi3.n(((TLRPC.ChannelParticipant) obj).peer);
                                lbVar.R1.k(n, li7.s1(lbVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                lbVar.O1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    ri2 ri2Var2 = (ri2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= lbVar.Q1.size()) {
                        return;
                    }
                    long n2 = fi3.n(((TLRPC.ChannelParticipant) lbVar.Q1.get(i5)).peer);
                    TLRPC.User X1 = li7.s1(lbVar.a).X1(Long.valueOf(n2));
                    vn6 vn6Var2 = lbVar.R1;
                    if (vn6Var2 == null) {
                        vn6Var2 = new vn6();
                        lbVar.R1 = vn6Var2;
                    }
                    boolean d = vn6Var2.d(n2);
                    vn6 vn6Var3 = lbVar.R1;
                    if (d) {
                        vn6Var3.l(n2);
                        ri2Var2.c(false, true);
                    } else {
                        vn6Var3.k(n2, X1);
                        ri2Var2.c(true, true);
                    }
                    lbVar.O1.O(true);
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
        lbVar.O1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // gkc
    public final void d(int i, ArrayList arrayList) {
        am.g3(new d40((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override // u32
    public final void e(boolean z) {
        m mVar = (m) this.b;
        ox oxVar = mVar.M.L;
        if (oxVar != null) {
            mVar.h = true;
            oxVar.a(true);
        }
    }

    @Override // h6a
    public final void f(float f) {
        xu xuVar = (xu) this.b;
        ca7 ca7Var = xuVar.N;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(xuVar.N, f);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // mx7
    public final void i(ox7 ox7Var, int i) {
        lj ljVar = (lj) this.b;
        try {
            if (i == 0) {
                ljVar.setText(jh6.M0(2131751393, null));
            } else {
                ljVar.setText(jh6.M0(2131745190, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // e03
    public final void l(long j) {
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

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                u11 h = ceVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new sc(b2), new p((Object) s0Var, (Object) h, (Object) ceVar, (byte) 2));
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
                ((f00) obj).run();
                break;
            case 6:
                ec ecVar = (ec) obj;
                ecVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ecVar.getMessagesController().o1(ecVar.S);
                updatestarrefprogram.commission_permille = 0;
                ce ceVar2 = new ce(3, null, ecVar.getParentActivity());
                ceVar2.r(150L);
                ecVar.getConnectionsManager().sendRequest(updatestarrefprogram, new sb(ecVar, ceVar2, b2));
                break;
            case 7:
                ((rb) obj).run();
                break;
            case 10:
                ((gu) obj).run();
                break;
            case 11:
                ((nf) obj).run();
                break;
            case 12:
                ((of) obj).run();
                break;
            case 13:
                ((pg3) obj).run();
                break;
            case 14:
                ((y72) obj).run();
                ceVar.dismiss();
                break;
            case 16:
                ((pg2) obj).run();
                break;
            case 17:
                ((bf7) obj).run();
                break;
        }
    }

    @Override // pc6
    public final void p0() {
        in inVar = (in) this.b;
        inVar.b();
        inVar.f();
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        ((h80) this.b).p(i * 60, i == 0 ? 71 : 70);
    }

    @Override // pc6
    public final boolean t() {
        return false;
    }

    @Override // pc6
    public final boolean u(float f) {
        return false;
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    @Override // pc6
    public final void a() {
    }

    @Override // h6a
    public final void g(float f) {
    }

    @Override // pc6
    public final void r(boolean z) {
    }

    @Override // pc6
    public final void y() {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void k(int i, Drawable drawable) {
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
