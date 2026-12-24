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
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_aicompose_deleteTone;
import org.telegram.tlgen.TLMethod_bots_updateStarRefProgram;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.m;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements we, x78, m8, y23, jo9, iyc, sc, e68, f68, dk6, yga, s52, b06, txc, cl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // x78
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rqd A1(View view, rqd rqdVar) {
        int i;
        int i2;
        o1 o1Var;
        boolean z;
        WindowInsets g;
        me meVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.z1;
                b36 J0 = cn.J0(rqdVar, false);
                b36 J02 = cn.J0(rqdVar, true);
                actionBarLayout.x1 = J0;
                actionBarLayout.y1 = J02;
                actionBarLayout.w1 = rqdVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.n(actionBarLayout.getChildAt(i3), rqdVar);
                }
                break;
            case 10:
                b36 J03 = cn.J0(rqdVar, true);
                ((ze) obj).l.setPadding(J03.a, J03.b, J03.c, J03.d);
                break;
            case 24:
                o00 o00Var = (o00) obj;
                f00 f00Var = o00Var.K;
                n00 n00Var = o00Var.W;
                boolean i4 = o00Var.i(rqdVar);
                b36 J04 = cn.J0(rqdVar, false);
                oqd oqdVar = rqdVar.a;
                int i5 = oqdVar.g(2).d;
                int i6 = i4 ? oqdVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = rqdVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = m00.d(g);
                    i2 = m00.e(g);
                    i = d;
                }
                int i8 = J04.a;
                int i9 = J04.b;
                int i10 = J04.c;
                int i11 = J04.d;
                n00 n00Var2 = new n00(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = n00Var.a;
                int i15 = n00Var.g;
                boolean z3 = true == z2 && i8 == n00Var.b && i9 == n00Var.c && i10 == n00Var.d && i11 == n00Var.e && i5 == n00Var.f && i14 == n00Var.h && i13 == n00Var.i && i12 == i15;
                o00Var.i0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = o00Var.e0;
                    if (i16 < 0 || i12 != i16) {
                        o00Var.f();
                        o00Var.x(i12 > i15, false);
                    } else {
                        o00Var.f();
                        o00Var.i0 = true;
                    }
                }
                if (!z3) {
                    o00Var.W = n00Var2;
                    o00Var.J = i12 > cn.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    f00Var.j(rqdVar);
                } else {
                    f00Var.k(rqdVar, false);
                }
                if (!z3) {
                    o00Var.b.requestLayout();
                    j42 j42Var = o00Var.d;
                    if (j42Var != null) {
                        j42Var.requestLayout();
                    }
                    a52 a52Var = (a52) o00Var;
                    boolean z4 = a52Var.o1;
                    int i17 = i12 - i11;
                    if (i17 > cn.M(50.0f)) {
                        if (a52Var.o()) {
                            a52Var.F3 = i17;
                        } else {
                            a52Var.E3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (a52Var.i0 && (r5 = a52Var.K1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        a52Var.y3 = z;
                        if (i12 > 0) {
                            a52Var.t3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = a52Var.J1;
                            w42 w42Var = a52Var.r3;
                            if (w42Var.d != 0) {
                                w42Var.d = 0;
                                j42 j42Var2 = a52Var.d;
                                if (j42Var2 != null) {
                                    j42Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((u52) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        a52Var.s0(a52Var.q0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        x32 x32Var = a52Var.Q1;
                        if (x32Var != null) {
                            x32Var.s(i12 > 0);
                        }
                        a42 a42Var = a52Var.b2;
                        if (a42Var != null) {
                            a42Var.s(i12 > 0);
                        }
                    }
                    v4b v4bVar = a52Var.k2;
                    if (v4bVar != null) {
                        v4bVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = a52Var.j2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    io0 io0Var = a52Var.M1;
                    if (io0Var != null) {
                        n00 n00Var3 = a52Var.W;
                        io0Var.u(cn.M(29.0f), cn.M(29.0f), n00Var3.i, n00Var3.h, true);
                    }
                    if (!z2 && (o1Var = o00Var.R) == null && o00Var.S) {
                        o00Var.S = false;
                        if (o1Var != null) {
                            cn.r(o1Var);
                        }
                        o00Var.T = 2;
                        o1 o1Var2 = new o1(o00Var, (byte) 3);
                        o00Var.R = o1Var2;
                        cn.h3(o1Var2, 150L);
                    }
                }
                break;
            default:
                vq4 vq4Var = (vq4) obj;
                vq4Var.getClass();
                b36 J05 = cn.J0(rqdVar, false);
                ne0 ne0Var = (ne0) vq4Var.d;
                if (ne0Var == view && (meVar = ne0Var.b) != null) {
                    meVar.setPadding(J05.a, J05.b, J05.c, J05.d);
                }
                break;
        }
        return rqd.b;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ((t90) this.b).f(i * 60, i == 0 ? 71 : 70);
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // dk6
    public final void I() {
        lo loVar = (lo) this.b;
        loVar.b();
        loVar.f();
    }

    @Override // yga
    public final void Z(float f) {
        aw awVar = (aw) this.b;
        fi7 fi7Var = awVar.Q;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
        MediaController.x().f0(awVar.Q, f);
    }

    @Override // txc
    public final void a(int i, ArrayList arrayList) {
        cn.h3(new a30((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override // e68
    public final void b(int i) {
        uf ufVar = (uf) this.b;
        if (i == 0) {
            ufVar.run();
        }
    }

    @Override // s52
    public final void d(boolean z) {
        m mVar = (m) this.b;
        sy syVar = mVar.P.O;
        if (syVar != null) {
            mVar.h = true;
            syVar.a(true);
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
    @Override // jo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        htc G = mbVar.R1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!xo6.a0 ? f > cn.M(60.0f) : f < view.getMeasuredWidth() - cn.M(60.0f)) {
                z = true;
                jl2 jl2Var = (jl2) view;
                if (!z) {
                    jl2Var.c(!jl2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.S1;
                            boolean b = jl2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (mbVar.V1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.S1;
                                boolean b2 = jl2Var.b();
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
                        boolean b3 = jl2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.S1;
                        boolean b4 = jl2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.S1;
                        boolean b5 = jl2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        mbVar.S1.leave = jl2Var.b();
                        break;
                    case 7:
                        mbVar.S1.edit_rank = jl2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.S1;
                            boolean b6 = jl2Var.b();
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
                        boolean b7 = jl2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        mbVar.S1.invites = jl2Var.b();
                        break;
                    case 11:
                        mbVar.S1.group_call = jl2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = mbVar.S1;
                            boolean b8 = jl2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            mbVar.Z1 = !mbVar.Z1;
                            break;
                        }
                    case 13:
                        mbVar.S1.delete = jl2Var.b();
                        break;
                    case 14:
                        mbVar.S1.edit = jl2Var.b();
                        break;
                    case 15:
                        mbVar.S1.pinned = jl2Var.b();
                        break;
                    case 16:
                        mv6 mv6Var = mbVar.U1;
                        if (mv6Var == null) {
                            mv6Var = new mv6();
                            mbVar.U1 = mv6Var;
                        }
                        mv6Var.b();
                        if (jl2Var.b() && (arrayList = mbVar.T1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = km3.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.U1.k(n, pq7.v1(mbVar.a).a2(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.R1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    jl2 jl2Var2 = (jl2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.T1.size()) {
                        return;
                    }
                    long n2 = km3.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i5)).peer);
                    TLRPC.User a2 = pq7.v1(mbVar.a).a2(Long.valueOf(n2));
                    mv6 mv6Var2 = mbVar.U1;
                    if (mv6Var2 == null) {
                        mv6Var2 = new mv6();
                        mbVar.U1 = mv6Var2;
                    }
                    boolean d = mv6Var2.d(n2);
                    mv6 mv6Var3 = mbVar.U1;
                    if (d) {
                        mv6Var3.l(n2);
                        jl2Var2.c(false, true);
                    } else {
                        mv6Var3.k(n2, a2);
                        jl2Var2.c(true, true);
                    }
                    mbVar.R1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        jl2 jl2Var3 = (jl2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.R1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // f68
    public final void g(h68 h68Var, int i) {
        nk nkVar = (nk) this.b;
        try {
            if (i == 0) {
                nkVar.setText(xo6.M0(2131751357, null));
            } else {
                nkVar.setText(xo6.M0(2131745093, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // dk6
    public final boolean j() {
        return false;
    }

    @Override // dk6
    public final boolean k(float f) {
        return false;
    }

    @Override // y23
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

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nc ncVar = (nc) this.b;
        htc htcVar = (htc) obj;
        if (ncVar.k2) {
            return;
        }
        byte b = 1;
        if (htcVar.d == 1) {
            Object obj3 = htcVar.H;
            if (obj3 instanceof TL_agent.agentProvider) {
                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) obj3;
                ncVar.j2 = agentprovider;
                ncVar.f2.setText("");
                ncVar.Y0(false);
                ncVar.i2.i(xo6.a0(null, null, 2131754282, agentprovider.title), false, true);
                ncVar.Z0();
                ncVar.a2.j3.O(false);
                ncVar.Y1.b(1, true);
                cn.h3(new jc(ncVar, b), 250L);
            }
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

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        b00 b00Var = (b00) this.b;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0(b00Var, (byte) 10));
        duration.start();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                l31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_aicompose_deleteTone tLMethod_aicompose_deleteTone = new TLMethod_aicompose_deleteTone();
                tLMethod_aicompose_deleteTone.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(tLMethod_aicompose_deleteTone, new oc(b2), new o((Object) r0Var, (Object) h, (Object) efVar, (byte) 2));
                break;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                TLMethod_bots_updateStarRefProgram tLMethod_bots_updateStarRefProgram = new TLMethod_bots_updateStarRefProgram();
                tLMethod_bots_updateStarRefProgram.bot = fcVar.getMessagesController().r1(fcVar.V);
                tLMethod_bots_updateStarRefProgram.commission_permille = 0;
                ef efVar2 = new ef(3, null, fcVar.getParentActivity());
                efVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod_bots_updateStarRefProgram, new tb(fcVar, efVar2, b2));
                break;
            case 7:
                ((sb) obj).run();
                break;
            case 12:
                ((jv) obj).run();
                break;
            case 13:
                ((pg) obj).run();
                break;
            case 14:
                ((qg) obj).run();
                break;
            case 15:
                ((uk3) obj).run();
                break;
            case 16:
                ((y92) obj).run();
                efVar.dismiss();
                break;
            case 18:
                ((fj2) obj).run();
                break;
            case 19:
                ((om7) obj).run();
                break;
            default:
                ((m10) obj).run();
                break;
        }
    }

    @Override // dk6
    public final void c() {
    }

    @Override // dk6
    public final void o() {
    }

    @Override // yga
    public final void H0(float f) {
    }

    @Override // dk6
    public final void i(boolean z) {
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
