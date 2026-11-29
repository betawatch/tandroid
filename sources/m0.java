// default package

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.m;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements fe, st7, k8, gz2, j99, pfc, pc, ks7, ls7, v86, j1a, i32, jp5, bfc, hk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v86
    public final void A() {
        pn pnVar = (pn) this.b;
        pnVar.b();
        pnVar.e();
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        zd zdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                gs5 H0 = hm.H0(t5dVar, false);
                gs5 H02 = hm.H0(t5dVar, true);
                actionBarLayout.u1 = H0;
                actionBarLayout.v1 = H02;
                actionBarLayout.t1 = t5dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i), t5dVar);
                }
                break;
            default:
                bj4 bj4Var = (bj4) obj;
                bj4Var.getClass();
                gs5 H03 = hm.H0(t5dVar, false);
                tc0 tc0Var = (tc0) bj4Var.d;
                if (tc0Var == view && (zdVar = tc0Var.b) != null) {
                    zdVar.setPadding(H03.a, H03.b, H03.c, H03.d);
                }
                break;
        }
        return t5d.b;
    }

    @Override // bfc
    public final void a(int i, ArrayList arrayList) {
        hm.d3(new x30((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override // ks7
    public final void b(int i) {
        xe xeVar = (xe) this.b;
        if (i == 0) {
            xeVar.run();
        }
    }

    @Override // i32
    public final void d(boolean z) {
        m mVar = (m) this.b;
        sx sxVar = mVar.M.L;
        if (sxVar != null) {
            mVar.h = true;
            sxVar.a(true);
        }
    }

    @Override // ls7
    public final void e(ns7 ns7Var, int i) {
        sj sjVar = (sj) this.b;
        try {
            if (i == 0) {
                sjVar.setText(nd6.M0(2131751367, null));
            } else {
                sjVar.setText(nd6.M0(2131745236, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // j1a
    public final void g(float f) {
        bv bvVar = (bv) this.b;
        s67 s67Var = bvVar.N;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(bvVar.N, f);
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
    @Override // j99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        jb jbVar = (jb) this.b;
        ebc G = jbVar.S1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!nd6.a0 ? f > hm.L(60.0f) : f < view.getMeasuredWidth() - hm.L(60.0f)) {
                z = true;
                ai2 ai2Var = (ai2) view;
                if (!z) {
                    ai2Var.c(!ai2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.T1;
                            boolean b = ai2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (jbVar.W1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.T1;
                                boolean b2 = ai2Var.b();
                                tL_channelAdminLogEventsFilter2.unban = b2;
                                tL_channelAdminLogEventsFilter2.unkick = b2;
                                tL_channelAdminLogEventsFilter2.ban = b2;
                                tL_channelAdminLogEventsFilter2.kick = b2;
                                break;
                            }
                        } else {
                            jbVar.Y1 = !jbVar.Y1;
                            break;
                        }
                        break;
                    case 3:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = jbVar.T1;
                        boolean b3 = ai2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = jbVar.T1;
                        boolean b4 = ai2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = jbVar.T1;
                        boolean b5 = ai2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        jbVar.T1.leave = ai2Var.b();
                        break;
                    case 7:
                        jbVar.T1.edit_rank = ai2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = jbVar.T1;
                            boolean b6 = ai2Var.b();
                            tL_channelAdminLogEventsFilter6.group_call = b6;
                            tL_channelAdminLogEventsFilter6.invites = b6;
                            tL_channelAdminLogEventsFilter6.settings = b6;
                            tL_channelAdminLogEventsFilter6.info = b6;
                            break;
                        } else {
                            jbVar.Z1 = !jbVar.Z1;
                            break;
                        }
                    case 9:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = jbVar.T1;
                        boolean b7 = ai2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        jbVar.T1.invites = ai2Var.b();
                        break;
                    case 11:
                        jbVar.T1.group_call = ai2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = jbVar.T1;
                            boolean b8 = ai2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            jbVar.a2 = !jbVar.a2;
                            break;
                        }
                    case 13:
                        jbVar.T1.delete = ai2Var.b();
                        break;
                    case 14:
                        jbVar.T1.edit = ai2Var.b();
                        break;
                    case 15:
                        jbVar.T1.pinned = ai2Var.b();
                        break;
                    case 16:
                        zj6 zj6Var = jbVar.V1;
                        if (zj6Var == null) {
                            zj6Var = new zj6();
                            jbVar.V1 = zj6Var;
                        }
                        zj6Var.b();
                        if (ai2Var.b() && (arrayList = jbVar.U1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = fh3.n(((TLRPC.ChannelParticipant) obj).peer);
                                jbVar.V1.k(n, ye7.t1(jbVar.a).Y1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                jbVar.S1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    ai2 ai2Var2 = (ai2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= jbVar.U1.size()) {
                        return;
                    }
                    long n2 = fh3.n(((TLRPC.ChannelParticipant) jbVar.U1.get(i5)).peer);
                    TLRPC.User Y1 = ye7.t1(jbVar.a).Y1(Long.valueOf(n2));
                    zj6 zj6Var2 = jbVar.V1;
                    if (zj6Var2 == null) {
                        zj6Var2 = new zj6();
                        jbVar.V1 = zj6Var2;
                    }
                    boolean d = zj6Var2.d(n2);
                    zj6 zj6Var3 = jbVar.V1;
                    if (d) {
                        zj6Var3.l(n2);
                        ai2Var2.c(false, true);
                    } else {
                        zj6Var3.k(n2, Y1);
                        ai2Var2.c(true, true);
                    }
                    jbVar.S1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        ai2 ai2Var3 = (ai2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        jbVar.S1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // v86
    public final boolean l() {
        return false;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kc kcVar = (kc) this.b;
        ebc ebcVar = (ebc) obj;
        if (kcVar.l2) {
            return;
        }
        byte b = 1;
        if (ebcVar.d == 1) {
            Object obj3 = ebcVar.H;
            if (obj3 instanceof TL_agent.agentProvider) {
                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) obj3;
                kcVar.k2 = agentprovider;
                kcVar.g2.setText("");
                kcVar.d1(false);
                kcVar.j2.i(nd6.a0(null, null, 2131754290, agentprovider.title), false, true);
                kcVar.e1();
                kcVar.b2.g3.O(false);
                kcVar.Z1.b(1, true);
                hm.d3(new gc(kcVar, b), 250L);
            }
        }
    }

    @Override // v86
    public final boolean n(float f) {
        return false;
    }

    @Override // gz2
    public final void o(long j) {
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
    public final void q(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                l11 g = ieVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new lc(b2), new p((Object) s0Var, (Object) g, (Object) ieVar, (byte) 2));
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 11:
            case 17:
            default:
                ((vz) obj).run();
                break;
            case 6:
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().p1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                ie ieVar2 = new ie(3, null, ccVar.getParentActivity());
                ieVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, ieVar2, b2));
                break;
            case 7:
                ((pb) obj).run();
                break;
            case 10:
                ie ieVar3 = (ie) obj;
                DialogInterface.OnCancelListener onCancelListener = ieVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(ieVar3);
                }
                ieVar3.dismiss();
                break;
            case 12:
                ((ju) obj).run();
                break;
            case 13:
                ((uf) obj).run();
                break;
            case 14:
                ((vf) obj).run();
                break;
            case 15:
                ((pf3) obj).run();
                break;
            case 16:
                ((h72) obj).run();
                ieVar.dismiss();
                break;
            case 18:
                ((xf2) obj).run();
                break;
            case 19:
                ((rb7) obj).run();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((yy) obj, (byte) 9));
                duration.start();
                break;
            default:
                df0 df0Var = (df0) obj;
                if (z && !z2) {
                    df0Var.a();
                    break;
                }
                break;
        }
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        ((z70) this.b).D(i * 60, i == 0 ? 71 : 70);
    }

    @Override // v86
    public final void c() {
    }

    @Override // v86
    public final void p() {
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void x(ImageReceiver imageReceiver) {
    }

    @Override // j1a
    public final void i(float f) {
    }

    @Override // v86
    public final void k(boolean z) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void j(int i, Drawable drawable) {
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
