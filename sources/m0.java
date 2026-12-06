// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements td, by7, m8, c03, rd9, tw7, uw7, lb6, t5a, u32, xr5, wjc, vj, p25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        ((c80) this.b).p(i * 60, i == 0 ? 71 : 70);
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // tw7
    public final void b(int i) {
        le leVar = (le) this.b;
        if (i == 0) {
            leVar.run();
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
    @Override // rd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        lb lbVar = (lb) this.b;
        yfc G = lbVar.O1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!fg6.a0 ? f > ul.M(60.0f) : f < view.getMeasuredWidth() - ul.M(60.0f)) {
                z = true;
                ni2 ni2Var = (ni2) view;
                if (!z) {
                    ni2Var.c(!ni2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = lbVar.P1;
                            boolean b = ni2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (lbVar.S1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = lbVar.P1;
                                boolean b2 = ni2Var.b();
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
                        boolean b3 = ni2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = lbVar.P1;
                        boolean b4 = ni2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = lbVar.P1;
                        boolean b5 = ni2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        lbVar.P1.leave = ni2Var.b();
                        break;
                    case 7:
                        lbVar.P1.edit_rank = ni2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = lbVar.P1;
                            boolean b6 = ni2Var.b();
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
                        boolean b7 = ni2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        lbVar.P1.invites = ni2Var.b();
                        break;
                    case 11:
                        lbVar.P1.group_call = ni2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = lbVar.P1;
                            boolean b8 = ni2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            lbVar.W1 = !lbVar.W1;
                            break;
                        }
                    case 13:
                        lbVar.P1.delete = ni2Var.b();
                        break;
                    case 14:
                        lbVar.P1.edit = ni2Var.b();
                        break;
                    case 15:
                        lbVar.P1.pinned = ni2Var.b();
                        break;
                    case 16:
                        qm6 qm6Var = lbVar.R1;
                        if (qm6Var == null) {
                            qm6Var = new qm6();
                            lbVar.R1 = qm6Var;
                        }
                        qm6Var.b();
                        if (ni2Var.b() && (arrayList = lbVar.Q1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = ai3.n(((TLRPC.ChannelParticipant) obj).peer);
                                lbVar.R1.k(n, qh7.s1(lbVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                lbVar.O1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    ni2 ni2Var2 = (ni2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= lbVar.Q1.size()) {
                        return;
                    }
                    long n2 = ai3.n(((TLRPC.ChannelParticipant) lbVar.Q1.get(i5)).peer);
                    TLRPC.User X1 = qh7.s1(lbVar.a).X1(Long.valueOf(n2));
                    qm6 qm6Var2 = lbVar.R1;
                    if (qm6Var2 == null) {
                        qm6Var2 = new qm6();
                        lbVar.R1 = qm6Var2;
                    }
                    boolean d = qm6Var2.d(n2);
                    qm6 qm6Var3 = lbVar.R1;
                    if (d) {
                        qm6Var3.l(n2);
                        ni2Var2.c(false, true);
                    } else {
                        qm6Var3.k(n2, X1);
                        ni2Var2.c(true, true);
                    }
                    lbVar.O1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        ni2 ni2Var3 = (ni2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        lbVar.O1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // wjc
    public final void d(int i, ArrayList arrayList) {
        ul.f3(new c40((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override // u32
    public final void e(boolean z) {
        m mVar = (m) this.b;
        kx kxVar = mVar.M.L;
        if (kxVar != null) {
            mVar.h = true;
            kxVar.a(true);
        }
    }

    @Override // t5a
    public final void f(float f) {
        tu tuVar = (tu) this.b;
        k97 k97Var = tuVar.N;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(tuVar.N, f);
    }

    @Override // uw7
    public final void h(ww7 ww7Var, int i) {
        gj gjVar = (gj) this.b;
        try {
            if (i == 0) {
                gjVar.setText(fg6.M0(2131751392, null));
            } else {
                gjVar.setText(fg6.M0(2131745213, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // c03
    public final void i(long j) {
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

    @Override // p25
    public final void j(int i) {
        hh0 hh0Var = (hh0) this.b;
        t25 t25Var = hh0Var.a;
        h25 h25Var = hh0Var.g;
        if (Build.VERSION.SDK_INT < 31 || h25Var == null) {
            return;
        }
        if (hh0Var.l || t25.f().a) {
            if (v1e.a(i, 4) || v1e.a(i, 2)) {
                d35 e = t25Var.e();
                ViewGroup viewGroup = hh0Var.n;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), hh0Var.m.getWidth(), hh0Var.n.getY() + hh0Var.n.getHeight());
                }
                h25Var.g(e);
            }
            h25Var.c = hh0Var.o;
            h25Var.d = hh0Var.m;
            h25Var.f(!(t25Var.j > 0));
            int i2 = t25Var.k;
            int i3 = t25Var.l;
            h25Var.t = i2;
            h25Var.u = i3;
            h25Var.h();
            h25Var.e();
            Runnable runnable = hh0Var.j;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // lb6
    public final void q0() {
        cn cnVar = (cn) this.b;
        cnVar.b();
        cnVar.e();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                p11 j = wdVar.j(-1, true, true);
                j.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new sc(b2), new p((Object) s0Var, (Object) j, (Object) wdVar, (byte) 2));
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 14:
            default:
                ((a00) obj).run();
                break;
            case 6:
                ec ecVar = (ec) obj;
                ecVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ecVar.getMessagesController().o1(ecVar.S);
                updatestarrefprogram.commission_permille = 0;
                wd wdVar2 = new wd(3, null, ecVar.getParentActivity());
                wdVar2.t(150L);
                ecVar.getConnectionsManager().sendRequest(updatestarrefprogram, new sb(ecVar, wdVar2, b2));
                break;
            case 7:
                ((rb) obj).run();
                break;
            case 9:
                ((bu) obj).run();
                break;
            case 10:
                ((hf) obj).run();
                break;
            case 11:
                ((jf) obj).run();
                break;
            case 12:
                ((lg3) obj).run();
                break;
            case 13:
                ((x72) obj).run();
                wdVar.dismiss();
                break;
            case 15:
                ((mg2) obj).run();
                break;
            case 16:
                ((ie7) obj).run();
                break;
        }
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // lb6
    public final boolean u() {
        return false;
    }

    @Override // lb6
    public final boolean v(float f) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // by7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zad w0(View view, zad zadVar) {
        int i;
        int i2;
        p1 p1Var;
        boolean z;
        WindowInsets g;
        ld ldVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                uu5 I0 = ul.I0(zadVar, false);
                uu5 I02 = ul.I0(zadVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = zadVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), zadVar);
                }
                break;
            case 21:
                cz czVar = (cz) obj;
                uy uyVar = czVar.H;
                bz bzVar = czVar.T;
                boolean i4 = czVar.i(zadVar);
                uu5 I03 = ul.I0(zadVar, false);
                wad wadVar = zadVar.a;
                int i5 = wadVar.g(2).d;
                int i6 = i4 ? wadVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = zadVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = az.d(g);
                    i2 = az.e(g);
                    i = d;
                }
                int i8 = I03.a;
                int i9 = I03.b;
                int i10 = I03.c;
                int i11 = I03.d;
                bz bzVar2 = new bz(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = bzVar.a;
                int i15 = bzVar.g;
                boolean z3 = true == z2 && i8 == bzVar.b && i9 == bzVar.c && i10 == bzVar.d && i11 == bzVar.e && i5 == bzVar.f && i14 == bzVar.h && i13 == bzVar.i && i12 == i15;
                czVar.f0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = czVar.b0;
                    if (i16 < 0 || i12 != i16) {
                        czVar.f();
                        czVar.x(i12 > i15, false);
                    } else {
                        czVar.f();
                        czVar.f0 = true;
                    }
                }
                if (!z3) {
                    czVar.T = bzVar2;
                    czVar.G = i12 > ul.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    uyVar.j(zadVar);
                } else {
                    uyVar.k(zadVar, false);
                }
                if (!z3) {
                    czVar.b.requestLayout();
                    k22 k22Var = czVar.d;
                    if (k22Var != null) {
                        k22Var.requestLayout();
                    }
                    b32 b32Var = (b32) czVar;
                    boolean z4 = b32Var.l1;
                    int i17 = i12 - i11;
                    if (i17 > ul.M(50.0f)) {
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
                    ata ataVar = b32Var.h2;
                    if (ataVar != null) {
                        ataVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = b32Var.g2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    lm0 lm0Var = b32Var.J1;
                    if (lm0Var != null) {
                        bz bzVar3 = b32Var.T;
                        lm0Var.u(ul.M(29.0f), ul.M(29.0f), bzVar3.i, bzVar3.h, true);
                    }
                    if (!z2 && (p1Var = czVar.O) == null && czVar.P) {
                        czVar.P = false;
                        if (p1Var != null) {
                            ul.r(p1Var);
                        }
                        czVar.Q = 2;
                        p1 p1Var2 = new p1(czVar, (byte) 3);
                        czVar.O = p1Var2;
                        ul.f3(p1Var2, 150L);
                    }
                }
                break;
            default:
                dl4 dl4Var = (dl4) obj;
                dl4Var.getClass();
                uu5 I04 = ul.I0(zadVar, false);
                wc0 wc0Var = (wc0) dl4Var.d;
                if (wc0Var == view && (ldVar = wc0Var.b) != null) {
                    ldVar.setPadding(I04.a, I04.b, I04.c, I04.d);
                }
                break;
        }
        return zad.b;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((qy) obj, (byte) 8));
                duration.start();
                break;
            default:
                gf0 gf0Var = (gf0) obj;
                if (z && !z2) {
                    gf0Var.b();
                    break;
                }
                break;
        }
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    @Override // lb6
    public final void a() {
    }

    @Override // t5a
    public final void g(float f) {
    }

    @Override // lb6
    public final void s(boolean z) {
    }

    @Override // lb6
    public final void z() {
    }

    private final void k(int i, Drawable drawable) {
    }

    private final void m(int i, Drawable drawable) {
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
