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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements ve, s78, m8, q23, do9, ohe, sc, z58, a68, xj6, rga, l52, tz5, zge, bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xj6
    public final void A() {
        jo joVar = (jo) this.b;
        joVar.b();
        joVar.f();
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ((r90) this.b).o(i * 60, i == 0 ? 71 : 70);
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0138, code lost:
    
        if (r5.getImeMode() != 1) goto L85;
     */
    @Override // s78
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w9f D1(View view, w9f w9fVar) {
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
                t26 J0 = an.J0(w9fVar, false);
                t26 J02 = an.J0(w9fVar, true);
                actionBarLayout.x1 = J0;
                actionBarLayout.y1 = J02;
                actionBarLayout.w1 = w9fVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    actionBarLayout.n(actionBarLayout.getChildAt(i3), w9fVar);
                }
                break;
            case 10:
                t26 J03 = an.J0(w9fVar, true);
                ((ye) obj).l.setPadding(J03.a, J03.b, J03.c, J03.d);
                break;
            case 24:
                m00 m00Var = (m00) obj;
                d00 d00Var = m00Var.K;
                l00 l00Var = m00Var.W;
                boolean i4 = m00Var.i(w9fVar);
                t26 J04 = an.J0(w9fVar, false);
                t9f t9fVar = w9fVar.a;
                int i5 = t9fVar.g(2).d;
                int i6 = i4 ? t9fVar.f(8).d : 0;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 31 || (g = w9fVar.g()) == null) {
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
                    d00Var.j(w9fVar);
                } else {
                    d00Var.k(w9fVar, false);
                }
                if (!z3) {
                    m00Var.b.requestLayout();
                    c42 c42Var = m00Var.d;
                    if (c42Var != null) {
                        c42Var.requestLayout();
                    }
                    t42 t42Var = (t42) m00Var;
                    boolean z4 = t42Var.o1;
                    int i17 = i12 - i11;
                    if (i17 > an.M(50.0f)) {
                        if (t42Var.o()) {
                            t42Var.F3 = i17;
                        } else {
                            t42Var.E3 = i17;
                        }
                    }
                    if (i15 != i12) {
                        if (t42Var.i0 && (r5 = t42Var.K1) != null) {
                            z = true;
                            break;
                        } else {
                            z = true;
                        }
                        t42Var.y3 = z;
                        if (i12 > 0) {
                            t42Var.t3 = false;
                        }
                        if (i12 < i15) {
                            LongSparseArray longSparseArray = t42Var.J1;
                            p42 p42Var = t42Var.r3;
                            if (p42Var.d != 0) {
                                p42Var.d = 0;
                                c42 c42Var2 = t42Var.d;
                                if (c42Var2 != null) {
                                    c42Var2.requestLayout();
                                }
                            }
                            for (int i18 = 0; i18 < longSparseArray.size(); i18++) {
                                ((n52) longSparseArray.valueAt(i18)).setMeasureOffsetY(0);
                            }
                        }
                        t42Var.t0(t42Var.r0());
                    }
                    if ((i15 > 0) != (i12 > 0)) {
                        q32 q32Var = t42Var.Q1;
                        if (q32Var != null) {
                            q32Var.s(i12 > 0);
                        }
                        t32 t32Var = t42Var.b2;
                        if (t32Var != null) {
                            t32Var.s(i12 > 0);
                        }
                    }
                    n4b n4bVar = t42Var.k2;
                    if (n4bVar != null) {
                        n4bVar.setStatusBarInset(z4 ? 0 : i9);
                    }
                    a aVar = t42Var.j2;
                    if (aVar != null) {
                        if (z4) {
                            i9 = 0;
                        }
                        aVar.setStatusBarInsetOverride(i9);
                    }
                    eo0 eo0Var = t42Var.M1;
                    if (eo0Var != null) {
                        l00 l00Var3 = t42Var.W;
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
                mq4 mq4Var = (mq4) obj;
                mq4Var.getClass();
                t26 J05 = an.J0(w9fVar, false);
                le0 le0Var = (le0) mq4Var.d;
                if (le0Var == view && (meVar = le0Var.b) != null) {
                    meVar.setPadding(J05.a, J05.b, J05.c, J05.d);
                }
                break;
        }
        return w9f.b;
    }

    @Override // rga
    public final void Y(float f) {
        yv yvVar = (yv) this.b;
        vh7 vh7Var = yvVar.Q;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(yvVar.Q, f);
    }

    @Override // z58
    public final void b(int i) {
        tf tfVar = (tf) this.b;
        if (i == 0) {
            tfVar.run();
        }
    }

    @Override // zge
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
    @Override // do9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        mb mbVar = (mb) this.b;
        lce G = mbVar.R1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!qo6.a0 ? f > an.M(60.0f) : f < view.getMeasuredWidth() - an.M(60.0f)) {
                z = true;
                al2 al2Var = (al2) view;
                if (!z) {
                    al2Var.c(!al2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            z1c z1cVar = mbVar.S1;
                            boolean b = al2Var.b();
                            z1cVar.edit_rank = b;
                            z1cVar.leave = b;
                            z1cVar.join = b;
                            z1cVar.invite = b;
                            z1cVar.demote = b;
                            z1cVar.promote = b;
                            if (mbVar.V1) {
                                z1c z1cVar2 = mbVar.S1;
                                boolean b2 = al2Var.b();
                                z1cVar2.unban = b2;
                                z1cVar2.unkick = b2;
                                z1cVar2.ban = b2;
                                z1cVar2.kick = b2;
                                break;
                            }
                        } else {
                            mbVar.X1 = !mbVar.X1;
                            break;
                        }
                        break;
                    case 3:
                        z1c z1cVar3 = mbVar.S1;
                        boolean b3 = al2Var.b();
                        z1cVar3.demote = b3;
                        z1cVar3.promote = b3;
                        break;
                    case 4:
                        z1c z1cVar4 = mbVar.S1;
                        boolean b4 = al2Var.b();
                        z1cVar4.unban = b4;
                        z1cVar4.unkick = b4;
                        z1cVar4.ban = b4;
                        z1cVar4.kick = b4;
                        break;
                    case 5:
                        z1c z1cVar5 = mbVar.S1;
                        boolean b5 = al2Var.b();
                        z1cVar5.join = b5;
                        z1cVar5.invite = b5;
                        break;
                    case 6:
                        mbVar.S1.leave = al2Var.b();
                        break;
                    case 7:
                        mbVar.S1.edit_rank = al2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            z1c z1cVar6 = mbVar.S1;
                            boolean b6 = al2Var.b();
                            z1cVar6.group_call = b6;
                            z1cVar6.invites = b6;
                            z1cVar6.settings = b6;
                            z1cVar6.info = b6;
                            break;
                        } else {
                            mbVar.Y1 = !mbVar.Y1;
                            break;
                        }
                    case 9:
                        z1c z1cVar7 = mbVar.S1;
                        boolean b7 = al2Var.b();
                        z1cVar7.settings = b7;
                        z1cVar7.info = b7;
                        break;
                    case 10:
                        mbVar.S1.invites = al2Var.b();
                        break;
                    case 11:
                        mbVar.S1.group_call = al2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            z1c z1cVar8 = mbVar.S1;
                            boolean b8 = al2Var.b();
                            z1cVar8.pinned = b8;
                            z1cVar8.edit = b8;
                            z1cVar8.delete = b8;
                            break;
                        } else {
                            mbVar.Z1 = !mbVar.Z1;
                            break;
                        }
                    case 13:
                        mbVar.S1.delete = al2Var.b();
                        break;
                    case 14:
                        mbVar.S1.edit = al2Var.b();
                        break;
                    case 15:
                        mbVar.S1.pinned = al2Var.b();
                        break;
                    case 16:
                        fv6 fv6Var = mbVar.U1;
                        if (fv6Var == null) {
                            fv6Var = new fv6();
                            mbVar.U1 = fv6Var;
                        }
                        fv6Var.b();
                        if (al2Var.b() && (arrayList = mbVar.T1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = dm3.n(((TLRPC.ChannelParticipant) obj).peer);
                                mbVar.U1.k(n, kq7.w1(mbVar.a).b2(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                mbVar.R1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    al2 al2Var2 = (al2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= mbVar.T1.size()) {
                        return;
                    }
                    long n2 = dm3.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i5)).peer);
                    TLRPC.User b22 = kq7.w1(mbVar.a).b2(Long.valueOf(n2));
                    fv6 fv6Var2 = mbVar.U1;
                    if (fv6Var2 == null) {
                        fv6Var2 = new fv6();
                        mbVar.U1 = fv6Var2;
                    }
                    boolean d = fv6Var2.d(n2);
                    fv6 fv6Var3 = mbVar.U1;
                    if (d) {
                        fv6Var3.l(n2);
                        al2Var2.c(false, true);
                    } else {
                        fv6Var3.k(n2, b22);
                        al2Var2.c(true, true);
                    }
                    mbVar.R1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        al2 al2Var3 = (al2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        mbVar.R1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // l52
    public final void e(boolean z) {
        m mVar = (m) this.b;
        qy qyVar = mVar.P.O;
        if (qyVar != null) {
            mVar.h = true;
            qyVar.a(true);
        }
    }

    @Override // a68
    public final void f(c68 c68Var, int i) {
        mk mkVar = (mk) this.b;
        try {
            if (i == 0) {
                mkVar.setText(qo6.M0(2131751357, null));
            } else {
                mkVar.setText(qo6.M0(2131745096, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // xj6
    public final boolean h() {
        return false;
    }

    @Override // xj6
    public final boolean i(float f) {
        return false;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nc ncVar = (nc) this.b;
        lce lceVar = (lce) obj;
        if (ncVar.k2) {
            return;
        }
        byte b = 1;
        if (lceVar.d == 1) {
            Object obj3 = lceVar.H;
            if (obj3 instanceof TL_agent.agentProvider) {
                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) obj3;
                ncVar.j2 = agentprovider;
                ncVar.f2.setText("");
                ncVar.Y0(false);
                ncVar.i2.i(qo6.a0(null, null, 2131754282, agentprovider.title), false, true);
                ncVar.Z0();
                ncVar.a2.j3.O(false);
                ncVar.Y1.b(1, true);
                an.i3(new jc(ncVar, b), 250L);
            }
        }
    }

    @Override // q23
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

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                f31 h = dfVar.h(-1, true, true);
                h.d();
                yvc yvcVar = new yvc();
                yvcVar.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(yvcVar, new oc(b2), new o((Object) r0Var, (Object) h, (Object) dfVar, (byte) 2));
                break;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                wxc wxcVar = new wxc();
                wxcVar.bot = fcVar.getMessagesController().s1(fcVar.V);
                wxcVar.commission_permille = 0;
                df dfVar2 = new df(3, null, fcVar.getParentActivity());
                dfVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(wxcVar, new tb(fcVar, dfVar2, b2));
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
                ((mk3) obj).run();
                break;
            case 16:
                ((r92) obj).run();
                dfVar.dismiss();
                break;
            case 18:
                ((wi2) obj).run();
                break;
            case 19:
                ((dm7) obj).run();
                break;
            default:
                ((k10) obj).run();
                break;
        }
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        zz zzVar = (zz) this.b;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0(zzVar, (byte) 10));
        duration.start();
    }

    @Override // xj6
    public final void a() {
    }

    @Override // xj6
    public final void k() {
    }

    @Override // rga
    public final void H0(float f) {
    }

    @Override // xj6
    public final void g(boolean z) {
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
