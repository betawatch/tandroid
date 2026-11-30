// default package

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.m;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements fd, qu7, k8, ly2, ga9, ht7, it7, d96, i2a, m22, rp5, xfc, hj, j05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d96
    public final void A() {
        pm pmVar = (pm) this.b;
        pmVar.b();
        pmVar.f();
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        zc zcVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                os5 I0 = hl.I0(a7dVar, false);
                os5 I02 = hl.I0(a7dVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = a7dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i), a7dVar);
                }
                break;
            default:
                zi4 zi4Var = (zi4) obj;
                zi4Var.getClass();
                os5 I03 = hl.I0(a7dVar, false);
                tb0 tb0Var = (tb0) zi4Var.d;
                if (tb0Var == view && (zcVar = tb0Var.b) != null) {
                    zcVar.setPadding(I03.a, I03.b, I03.c, I03.d);
                }
                break;
        }
        return a7d.b;
    }

    @Override // xfc
    public final void a(int i, ArrayList arrayList) {
        hl.e3(new z20((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override // ht7
    public final void b(int i) {
        xd xdVar = (xd) this.b;
        if (i == 0) {
            xdVar.run();
        }
    }

    @Override // m22
    public final void d(boolean z) {
        m mVar = (m) this.b;
        sw swVar = mVar.M.L;
        if (swVar != null) {
            mVar.h = true;
            swVar.a(true);
        }
    }

    @Override // it7
    public final void e(kt7 kt7Var, int i) {
        si siVar = (si) this.b;
        try {
            if (i == 0) {
                siVar.setText(xd6.M0(2131751391, null));
            } else {
                siVar.setText(xd6.M0(2131745260, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // i2a
    public final void g(float f) {
        bu buVar = (bu) this.b;
        a77 a77Var = buVar.N;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        MediaController.z().k0(buVar.N, f);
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
    @Override // ga9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        jb jbVar = (jb) this.b;
        acc G = jbVar.S1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!xd6.a0 ? f > hl.M(60.0f) : f < view.getMeasuredWidth() - hl.M(60.0f)) {
                z = true;
                ch2 ch2Var = (ch2) view;
                if (!z) {
                    ch2Var.c(!ch2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.T1;
                            boolean b = ch2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (jbVar.W1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.T1;
                                boolean b2 = ch2Var.b();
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
                        boolean b3 = ch2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = jbVar.T1;
                        boolean b4 = ch2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = jbVar.T1;
                        boolean b5 = ch2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        jbVar.T1.leave = ch2Var.b();
                        break;
                    case 7:
                        jbVar.T1.edit_rank = ch2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = jbVar.T1;
                            boolean b6 = ch2Var.b();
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
                        boolean b7 = ch2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        jbVar.T1.invites = ch2Var.b();
                        break;
                    case 11:
                        jbVar.T1.group_call = ch2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = jbVar.T1;
                            boolean b8 = ch2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            jbVar.a2 = !jbVar.a2;
                            break;
                        }
                    case 13:
                        jbVar.T1.delete = ch2Var.b();
                        break;
                    case 14:
                        jbVar.T1.edit = ch2Var.b();
                        break;
                    case 15:
                        jbVar.T1.pinned = ch2Var.b();
                        break;
                    case 16:
                        ik6 ik6Var = jbVar.V1;
                        if (ik6Var == null) {
                            ik6Var = new ik6();
                            jbVar.V1 = ik6Var;
                        }
                        ik6Var.b();
                        if (ch2Var.b() && (arrayList = jbVar.U1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = ig3.n(((TLRPC.ChannelParticipant) obj).peer);
                                jbVar.V1.k(n, ef7.s1(jbVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                jbVar.S1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    ch2 ch2Var2 = (ch2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= jbVar.U1.size()) {
                        return;
                    }
                    long n2 = ig3.n(((TLRPC.ChannelParticipant) jbVar.U1.get(i5)).peer);
                    TLRPC.User X1 = ef7.s1(jbVar.a).X1(Long.valueOf(n2));
                    ik6 ik6Var2 = jbVar.V1;
                    if (ik6Var2 == null) {
                        ik6Var2 = new ik6();
                        jbVar.V1 = ik6Var2;
                    }
                    boolean d = ik6Var2.d(n2);
                    ik6 ik6Var3 = jbVar.V1;
                    if (d) {
                        ik6Var3.l(n2);
                        ch2Var2.c(false, true);
                    } else {
                        ik6Var3.k(n2, X1);
                        ch2Var2.c(true, true);
                    }
                    jbVar.S1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        ch2 ch2Var3 = (ch2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        jbVar.S1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // j05
    public final void j(int i) {
        eg0 eg0Var = (eg0) this.b;
        n05 n05Var = eg0Var.a;
        b05 b05Var = eg0Var.g;
        if (Build.VERSION.SDK_INT < 31 || b05Var == null) {
            return;
        }
        ArrayList arrayList = b05Var.a;
        if (eg0Var.l || n05.f().a) {
            if (uxd.a(i, 4) || uxd.a(i, 2)) {
                x05 e = n05Var.e();
                ViewGroup viewGroup = eg0Var.n;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), eg0Var.m.getWidth(), eg0Var.n.getY() + eg0Var.n.getHeight());
                }
                b05Var.b = e.b;
                while (b05Var.b > arrayList.size()) {
                    arrayList.add(new zz4(arrayList.size()));
                }
                for (int i2 = 0; i2 < b05Var.b; i2++) {
                    zz4 zz4Var = (zz4) arrayList.get(i2);
                    zz4Var.a.set(e.c(i2));
                    zz4Var.b(b05Var.m, b05Var.n, b05Var.o);
                    zz4Var.c(b05Var.k);
                    int i3 = b05Var.p;
                    int i4 = b05Var.q;
                    int i5 = b05Var.r;
                    int i6 = b05Var.s;
                    zz4Var.u = i3;
                    zz4Var.v = i4;
                    zz4Var.w = i5;
                    zz4Var.x = i6;
                }
            }
            b05Var.c = eg0Var.o;
            b05Var.d = eg0Var.m;
            boolean z = n05Var.j > 0;
            boolean z2 = !z;
            if (b05Var.l != z2) {
                b05Var.l = z2;
                byte b = !z ? (byte) 5 : (byte) 1;
                b05Var.m = b;
                byte b2 = z ? (byte) 1 : (byte) 10;
                b05Var.n = b2;
                b05Var.o = Math.max((int) b, (int) b2);
                for (int i7 = 0; i7 < b05Var.b; i7++) {
                    ((zz4) arrayList.get(i7)).b(b05Var.m, b05Var.n, b05Var.o);
                }
                b05Var.f();
            }
            int i8 = n05Var.k;
            int i9 = n05Var.l;
            b05Var.t = i8;
            b05Var.u = i9;
            b05Var.f();
            b05Var.e();
            Runnable runnable = eg0Var.j;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // d96
    public final boolean l() {
        return false;
    }

    @Override // d96
    public final boolean n(float f) {
        return false;
    }

    @Override // ly2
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

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                m01 g = idVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new ic(b2), new p((Object) s0Var, (Object) g, (Object) idVar, (byte) 2));
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((vy) obj).run();
                break;
            case 6:
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().o1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                id idVar2 = new id(3, null, ccVar.getParentActivity());
                idVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, idVar2, b2));
                break;
            case 7:
                ((pb) obj).run();
                break;
            case 8:
                id idVar3 = (id) obj;
                DialogInterface.OnCancelListener onCancelListener = idVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(idVar3);
                }
                idVar3.dismiss();
                break;
            case 10:
                ((jt) obj).run();
                break;
            case 11:
                ((te) obj).run();
                break;
            case 12:
                ((ue) obj).run();
                break;
            case 13:
                ((se3) obj).run();
                break;
            case 14:
                ((l62) obj).run();
                idVar.dismiss();
                break;
            case 16:
                ((bf2) obj).run();
                break;
            case 17:
                ((xb7) obj).run();
                break;
        }
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((xx) obj, (byte) 8));
                duration.start();
                break;
            default:
                de0 de0Var = (de0) obj;
                if (z && !z2) {
                    de0Var.a();
                    break;
                }
                break;
        }
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        ((z60) this.b).A(i * 60, i == 0 ? 71 : 70);
    }

    private final void v(ImageReceiver imageReceiver) {
    }

    private final void x(ImageReceiver imageReceiver) {
    }

    @Override // d96
    public final void c() {
    }

    @Override // i2a
    public final void i(float f) {
    }

    @Override // d96
    public final void k(boolean z) {
    }

    @Override // d96
    public final void p() {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void s(int i, Drawable drawable) {
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
