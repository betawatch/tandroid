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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements ed, it7, k8, jy2, a99, zr7, as7, a86, b1a, m22, no5, qec, gj, oz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // a86
    public final void H() {
        om omVar = (om) this.b;
        omVar.b();
        omVar.f();
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        yc ycVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                lr5 I0 = gl.I0(i5dVar, false);
                lr5 I02 = gl.I0(i5dVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = i5dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i), i5dVar);
                }
                break;
            default:
                si4 si4Var = (si4) obj;
                si4Var.getClass();
                lr5 I03 = gl.I0(i5dVar, false);
                tb0 tb0Var = (tb0) si4Var.d;
                if (tb0Var == view && (ycVar = tb0Var.b) != null) {
                    ycVar.setPadding(I03.a, I03.b, I03.c, I03.d);
                }
                break;
        }
        return i5d.b;
    }

    @Override // qec
    public final void a(int i, ArrayList arrayList) {
        gl.e3(new z20((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override // zr7
    public final void b(int i) {
        wd wdVar = (wd) this.b;
        if (i == 0) {
            wdVar.run();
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
    @Override // a99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        ArrayList arrayList;
        int i2;
        ib ibVar = (ib) this.b;
        tac G = ibVar.S1.G(i - 1);
        if (G == null) {
            return;
        }
        int i3 = G.a;
        if (i3 == 41) {
            if (!sc6.a0 ? f > gl.M(60.0f) : f < view.getMeasuredWidth() - gl.M(60.0f)) {
                z = true;
                bh2 bh2Var = (bh2) view;
                if (!z) {
                    bh2Var.c(!bh2Var.b(), true);
                }
                switch (G.d) {
                    case 2:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = ibVar.T1;
                            boolean b = bh2Var.b();
                            tL_channelAdminLogEventsFilter.edit_rank = b;
                            tL_channelAdminLogEventsFilter.leave = b;
                            tL_channelAdminLogEventsFilter.join = b;
                            tL_channelAdminLogEventsFilter.invite = b;
                            tL_channelAdminLogEventsFilter.demote = b;
                            tL_channelAdminLogEventsFilter.promote = b;
                            if (ibVar.W1) {
                                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = ibVar.T1;
                                boolean b2 = bh2Var.b();
                                tL_channelAdminLogEventsFilter2.unban = b2;
                                tL_channelAdminLogEventsFilter2.unkick = b2;
                                tL_channelAdminLogEventsFilter2.ban = b2;
                                tL_channelAdminLogEventsFilter2.kick = b2;
                                break;
                            }
                        } else {
                            ibVar.Y1 = !ibVar.Y1;
                            break;
                        }
                        break;
                    case 3:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = ibVar.T1;
                        boolean b3 = bh2Var.b();
                        tL_channelAdminLogEventsFilter3.demote = b3;
                        tL_channelAdminLogEventsFilter3.promote = b3;
                        break;
                    case 4:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = ibVar.T1;
                        boolean b4 = bh2Var.b();
                        tL_channelAdminLogEventsFilter4.unban = b4;
                        tL_channelAdminLogEventsFilter4.unkick = b4;
                        tL_channelAdminLogEventsFilter4.ban = b4;
                        tL_channelAdminLogEventsFilter4.kick = b4;
                        break;
                    case 5:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = ibVar.T1;
                        boolean b5 = bh2Var.b();
                        tL_channelAdminLogEventsFilter5.join = b5;
                        tL_channelAdminLogEventsFilter5.invite = b5;
                        break;
                    case 6:
                        ibVar.T1.leave = bh2Var.b();
                        break;
                    case 7:
                        ibVar.T1.edit_rank = bh2Var.b();
                        break;
                    case 8:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = ibVar.T1;
                            boolean b6 = bh2Var.b();
                            tL_channelAdminLogEventsFilter6.group_call = b6;
                            tL_channelAdminLogEventsFilter6.invites = b6;
                            tL_channelAdminLogEventsFilter6.settings = b6;
                            tL_channelAdminLogEventsFilter6.info = b6;
                            break;
                        } else {
                            ibVar.Z1 = !ibVar.Z1;
                            break;
                        }
                    case 9:
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = ibVar.T1;
                        boolean b7 = bh2Var.b();
                        tL_channelAdminLogEventsFilter7.settings = b7;
                        tL_channelAdminLogEventsFilter7.info = b7;
                        break;
                    case 10:
                        ibVar.T1.invites = bh2Var.b();
                        break;
                    case 11:
                        ibVar.T1.group_call = bh2Var.b();
                        break;
                    case 12:
                        if (!z) {
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter8 = ibVar.T1;
                            boolean b8 = bh2Var.b();
                            tL_channelAdminLogEventsFilter8.pinned = b8;
                            tL_channelAdminLogEventsFilter8.edit = b8;
                            tL_channelAdminLogEventsFilter8.delete = b8;
                            break;
                        } else {
                            ibVar.a2 = !ibVar.a2;
                            break;
                        }
                    case 13:
                        ibVar.T1.delete = bh2Var.b();
                        break;
                    case 14:
                        ibVar.T1.edit = bh2Var.b();
                        break;
                    case 15:
                        ibVar.T1.pinned = bh2Var.b();
                        break;
                    case 16:
                        ej6 ej6Var = ibVar.V1;
                        if (ej6Var == null) {
                            ej6Var = new ej6();
                            ibVar.V1 = ej6Var;
                        }
                        ej6Var.b();
                        if (bh2Var.b() && (arrayList = ibVar.U1) != null) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                long n = fg3.n(((TLRPC.ChannelParticipant) obj).peer);
                                ibVar.V1.k(n, ce7.s1(ibVar.a).X1(Long.valueOf(n)));
                            }
                            break;
                        }
                        break;
                }
                ibVar.S1.O(true);
                i2 = G.d;
                if (i2 >= 0) {
                    bh2 bh2Var2 = (bh2) view;
                    int i5 = (-i2) - 1;
                    if (i5 < 0 || i5 >= ibVar.U1.size()) {
                        return;
                    }
                    long n2 = fg3.n(((TLRPC.ChannelParticipant) ibVar.U1.get(i5)).peer);
                    TLRPC.User X1 = ce7.s1(ibVar.a).X1(Long.valueOf(n2));
                    ej6 ej6Var2 = ibVar.V1;
                    if (ej6Var2 == null) {
                        ej6Var2 = new ej6();
                        ibVar.V1 = ej6Var2;
                    }
                    boolean d = ej6Var2.d(n2);
                    ej6 ej6Var3 = ibVar.V1;
                    if (d) {
                        ej6Var3.l(n2);
                        bh2Var2.c(false, true);
                    } else {
                        ej6Var3.k(n2, X1);
                        bh2Var2.c(true, true);
                    }
                    ibVar.S1.O(true);
                    return;
                }
                return;
            }
        }
        z = false;
        bh2 bh2Var3 = (bh2) view;
        if (!z) {
        }
        switch (G.d) {
        }
        ibVar.S1.O(true);
        i2 = G.d;
        if (i2 >= 0) {
        }
    }

    @Override // m22
    public final void e(boolean z) {
        m mVar = (m) this.b;
        sw swVar = mVar.M.L;
        if (swVar != null) {
            mVar.h = true;
            swVar.a(true);
        }
    }

    @Override // b1a
    public final void g(float f) {
        bu buVar = (bu) this.b;
        y57 y57Var = buVar.N;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(buVar.N, f);
    }

    @Override // as7
    public final void i(cs7 cs7Var, int i) {
        ri riVar = (ri) this.b;
        try {
            if (i == 0) {
                riVar.setText(sc6.M0(2131751391, null));
            } else {
                riVar.setText(sc6.M0(2131745260, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override // jy2
    public final void l(long j) {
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

    @Override // a86
    public final boolean m() {
        return false;
    }

    @Override // a86
    public final boolean n(float f) {
        return false;
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override // oz4
    public final void q(int i) {
        eg0 eg0Var = (eg0) this.b;
        sz4 sz4Var = eg0Var.a;
        gz4 gz4Var = eg0Var.g;
        if (Build.VERSION.SDK_INT < 31 || gz4Var == null) {
            return;
        }
        ArrayList arrayList = gz4Var.a;
        if (eg0Var.l || sz4.f().a) {
            if (svd.a(i, 4) || svd.a(i, 2)) {
                c05 e = sz4Var.e();
                ViewGroup viewGroup = eg0Var.n;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), eg0Var.m.getWidth(), eg0Var.n.getY() + eg0Var.n.getHeight());
                }
                gz4Var.b = e.b;
                while (gz4Var.b > arrayList.size()) {
                    arrayList.add(new ez4(arrayList.size()));
                }
                for (int i2 = 0; i2 < gz4Var.b; i2++) {
                    ez4 ez4Var = (ez4) arrayList.get(i2);
                    ez4Var.a.set(e.c(i2));
                    ez4Var.b(gz4Var.m, gz4Var.n, gz4Var.o);
                    ez4Var.c(gz4Var.k);
                    int i3 = gz4Var.p;
                    int i4 = gz4Var.q;
                    int i5 = gz4Var.r;
                    int i6 = gz4Var.s;
                    ez4Var.u = i3;
                    ez4Var.v = i4;
                    ez4Var.w = i5;
                    ez4Var.x = i6;
                }
            }
            gz4Var.c = eg0Var.o;
            gz4Var.d = eg0Var.m;
            boolean z = sz4Var.j > 0;
            boolean z2 = !z;
            if (gz4Var.l != z2) {
                gz4Var.l = z2;
                byte b = !z ? (byte) 5 : (byte) 1;
                gz4Var.m = b;
                byte b2 = z ? (byte) 1 : (byte) 10;
                gz4Var.n = b2;
                gz4Var.o = Math.max((int) b, (int) b2);
                for (int i7 = 0; i7 < gz4Var.b; i7++) {
                    ((ez4) arrayList.get(i7)).b(gz4Var.m, gz4Var.n, gz4Var.o);
                }
                gz4Var.f();
            }
            int i8 = sz4Var.k;
            int i9 = sz4Var.l;
            gz4Var.t = i8;
            gz4Var.u = i9;
            gz4Var.f();
            gz4Var.e();
            Runnable runnable = eg0Var.j;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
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

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                m01 g = hdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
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
                ((vy) obj).run();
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
                ((jt) obj).run();
                break;
            case 11:
                ((se) obj).run();
                break;
            case 12:
                ((te) obj).run();
                break;
            case 13:
                ((pe3) obj).run();
                break;
            case 14:
                ((k62) obj).run();
                hdVar.dismiss();
                break;
            case 16:
                ((af2) obj).run();
                break;
            case 17:
                ((va7) obj).run();
                break;
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ((z60) this.b).H(i * 60, i == 0 ? 71 : 70);
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // a86
    public final void c() {
    }

    @Override // a86
    public final void p() {
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    @Override // b1a
    public final void h(float f) {
    }

    @Override // a86
    public final void j(boolean z) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void k(int i, Drawable drawable) {
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
