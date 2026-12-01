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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements ed, uv7, k8, ez2, ib9, lu7, mu7, ba6, k3a, c32, oq5, chc, gj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // ba6
    public final void F() {
        om omVar = (om) this.b;
        omVar.b();
        omVar.e();
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // chc
    public final void a(int i, ArrayList arrayList) {
        gl.e3(new j30((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override // lu7
    public final void b(int i) {
        wd wdVar = (wd) this.b;
        if (i == 0) {
            wdVar.run();
        }
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((wx) obj, (byte) 8));
                duration.start();
                break;
            default:
                ne0 ne0Var = (ne0) obj;
                if (z && !z2) {
                    ne0Var.a();
                    break;
                }
                break;
        }
    }

    @Override // c32
    public final void c(boolean z) {
        m mVar = (m) this.b;
        rw rwVar = mVar.M.L;
        if (rwVar != null) {
            mVar.h = true;
            rwVar.a(true);
        }
    }

    @Override // mu7
    public final void e(ou7 ou7Var, int i) {
        ri riVar = (ri) this.b;
        try {
            if (i == 0) {
                riVar.setText(ve6.M0(2131751391, null));
            } else {
                riVar.setText(ve6.M0(2131745260, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // k3a
    public final void g(float f) {
        au auVar = (au) this.b;
        a87 a87Var = auVar.N;
        if (a87Var == null) {
            return;
        }
        a87Var.b0 = f;
        MediaController.z().k0(auVar.N, f);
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
    @Override // ib9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        ib ibVar = (ib) this.b;
        fdc G = ibVar.O1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!ve6.a0 ? f > gl.M(60.0f) : f < view.getMeasuredWidth() - gl.M(60.0f)) {
                z = true;
                vh2 vh2Var = (vh2) view;
                if (!z) {
                    vh2Var.c(!vh2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = ibVar.P1;
                            boolean b = vh2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (ibVar.S1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = ibVar.P1;
                                boolean b2 = vh2Var.b();
                                tL_channelAdminLogEventsFilter2.unban = b2;
                                tL_channelAdminLogEventsFilter2.unkick = b2;
                                tL_channelAdminLogEventsFilter2.ban = b2;
                                tL_channelAdminLogEventsFilter2.kick = b2;
                                break;
                            }
                        } else {
                            ibVar.U1 = !ibVar.U1;
                            break;
                        }
                        break;
                    case 3:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = ibVar.P1;
                        boolean b3 = vh2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = ibVar.P1;
                        boolean b4 = vh2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = ibVar.P1;
                        boolean b5 = vh2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        ibVar.P1.leave = vh2Var.b();
                        break;
                    case 7:
                        ibVar.P1.edit_rank = vh2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = ibVar.P1;
                            boolean b6 = vh2Var.b();
                            tL_channelAdminLogEventsFilter6.group_call = b6;
                            tL_channelAdminLogEventsFilter6.invites = b6;
                            tL_channelAdminLogEventsFilter6.settings = b6;
                            tL_channelAdminLogEventsFilter6.info = b6;
                            break;
                        } else {
                            ibVar.V1 = !ibVar.V1;
                            break;
                        }
                    case 9:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = ibVar.P1;
                        boolean b7 = vh2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        ibVar.P1.invites = vh2Var.b();
                        break;
                    case 11:
                        ibVar.P1.group_call = vh2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = ibVar.P1;
                            boolean b8 = vh2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            ibVar.W1 = !ibVar.W1;
                            break;
                        }
                    case 13:
                        ibVar.P1.delete = vh2Var.b();
                        break;
                    case 14:
                        ibVar.P1.edit = vh2Var.b();
                        break;
                    case 15:
                        ibVar.P1.pinned = vh2Var.b();
                        break;
                    case 16:
                        gl6 gl6Var = ibVar.R1;
                        if (gl6Var == null) {
                            gl6Var = new gl6();
                            ibVar.R1 = gl6Var;
                        }
                        gl6Var.b();
                        if (vh2Var.b() && (arrayList = ibVar.Q1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = bh3.n(((TLRPC.ChannelParticipant) obj).peer);
                                ibVar.R1.k(n, fg7.s1(ibVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                ibVar.O1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    vh2 vh2Var2 = (vh2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= ibVar.Q1.size()) {
                        return;
                    }
                    long n2 = bh3.n(((TLRPC.ChannelParticipant) ibVar.Q1.get(i5)).peer);
                    TLRPC.User X1 = fg7.s1(ibVar.a).X1(Long.valueOf(n2));
                    gl6 gl6Var2 = ibVar.R1;
                    if (gl6Var2 == null) {
                        gl6Var2 = new gl6();
                        ibVar.R1 = gl6Var2;
                    }
                    boolean d = gl6Var2.d(n2);
                    gl6 gl6Var3 = ibVar.R1;
                    if (d) {
                        gl6Var3.l(n2);
                        vh2Var2.c(false, true);
                    } else {
                        gl6Var3.k(n2, X1);
                        vh2Var2.c(true, true);
                    }
                    ibVar.O1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        vh2 vh2Var3 = (vh2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        ibVar.O1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // ez2
    public final void m(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((i9) obj).a(j, true);
                break;
            default:
                ((k9) obj).b(j);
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

    @Override // ba6
    public final boolean p() {
        return false;
    }

    @Override // ba6
    public final boolean q(float f) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e8d q0(View view, e8d e8dVar) {
        int i;
        int i2;
        p1 p1Var;
        boolean z;
        WindowInsets g;
        yc ycVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                lt5 I0 = gl.I0(e8dVar, false);
                lt5 I02 = gl.I0(e8dVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = e8dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), e8dVar);
                }
                break;
            case 22:
                jy jyVar = (jy) obj;
                ay ayVar = jyVar.H;
                iy iyVar = jyVar.T;
                boolean i4 = jyVar.i(e8dVar);
                lt5 I03 = gl.I0(e8dVar, false);
                b8d b8dVar = e8dVar.a;
                int i5 = b8dVar.g(2).d;
                int i6 = i4 ? b8dVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = e8dVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = hy.d(g);
                    i2 = hy.e(g);
                    i = d;
                }
                int i8 = I03.a;
                int i9 = I03.b;
                int i10 = I03.c;
                int i11 = I03.d;
                iy iyVar2 = new iy(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = iyVar.a;
                int i15 = iyVar.g;
                boolean z3 = true == z2 && i8 == iyVar.b && i9 == iyVar.c && i10 == iyVar.d && i11 == iyVar.e && i5 == iyVar.f && i14 == iyVar.h && i13 == iyVar.i && i12 == i15;
                jyVar.f0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = jyVar.b0;
                    if (i16 < 0 || i12 != i16) {
                        jyVar.f();
                        jyVar.x(i12 > i15, false);
                    } else {
                        jyVar.f();
                        jyVar.f0 = true;
                    }
                }
                if (!z3) {
                    jyVar.T = iyVar2;
                    jyVar.G = i12 > gl.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    ayVar.j(e8dVar);
                } else {
                    ayVar.k(e8dVar, false);
                }
                if (!z3) {
                    jyVar.b.requestLayout();
                    s12 s12Var = jyVar.d;
                    if (s12Var != null) {
                        s12Var.requestLayout();
                    }
                    j22 j22Var = (j22) jyVar;
                    boolean z4 = j22Var.l1;
                    int i17 = i12 - i11;
                    if (i17 > gl.M(50.0f)) {
                        if (j22Var.o()) {
                            j22Var.C3 = i17;
                        } else {
                            j22Var.B3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (j22Var.f0 && (r5 = j22Var.H1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        j22Var.v3 = z;
                        if (i12 > 0) {
                            j22Var.q3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = j22Var.G1;
                            f22 f22Var = j22Var.o3;
                            if (f22Var.d != 0) {
                                f22Var.d = 0;
                                s12 s12Var2 = j22Var.d;
                                if (s12Var2 != null) {
                                    s12Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((e32) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        j22Var.t0(j22Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        g12 g12Var = j22Var.N1;
                        if (g12Var != null) {
                            g12Var.s(i12 > 0);
                        }
                        j12 j12Var = j22Var.Y1;
                        if (j12Var != null) {
                            j12Var.s(i12 > 0);
                        }
                    }
                    kqa kqaVar = j22Var.h2;
                    if (kqaVar != null) {
                        kqaVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = j22Var.g2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    ul0 ul0Var = j22Var.J1;
                    if (ul0Var != null) {
                        iy iyVar3 = j22Var.T;
                        ul0Var.u(gl.M(29.0f), gl.M(29.0f), iyVar3.i, iyVar3.h, true);
                    }
                    if (!z2 && (p1Var = jyVar.O) == null && jyVar.P) {
                        jyVar.P = false;
                        if (p1Var != null) {
                            gl.r(p1Var);
                        }
                        jyVar.Q = 2;
                        p1 p1Var2 = new p1(jyVar, (byte) 3);
                        jyVar.O = p1Var2;
                        gl.e3(p1Var2, 150L);
                    }
                }
                break;
            default:
                wj4 wj4Var = (wj4) obj;
                wj4Var.getClass();
                lt5 I04 = gl.I0(e8dVar, false);
                dc0 dc0Var = (dc0) wj4Var.d;
                if (dc0Var == view && (ycVar = dc0Var.b) != null) {
                    ycVar.setPadding(I04.a, I04.b, I04.c, I04.d);
                }
                break;
        }
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new hc(b2), new p((Object) s0Var, (Object) g, (Object) hdVar, (byte) 2));
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((hz) obj).run();
                break;
            case 6:
                bc bcVar = (bc) obj;
                bcVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = bcVar.getMessagesController().o1(bcVar.S);
                updatestarrefprogram.commission_permille = 0;
                hd hdVar2 = new hd(3, null, bcVar.getParentActivity());
                hdVar2.q(150L);
                bcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new pb(bcVar, hdVar2, b2));
                break;
            case 7:
                ((ob) obj).run();
                break;
            case 8:
                hd hdVar3 = (hd) obj;
                DialogInterface.OnCancelListener onCancelListener = hdVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(hdVar3);
                }
                hdVar3.dismiss();
                break;
            case 10:
                ((ht) obj).run();
                break;
            case 11:
                ((se) obj).run();
                break;
            case 12:
                ((te) obj).run();
                break;
            case 13:
                ((mf3) obj).run();
                break;
            case 14:
                ((f72) obj).run();
                hdVar.dismiss();
                break;
            case 16:
                ((uf2) obj).run();
                break;
            case 17:
                ((yc7) obj).run();
                break;
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ((j70) this.b).E(i * 60, i == 0 ? 71 : 70);
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    @Override // ba6
    public final void d() {
    }

    @Override // k3a
    public final void i(float f) {
    }

    @Override // ba6
    public final void l(boolean z) {
    }

    @Override // ba6
    public final void t() {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void j(int i, Drawable drawable) {
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
