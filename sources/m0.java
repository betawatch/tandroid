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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements md, kw7, k8, xz2, ac9, bv7, cv7, ua6, a4a, p32, hr5, zhc, oj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((ky) obj, (byte) 8));
                duration.start();
                break;
            default:
                af0 af0Var = (af0) obj;
                if (z && !z2) {
                    af0Var.a();
                    break;
                }
                break;
        }
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // ua6
    public final void K() {
        wm wmVar = (wm) this.b;
        wmVar.b();
        wmVar.e();
    }

    @Override // zhc
    public final void a(int i, ArrayList arrayList) {
        ol.e3(new w30((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override // bv7
    public final void b(int i) {
        ee eeVar = (ee) this.b;
        if (i == 0) {
            eeVar.run();
        }
    }

    @Override // p32
    public final void c(boolean z) {
        m mVar = (m) this.b;
        ex exVar = mVar.M.L;
        if (exVar != null) {
            mVar.h = true;
            exVar.a(true);
        }
    }

    @Override // cv7
    public final void e(ev7 ev7Var, int i) {
        zi ziVar = (zi) this.b;
        try {
            if (i == 0) {
                ziVar.setText(of6.M0(2131751391, null));
            } else {
                ziVar.setText(of6.M0(2131745255, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    @Override // a4a
    public final void g(float f) {
        nu nuVar = (nu) this.b;
        s87 s87Var = nuVar.N;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
        MediaController.y().j0(nuVar.N, f);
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
    @Override // ac9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        jb jbVar = (jb) this.b;
        bec G = jbVar.O1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!of6.a0 ? f > ol.M(60.0f) : f < view.getMeasuredWidth() - ol.M(60.0f)) {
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
                        zl6 zl6Var = jbVar.R1;
                        if (zl6Var == null) {
                            zl6Var = new zl6();
                            jbVar.R1 = zl6Var;
                        }
                        zl6Var.b();
                        if (ii2Var.b() && (arrayList = jbVar.Q1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = uh3.n(((TLRPC.ChannelParticipant) obj).peer);
                                jbVar.R1.k(n, yg7.s1(jbVar.a).X1(Long.valueOf(n)));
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
                    TLRPC.User X1 = yg7.s1(jbVar.a).X1(Long.valueOf(n2));
                    zl6 zl6Var2 = jbVar.R1;
                    if (zl6Var2 == null) {
                        zl6Var2 = new zl6();
                        jbVar.R1 = zl6Var2;
                    }
                    boolean d = zl6Var2.d(n2);
                    zl6 zl6Var3 = jbVar.R1;
                    if (d) {
                        zl6Var3.l(n2);
                        ii2Var2.c(false, true);
                    } else {
                        zl6Var3.k(n2, X1);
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

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override // xz2
    public final void k(long j) {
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

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new pc(b2), new p((Object) s0Var, (Object) g, (Object) pdVar, (byte) 2));
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((uz) obj).run();
                break;
            case 6:
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().o1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                pd pdVar2 = new pd(3, null, ccVar.getParentActivity());
                pdVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, pdVar2, b2));
                break;
            case 7:
                ((pb) obj).run();
                break;
            case 8:
                pd pdVar3 = (pd) obj;
                DialogInterface.OnCancelListener onCancelListener = pdVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(pdVar3);
                }
                pdVar3.dismiss();
                break;
            case 10:
                ((vt) obj).run();
                break;
            case 11:
                ((af) obj).run();
                break;
            case 12:
                ((bf) obj).run();
                break;
            case 13:
                ((fg3) obj).run();
                break;
            case 14:
                ((s72) obj).run();
                pdVar.dismiss();
                break;
            case 16:
                ((hg2) obj).run();
                break;
            case 17:
                ((qd7) obj).run();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // kw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d9d p0(View view, d9d d9dVar) {
        int i;
        int i2;
        p1 p1Var;
        boolean z;
        WindowInsets g;
        gd gdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                eu5 I0 = ol.I0(d9dVar, false);
                eu5 I02 = ol.I0(d9dVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = d9dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i3), d9dVar);
                }
                break;
            case 22:
                wy wyVar = (wy) obj;
                oy oyVar = wyVar.H;
                vy vyVar = wyVar.T;
                boolean i4 = wyVar.i(d9dVar);
                eu5 I03 = ol.I0(d9dVar, false);
                a9d a9dVar = d9dVar.a;
                int i5 = a9dVar.g(2).d;
                int i6 = i4 ? a9dVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = d9dVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = uy.d(g);
                    i2 = uy.e(g);
                    i = d;
                }
                int i8 = I03.a;
                int i9 = I03.b;
                int i10 = I03.c;
                int i11 = I03.d;
                vy vyVar2 = new vy(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = vyVar.a;
                int i15 = vyVar.g;
                boolean z3 = true == z2 && i8 == vyVar.b && i9 == vyVar.c && i10 == vyVar.d && i11 == vyVar.e && i5 == vyVar.f && i14 == vyVar.h && i13 == vyVar.i && i12 == i15;
                wyVar.f0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = wyVar.b0;
                    if (i16 < 0 || i12 != i16) {
                        wyVar.f();
                        wyVar.w(i12 > i15, false);
                    } else {
                        wyVar.f();
                        wyVar.f0 = true;
                    }
                }
                if (!z3) {
                    wyVar.T = vyVar2;
                    wyVar.G = i12 > ol.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    oyVar.j(d9dVar);
                } else {
                    oyVar.k(d9dVar, false);
                }
                if (!z3) {
                    wyVar.b.requestLayout();
                    f22 f22Var = wyVar.d;
                    if (f22Var != null) {
                        f22Var.requestLayout();
                    }
                    w22 w22Var = (w22) wyVar;
                    boolean z4 = w22Var.l1;
                    int i17 = i12 - i11;
                    if (i17 > ol.M(50.0f)) {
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
                    ara araVar = w22Var.h2;
                    if (araVar != null) {
                        araVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = w22Var.g2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    gm0 gm0Var = w22Var.J1;
                    if (gm0Var != null) {
                        vy vyVar3 = w22Var.T;
                        gm0Var.u(ol.M(29.0f), ol.M(29.0f), vyVar3.i, vyVar3.h, true);
                    }
                    if (!z2 && (p1Var = wyVar.O) == null && wyVar.P) {
                        wyVar.P = false;
                        if (p1Var != null) {
                            ol.r(p1Var);
                        }
                        wyVar.Q = 2;
                        p1 p1Var2 = new p1(wyVar, (byte) 3);
                        wyVar.O = p1Var2;
                        ol.e3(p1Var2, 150L);
                    }
                }
                break;
            default:
                pk4 pk4Var = (pk4) obj;
                pk4Var.getClass();
                eu5 I04 = ol.I0(d9dVar, false);
                qc0 qc0Var = (qc0) pk4Var.d;
                if (qc0Var == view && (gdVar = qc0Var.b) != null) {
                    gdVar.setPadding(I04.a, I04.b, I04.c, I04.d);
                }
                break;
        }
        return d9d.b;
    }

    @Override // ua6
    public final boolean q() {
        return false;
    }

    @Override // ua6
    public final boolean r(float f) {
        return false;
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        ((w70) this.b).N(i * 60, i == 0 ? 71 : 70);
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    @Override // ua6
    public final void d() {
    }

    @Override // a4a
    public final void i(float f) {
    }

    @Override // ua6
    public final void l(boolean z) {
    }

    @Override // ua6
    public final void u() {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void m(int i, Drawable drawable) {
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }
}
