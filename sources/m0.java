// default package

import android.animation.ValueAnimator;
import android.content.DialogInterface;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements nd, ux7, l8, xz2, id9, mw7, nw7, gb6, j5a, p32, qr5, pjc, pj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // ux7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tad A0(View view, tad tadVar) {
        int i;
        int i2;
        p1 p1Var;
        boolean z;
        WindowInsets g;
        hd hdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                nu5 I0 = pl.I0(tadVar, false);
                nu5 I02 = pl.I0(tadVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = tadVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), tadVar);
                }
                break;
            case 22:
                xy xyVar = (xy) obj;
                py pyVar = xyVar.H;
                wy wyVar = xyVar.T;
                boolean i4 = xyVar.i(tadVar);
                nu5 I03 = pl.I0(tadVar, false);
                qad qadVar = tadVar.a;
                int i5 = qadVar.g(2).d;
                int i6 = i4 ? qadVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = tadVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = vy.d(g);
                    i2 = vy.e(g);
                    i = d;
                }
                int i8 = I03.a;
                int i9 = I03.b;
                int i10 = I03.c;
                int i11 = I03.d;
                wy wyVar2 = new wy(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = wyVar.a;
                int i15 = wyVar.g;
                boolean z3 = true == z2 && i8 == wyVar.b && i9 == wyVar.c && i10 == wyVar.d && i11 == wyVar.e && i5 == wyVar.f && i14 == wyVar.h && i13 == wyVar.i && i12 == i15;
                xyVar.f0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = xyVar.b0;
                    if (i16 < 0 || i12 != i16) {
                        xyVar.f();
                        xyVar.w(i12 > i15, false);
                    } else {
                        xyVar.f();
                        xyVar.f0 = true;
                    }
                }
                if (!z3) {
                    xyVar.T = wyVar2;
                    xyVar.G = i12 > pl.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    pyVar.j(tadVar);
                } else {
                    pyVar.k(tadVar, false);
                }
                if (!z3) {
                    xyVar.b.requestLayout();
                    f22 f22Var = xyVar.d;
                    if (f22Var != null) {
                        f22Var.requestLayout();
                    }
                    w22 w22Var = (w22) xyVar;
                    boolean z4 = w22Var.l1;
                    int i17 = i12 - i11;
                    if (i17 > pl.M(50.0f)) {
                        if (w22Var.o()) {
                            w22Var.C3 = i17;
                        } else {
                            w22Var.B3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (w22Var.f0 && (r5 = w22Var.H1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        w22Var.v3 = z;
                        if (i12 > 0) {
                            w22Var.q3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = w22Var.G1;
                            s22 s22Var = w22Var.o3;
                            if (s22Var.d != 0) {
                                s22Var.d = 0;
                                f22 f22Var2 = w22Var.d;
                                if (f22Var2 != null) {
                                    f22Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((r32) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        w22Var.t0(w22Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        t12 t12Var = w22Var.N1;
                        if (t12Var != null) {
                            t12Var.s(i12 > 0);
                        }
                        w12 w12Var = w22Var.Y1;
                        if (w12Var != null) {
                            w12Var.s(i12 > 0);
                        }
                    }
                    nsa nsaVar = w22Var.h2;
                    if (nsaVar != null) {
                        nsaVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = w22Var.g2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    hm0 hm0Var = w22Var.J1;
                    if (hm0Var != null) {
                        wy wyVar3 = w22Var.T;
                        hm0Var.u(pl.M(29.0f), pl.M(29.0f), wyVar3.i, wyVar3.h, true);
                    }
                    if (!z2 && (p1Var = xyVar.O) == null && xyVar.P) {
                        xyVar.P = false;
                        if (p1Var != null) {
                            pl.r(p1Var);
                        }
                        xyVar.Q = 2;
                        p1 p1Var2 = new p1(xyVar, (byte) 3);
                        xyVar.O = p1Var2;
                        pl.f3(p1Var2, 150L);
                    }
                }
                break;
            default:
                bl4 bl4Var = (bl4) obj;
                bl4Var.getClass();
                nu5 I04 = pl.I0(tadVar, false);
                rc0 rc0Var = (rc0) bl4Var.d;
                if (rc0Var == view && (hdVar = rc0Var.b) != null) {
                    hdVar.setPadding(I04.a, I04.b, I04.c, I04.d);
                }
                break;
        }
        return tad.b;
    }

    @Override // gb6
    public final void E() {
        xm xmVar = (xm) this.b;
        xmVar.b();
        xmVar.e();
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // pjc
    public final void a(int i, ArrayList arrayList) {
        pl.f3(new x30((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override // mw7
    public final void b(int i) {
        fe feVar = (fe) this.b;
        if (i == 0) {
            feVar.run();
        }
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((ly) obj, (byte) 8));
                duration.start();
                break;
            default:
                bf0 bf0Var = (bf0) obj;
                if (z && !z2) {
                    bf0Var.a();
                    break;
                }
                break;
        }
    }

    @Override // p32
    public final void c(boolean z) {
        m mVar = (m) this.b;
        fx fxVar = mVar.M.L;
        if (fxVar != null) {
            mVar.h = true;
            fxVar.a(true);
        }
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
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
    @Override // id9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        jb jbVar = (jb) this.b;
        rfc G = jbVar.O1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!ag6.a0 ? f > pl.M(60.0f) : f < view.getMeasuredWidth() - pl.M(60.0f)) {
                z = true;
                ii2 ii2Var = (ii2) view;
                if (!z) {
                    ii2Var.c(!ii2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.P1;
                            boolean b = ii2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (jbVar.S1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.P1;
                                boolean b2 = ii2Var.b();
                                tL_channelAdminLogEventsFilter2.unban = b2;
                                tL_channelAdminLogEventsFilter2.unkick = b2;
                                tL_channelAdminLogEventsFilter2.ban = b2;
                                tL_channelAdminLogEventsFilter2.kick = b2;
                                break;
                            }
                        } else {
                            jbVar.U1 = !jbVar.U1;
                            break;
                        }
                        break;
                    case 3:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = jbVar.P1;
                        boolean b3 = ii2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = jbVar.P1;
                        boolean b4 = ii2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = jbVar.P1;
                        boolean b5 = ii2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        jbVar.P1.leave = ii2Var.b();
                        break;
                    case 7:
                        jbVar.P1.edit_rank = ii2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = jbVar.P1;
                            boolean b6 = ii2Var.b();
                            tL_channelAdminLogEventsFilter6.group_call = b6;
                            tL_channelAdminLogEventsFilter6.invites = b6;
                            tL_channelAdminLogEventsFilter6.settings = b6;
                            tL_channelAdminLogEventsFilter6.info = b6;
                            break;
                        } else {
                            jbVar.V1 = !jbVar.V1;
                            break;
                        }
                    case 9:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = jbVar.P1;
                        boolean b7 = ii2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        jbVar.P1.invites = ii2Var.b();
                        break;
                    case 11:
                        jbVar.P1.group_call = ii2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = jbVar.P1;
                            boolean b8 = ii2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            jbVar.W1 = !jbVar.W1;
                            break;
                        }
                    case 13:
                        jbVar.P1.delete = ii2Var.b();
                        break;
                    case 14:
                        jbVar.P1.edit = ii2Var.b();
                        break;
                    case 15:
                        jbVar.P1.pinned = ii2Var.b();
                        break;
                    case 16:
                        lm6 lm6Var = jbVar.R1;
                        if (lm6Var == null) {
                            lm6Var = new lm6();
                            jbVar.R1 = lm6Var;
                        }
                        lm6Var.b();
                        if (ii2Var.b() && (arrayList = jbVar.Q1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = uh3.n(((TLRPC.ChannelParticipant) obj).peer);
                                jbVar.R1.k(n, kh7.s1(jbVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                jbVar.O1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    ii2 ii2Var2 = (ii2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= jbVar.Q1.size()) {
                        return;
                    }
                    long n2 = uh3.n(((TLRPC.ChannelParticipant) jbVar.Q1.get(i5)).peer);
                    TLRPC.User X1 = kh7.s1(jbVar.a).X1(Long.valueOf(n2));
                    lm6 lm6Var2 = jbVar.R1;
                    if (lm6Var2 == null) {
                        lm6Var2 = new lm6();
                        jbVar.R1 = lm6Var2;
                    }
                    boolean d = lm6Var2.d(n2);
                    lm6 lm6Var3 = jbVar.R1;
                    if (d) {
                        lm6Var3.l(n2);
                        ii2Var2.c(false, true);
                    } else {
                        lm6Var3.k(n2, X1);
                        ii2Var2.c(true, true);
                    }
                    jbVar.O1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        ii2 ii2Var3 = (ii2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        jbVar.O1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // j5a
    public final void g(float f) {
        ou ouVar = (ou) this.b;
        e97 e97Var = ouVar.N;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        MediaController.z().k0(ouVar.N, f);
    }

    @Override // nw7
    public final void i(pw7 pw7Var, int i) {
        aj ajVar = (aj) this.b;
        try {
            if (i == 0) {
                ajVar.setText(ag6.M0(2131751391, null));
            } else {
                ajVar.setText(ag6.M0(2131745212, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // xz2
    public final void k(long j) {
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

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        n8 n8Var;
        s7 s7Var = (s7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = s7Var.d) != null && n8Var.isShowing()) {
            s7Var.d.d(true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                k11 g = qdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new qc(b2), new p((Object) s0Var, (Object) g, (Object) qdVar, (byte) 2));
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((vz) obj).run();
                break;
            case 6:
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().o1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                qd qdVar2 = new qd(3, null, ccVar.getParentActivity());
                qdVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, qdVar2, b2));
                break;
            case 7:
                ((pb) obj).run();
                break;
            case 8:
                qd qdVar3 = (qd) obj;
                DialogInterface.OnCancelListener onCancelListener = qdVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(qdVar3);
                }
                qdVar3.dismiss();
                break;
            case 10:
                ((wt) obj).run();
                break;
            case 11:
                ((bf) obj).run();
                break;
            case 12:
                ((cf) obj).run();
                break;
            case 13:
                ((fg3) obj).run();
                break;
            case 14:
                ((s72) obj).run();
                qdVar.dismiss();
                break;
            case 16:
                ((hg2) obj).run();
                break;
            case 17:
                ((ed7) obj).run();
                break;
        }
    }

    @Override // gb6
    public final boolean q() {
        return false;
    }

    @Override // gb6
    public final boolean r(float f) {
        return false;
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        ((x70) this.b).x(i * 60, i == 0 ? 71 : 70);
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    @Override // gb6
    public final void d() {
    }

    @Override // j5a
    public final void h(float f) {
    }

    @Override // gb6
    public final void l(boolean z) {
    }

    @Override // gb6
    public final void u() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void j(int i, Drawable drawable) {
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
