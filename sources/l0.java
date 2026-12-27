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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements ve, v68, m8, p23, en9, cge, sc, l58, m58, vj6, sfa, k52, rz5, nfe, bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vj6
    public final void A() {
        jo joVar = (jo) this.b;
        joVar.b();
        joVar.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // v68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h8f C1(View view, h8f h8fVar) {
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
                r26 J0 = an.J0(h8fVar, false);
                r26 J02 = an.J0(h8fVar, true);
                actionBarLayout.x1 = J0;
                actionBarLayout.y1 = J02;
                actionBarLayout.w1 = h8fVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.n(actionBarLayout.getChildAt(i3), h8fVar);
                }
                break;
            case 10:
                r26 J03 = an.J0(h8fVar, true);
                ((ye) obj).l.setPadding(J03.a, J03.b, J03.c, J03.d);
                break;
            case 24:
                m00 m00Var = (m00) obj;
                d00 d00Var = m00Var.K;
                l00 l00Var = m00Var.W;
                boolean i4 = m00Var.i(h8fVar);
                r26 J04 = an.J0(h8fVar, false);
                e8f e8fVar = h8fVar.a;
                int i5 = e8fVar.g(2).d;
                int i6 = i4 ? e8fVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = h8fVar.g()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    int d = k00.d(g);
                    i2 = k00.e(g);
                    i = d;
                }
                int i8 = J04.a;
                int i9 = J04.b;
                int i10 = J04.c;
                int i11 = J04.d;
                l00 l00Var2 = new l00(i8, i9, i10, i11, i5, i6, i, i2, true);
                int i12 = i6;
                int i13 = i2;
                int i14 = i;
                boolean z2 = l00Var.a;
                int i15 = l00Var.g;
                boolean z3 = true == z2 && i8 == l00Var.b && i9 == l00Var.c && i10 == l00Var.d && i11 == l00Var.e && i5 == l00Var.f && i14 == l00Var.h && i13 == l00Var.i && i12 == i15;
                m00Var.i0 = false;
                if (i7 < 30 && z2 && i15 != i12) {
                    int i16 = m00Var.e0;
                    if (i16 < 0 || i12 != i16) {
                        m00Var.f();
                        m00Var.w(i12 > i15, false);
                    } else {
                        m00Var.f();
                        m00Var.i0 = true;
                    }
                }
                if (!z3) {
                    m00Var.W = l00Var2;
                    m00Var.J = i12 > an.M(20.0f);
                }
                if (i7 >= 30 || !z2 || i15 == i12) {
                    d00Var.j(h8fVar);
                } else {
                    d00Var.k(h8fVar, false);
                }
                if (!z3) {
                    m00Var.b.requestLayout();
                    b42 b42Var = m00Var.d;
                    if (b42Var != null) {
                        b42Var.requestLayout();
                    }
                    s42 s42Var = (s42) m00Var;
                    boolean z4 = s42Var.o1;
                    int i17 = i12 - i11;
                    if (i17 > an.M(50.0f)) {
                        if (s42Var.o()) {
                            s42Var.F3 = i17;
                        } else {
                            s42Var.E3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (s42Var.i0 && (r5 = s42Var.K1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        s42Var.y3 = z;
                        if (i12 > 0) {
                            s42Var.t3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = s42Var.J1;
                            o42 o42Var = s42Var.r3;
                            if (o42Var.d != 0) {
                                o42Var.d = 0;
                                b42 b42Var2 = s42Var.d;
                                if (b42Var2 != null) {
                                    b42Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((m52) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        s42Var.t0(s42Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        p32 p32Var = s42Var.Q1;
                        if (p32Var != null) {
                            p32Var.s(i12 > 0);
                        }
                        s32 s32Var = s42Var.b2;
                        if (s32Var != null) {
                            s32Var.s(i12 > 0);
                        }
                    }
                    o3b o3bVar = s42Var.k2;
                    if (o3bVar != null) {
                        o3bVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = s42Var.j2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    eo0 eo0Var = s42Var.M1;
                    if (eo0Var != null) {
                        l00 l00Var3 = s42Var.W;
                        eo0Var.u(an.M(29.0f), an.M(29.0f), l00Var3.i, l00Var3.h, true);
                    }
                    if (!z2 && (o1Var = m00Var.R) == null && m00Var.S) {
                        m00Var.S = false;
                        if (o1Var != null) {
                            an.r(o1Var);
                        }
                        m00Var.T = 2;
                        o1 o1Var2 = new o1(m00Var, (byte) 3);
                        m00Var.R = o1Var2;
                        an.i3(o1Var2, 150L);
                    }
                }
                break;
            default:
                lq4 lq4Var = (lq4) obj;
                lq4Var.getClass();
                r26 J05 = an.J0(h8fVar, false);
                le0 le0Var = (le0) lq4Var.d;
                if (le0Var == view && (meVar = le0Var.b) != null) {
                    meVar.setPadding(J05.a, J05.b, J05.c, J05.d);
                }
                break;
        }
        return h8f.b;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ((r90) this.b).o(i * 60, i == 0 ? 71 : 70);
    }

    @Override // sfa
    public final void X(float f) {
        yv yvVar = (yv) this.b;
        hh7 hh7Var = yvVar.Q;
        if (hh7Var == null) {
            return;
        }
        hh7Var.b0 = f;
        MediaController.x().f0(yvVar.Q, f);
    }

    @Override // l58
    public final void b(int i) {
        tf tfVar = (tf) this.b;
        if (i == 0) {
            tfVar.run();
        }
    }

    @Override // nfe
    public final void c(int i, ArrayList arrayList) {
        an.i3(new y20((o1) this.b, arrayList, (byte) 6), 100L);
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
    @Override // en9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        zae G = mbVar.R1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!oo6.a0 ? f > an.M(60.0f) : f < view.getMeasuredWidth() - an.M(60.0f)) {
                z = true;
                zk2 zk2Var = (zk2) view;
                if (!z) {
                    zk2Var.c(!zk2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            s0c s0cVar = mbVar.S1;
                            boolean b = zk2Var.b();
                            s0cVar.edit_rank = b;
                            s0cVar.leave = b;
                            s0cVar.join = b;
                            s0cVar.invite = b;
                            s0cVar.demote = b;
                            s0cVar.promote = b;
                            if (mbVar.V1) {
                                s0c s0cVar2 = mbVar.S1;
                                boolean b2 = zk2Var.b();
                                s0cVar2.unban = b2;
                                s0cVar2.unkick = b2;
                                s0cVar2.ban = b2;
                                s0cVar2.kick = b2;
                                break;
                            }
                        } else {
                            mbVar.X1 = !mbVar.X1;
                            break;
                        }
                        break;
                    case 3:
                        s0c s0cVar3 = mbVar.S1;
                        boolean b3 = zk2Var.b();
                        s0cVar3.demote = b3;
                        s0cVar3.promote = b3;
                        break;
                    case 4:
                        s0c s0cVar4 = mbVar.S1;
                        boolean b4 = zk2Var.b();
                        s0cVar4.unban = b4;
                        s0cVar4.unkick = b4;
                        s0cVar4.ban = b4;
                        s0cVar4.kick = b4;
                        break;
                    case 5:
                        s0c s0cVar5 = mbVar.S1;
                        boolean b5 = zk2Var.b();
                        s0cVar5.join = b5;
                        s0cVar5.invite = b5;
                        break;
                    case 6:
                        mbVar.S1.leave = zk2Var.b();
                        break;
                    case 7:
                        mbVar.S1.edit_rank = zk2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            s0c s0cVar6 = mbVar.S1;
                            boolean b6 = zk2Var.b();
                            s0cVar6.group_call = b6;
                            s0cVar6.invites = b6;
                            s0cVar6.settings = b6;
                            s0cVar6.info = b6;
                            break;
                        } else {
                            mbVar.Y1 = !mbVar.Y1;
                            break;
                        }
                    case 9:
                        s0c s0cVar7 = mbVar.S1;
                        boolean b7 = zk2Var.b();
                        s0cVar7.settings = b7;
                        s0cVar7.info = b7;
                        break;
                    case 10:
                        mbVar.S1.invites = zk2Var.b();
                        break;
                    case 11:
                        mbVar.S1.group_call = zk2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            s0c s0cVar8 = mbVar.S1;
                            boolean b8 = zk2Var.b();
                            s0cVar8.pinned = b8;
                            s0cVar8.edit = b8;
                            s0cVar8.delete = b8;
                            break;
                        } else {
                            mbVar.Z1 = !mbVar.Z1;
                            break;
                        }
                    case 13:
                        mbVar.S1.delete = zk2Var.b();
                        break;
                    case 14:
                        mbVar.S1.edit = zk2Var.b();
                        break;
                    case 15:
                        mbVar.S1.pinned = zk2Var.b();
                        break;
                    case 16:
                        dv6 dv6Var = mbVar.U1;
                        if (dv6Var == null) {
                            dv6Var = new dv6();
                            mbVar.U1 = dv6Var;
                        }
                        dv6Var.b();
                        if (zk2Var.b() && (arrayList = mbVar.T1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = cm3.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.U1.k(n, wp7.w1(mbVar.a).b2(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.R1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    zk2 zk2Var2 = (zk2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.T1.size()) {
                        return;
                    }
                    long n2 = cm3.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i5)).peer);
                    TLRPC.User b22 = wp7.w1(mbVar.a).b2(Long.valueOf(n2));
                    dv6 dv6Var2 = mbVar.U1;
                    if (dv6Var2 == null) {
                        dv6Var2 = new dv6();
                        mbVar.U1 = dv6Var2;
                    }
                    boolean d = dv6Var2.d(n2);
                    dv6 dv6Var3 = mbVar.U1;
                    if (d) {
                        dv6Var3.l(n2);
                        zk2Var2.c(false, true);
                    } else {
                        dv6Var3.k(n2, b22);
                        zk2Var2.c(true, true);
                    }
                    mbVar.R1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        zk2 zk2Var3 = (zk2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.R1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // k52
    public final void e(boolean z) {
        m mVar = (m) this.b;
        qy qyVar = mVar.P.O;
        if (qyVar != null) {
            mVar.h = true;
            qyVar.a(true);
        }
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        mk mkVar = (mk) this.b;
        try {
            if (i == 0) {
                mkVar.setText(oo6.M0(2131751357, null));
            } else {
                mkVar.setText(oo6.M0(2131745096, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // vj6
    public final boolean h() {
        return false;
    }

    @Override // vj6
    public final boolean i(float f) {
        return false;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nc ncVar = (nc) this.b;
        zae zaeVar = (zae) obj;
        if (ncVar.k2) {
            return;
        }
        byte b = 1;
        if (zaeVar.d == 1) {
            Object obj3 = zaeVar.H;
            if (obj3 instanceof TL_agent.agentProvider) {
                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) obj3;
                ncVar.j2 = agentprovider;
                ncVar.f2.setText("");
                ncVar.Y0(false);
                ncVar.i2.i(oo6.a0(null, null, 2131754282, agentprovider.title), false, true);
                ncVar.Z0();
                ncVar.a2.j3.O(false);
                ncVar.Y1.b(1, true);
                an.i3(new jc(ncVar, b), 250L);
            }
        }
    }

    @Override // p23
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

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                e31 h = dfVar.h(-1, true, true);
                h.d();
                quc qucVar = new quc();
                qucVar.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(qucVar, new oc(b2), new o((Object) r0Var, (Object) h, (Object) dfVar, (byte) 2));
                break;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                owc owcVar = new owc();
                owcVar.bot = fcVar.getMessagesController().s1(fcVar.V);
                owcVar.commission_permille = 0;
                df dfVar2 = new df(3, null, fcVar.getParentActivity());
                dfVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(owcVar, new tb(fcVar, dfVar2, b2));
                break;
            case 7:
                ((sb) obj).run();
                break;
            case 12:
                ((hv) obj).run();
                break;
            case 13:
                ((og) obj).run();
                break;
            case 14:
                ((pg) obj).run();
                break;
            case 15:
                ((lk3) obj).run();
                break;
            case 16:
                ((q92) obj).run();
                dfVar.dismiss();
                break;
            case 18:
                ((vi2) obj).run();
                break;
            case 19:
                ((ol7) obj).run();
                break;
            default:
                ((k10) obj).run();
                break;
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        zz zzVar = (zz) this.b;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0(zzVar, (byte) 10));
        duration.start();
    }

    @Override // vj6
    public final void a() {
    }

    @Override // vj6
    public final void k() {
    }

    @Override // sfa
    public final void G0(float f) {
    }

    @Override // vj6
    public final void g(boolean z) {
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
