// default package

import android.app.Activity;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mu1 implements zz1 {
    public int a;
    public final /* synthetic */ bw1 b;

    public mu1(bw1 bw1Var) {
        this.b = bw1Var;
    }

    @Override // zz1
    public final void B() {
        bw1 bw1Var = this.b;
        ns1 ns1Var = bw1Var.a0;
        boolean z = ns1Var.o4;
        oz1 oz1Var = ns1Var.V0;
        boolean z2 = false;
        boolean z3 = oz1Var != null && oz1Var.getCurrentPage() == 0;
        cn0 cn0Var = bw1Var.xd;
        if (z && !z3) {
            z2 = true;
        }
        cn0Var.a(z2, true);
    }

    @Override // zz1
    public final void B1() {
        vkb vkbVar = this.b.s1;
        if (vkbVar != null) {
            vkbVar.e();
        }
    }

    @Override // zz1
    public final void C(boolean z) {
        this.b.zc(false, z);
    }

    @Override // zz1
    public final void C1(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + ol.M(72.0f);
        bw1 bw1Var = this.b;
        if (i < currentActionBarHeight) {
            bw1Var.r5 = false;
            if (bw1Var.s1.getVisibility() == 0) {
                bw1Var.s1.setVisibility(4);
            }
        } else {
            bw1Var.r5 = true;
            if (bw1Var.s1.getVisibility() == 4 && !bw1Var.isInPreviewMode()) {
                bw1Var.s1.setVisibility(0);
            }
        }
        bw1Var.s5 = !bw1Var.a0.U0();
        int i2 = i + (bw1Var.a0.U0() ? 65536 : 0);
        if (this.a != i2) {
            bw1Var.d0 = 0;
        }
        this.a = i2;
    }

    @Override // zz1
    public final int D0() {
        return this.b.m1.getHeight();
    }

    @Override // zz1
    public final void D1() {
        int indexOfChild;
        bw1 bw1Var = this.b;
        if (bw1Var.getParentActivity() != null) {
            if ((bw1Var.e == null && bw1Var.t8 == null) || bw1Var.fragmentView == null) {
                return;
            }
            ek5 ek5Var = bw1Var.u2;
            if ((ek5Var == null || !ek5Var.W) && (indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U)) != -1) {
                try {
                    bw1Var.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                ek5 ek5Var2 = bw1Var.u2;
                if (ek5Var2 == null) {
                    ek5Var2 = bw1Var.x4(310.0f, 3, indexOfChild + 1, false);
                    bw1Var.u2 = ek5Var2;
                }
                TLRPC.UserFull userFull = bw1Var.t8;
                if (userFull != null && userFull.voice_messages_forbidden) {
                    ek5Var2.u(ol.T2(of6.a0(null, null, bw1Var.a0.d1 ? 2131743235 : 2131743158, bw1Var.f.first_name)));
                } else if (ne2.v(bw1Var.e) || ne2.s(bw1Var.e)) {
                    if (ne2.P(20, bw1Var.e)) {
                        bw1Var.u2.u(of6.M0(2131749300, null));
                    } else if (ne2.P(21, bw1Var.e)) {
                        bw1Var.u2.u(of6.M0(2131749303, null));
                    } else if (ne2.P(7, bw1Var.e)) {
                        bw1Var.u2.u(of6.M0(2131749306, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = bw1Var.e.banned_rights;
                        if (tL_chatBannedRights == null) {
                            return;
                        }
                        boolean C1 = ol.C1(tL_chatBannedRights);
                        ek5 ek5Var3 = bw1Var.u2;
                        if (C1) {
                            ek5Var3.u(of6.M0(2131753940, null));
                        } else {
                            ek5Var3.u(of6.a0("AttachMediaRestricted", null, 2131753941, of6.v(bw1Var.e.banned_rights.until_date)));
                        }
                    }
                } else {
                    if (bw1Var.V4()) {
                        return;
                    }
                    boolean z = bw1Var.a0.d1;
                    ek5 ek5Var4 = bw1Var.u2;
                    TLRPC.Chat chat = bw1Var.e;
                    if (z) {
                        ek5Var4.u(ne2.L(21, chat));
                    } else {
                        ek5Var4.u(ne2.L(20, chat));
                    }
                }
                View sendButton = bw1Var.a0.getSendButton();
                View audioVideoButtonContainer = bw1Var.a0.getAudioVideoButtonContainer();
                if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                    sendButton = audioVideoButtonContainer;
                }
                bw1Var.u2.y(sendButton, true);
            }
        }
    }

    @Override // zz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // zz1
    public final void E1(boolean z) {
        bw1 bw1Var = this.b;
        View view = bw1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        bw1Var.t5 = !z;
    }

    @Override // zz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // zz1
    public final boolean H0() {
        ru9 ru9Var;
        r rVar = this.b.q3;
        if (rVar == null || (ru9Var = rVar.S) == null) {
            return false;
        }
        int i = ru9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // zz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        bw1 bw1Var = this.b;
        boolean z2 = false;
        if (bw1Var.q3 == null && CameraView.isCameraAllowed() && bw1Var.getParentActivity() != null) {
            Activity parentActivity = bw1Var.getParentActivity();
            zv1 zv1Var = bw1Var.Da;
            int i4 = wu5.e;
            r rVar = new r(parentActivity, bw1Var, zv1Var, true);
            bw1Var.q3 = rVar;
            rVar.setAnimationCallback(new fm1(bw1Var, (byte) 7));
            bw1Var.q3.setTrimCallback(new fm1(bw1Var, (byte) 8));
            bw1Var.q3.setRecordingUiFrameCallback(new hf9(bw1Var, (byte) 17));
            bw1Var.q3.setClipToPadding(false);
            r rVar2 = bw1Var.q3;
            im0 im0Var = bw1Var.L;
            lr1 lr1Var = bw1Var.x;
            LinearLayout linearLayout = rVar2.G;
            gm0 c = im0Var.c(linearLayout, lr1Var, false);
            c.r(ol.M(6.0f));
            c.s(ol.M(21.0f));
            linearLayout.setBackground(c);
            int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = bw1Var.m1.getChildCount();
            }
            bw1Var.m1.addView(bw1Var.q3, Math.min(indexOfChild + 1, bw1Var.m1.getChildCount()), sye.e(-1, -1, 51));
        }
        r rVar3 = bw1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                bw1Var.A0.G0();
                bw1Var.D0.O();
            } else {
                if (i == 1 || i == 3 || i == 4) {
                    rVar3.u(i, i2, i3, j, j2, z);
                    return;
                }
                if (i == 2) {
                    z2 = true;
                } else if (i != 5) {
                    return;
                }
                rVar3.f(z2);
            }
        }
    }

    @Override // zz1
    public final void I() {
        vkb vkbVar = this.b.s1;
        if (vkbVar != null) {
            vkbVar.f();
        }
    }

    @Override // zz1
    public final qv1 J() {
        return this.b.D5;
    }

    @Override // zz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        CharSequence charSequence2;
        ek5 ek5Var;
        TLRPC.ChatFull chatFull;
        MediaController y = MediaController.y();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = false;
        bw1 bw1Var = this.b;
        y.N = !isEmpty || bw1Var.a0.T0();
        fs1 fs1Var = bw1Var.X1;
        if (fs1Var == null || fs1Var.getAdapter() == null) {
            charSequence2 = charSequence;
        } else {
            charSequence2 = charSequence;
            bw1Var.X1.getAdapter().U(charSequence2, bw1Var.a0.getCursorPosition(), bw1Var.M6, false, false);
        }
        ov4 ov4Var = bw1Var.b6;
        if (ov4Var != null) {
            ol.r(ov4Var);
            bw1Var.b6 = null;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat == null || ne2.m(chat)) {
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var.N3 && (!ns1Var.T0() || !bw1Var.a0.P2)) {
                if (z) {
                    bw1Var.ub(charSequence2, true);
                } else {
                    bw1Var.Y4(charSequence2);
                    ov4 ov4Var2 = new ov4(this, charSequence2, false, (byte) 4);
                    bw1Var.b6 = ov4Var2;
                    ol.e3(ov4Var2, ol.S == null ? 3000L : 1000L);
                }
            }
        }
        ys1 ys1Var = bw1Var.Wa;
        if (ys1Var != null) {
            ArrayList arrayList = ys1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((vx3) arrayList.get(i)).n = true;
            }
        }
        aa9 aa9Var = aa9.B;
        if (aa9Var != null) {
            aa9Var.l = true;
        }
        aa9 aa9Var2 = aa9.C;
        if (aa9Var2 != null) {
            aa9Var2.l = true;
        }
        if (z2) {
            return;
        }
        ek5 ek5Var2 = bw1Var.v2;
        if ((ek5Var2 != null && ek5Var2.W) || ((ek5Var = bw1Var.x2) != null && ek5Var.W)) {
            if (ek5Var2 != null) {
                ek5Var2.f(true);
            }
            ek5 ek5Var3 = bw1Var.x2;
            if (ek5Var3 != null) {
                ek5Var3.f(true);
                return;
            }
            return;
        }
        in1 in1Var = bw1Var.nb;
        if (lhc.D(bw1Var.f) || ((chatFull = bw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && bw1Var.g4 == 0)) {
            z3 = true;
        }
        if (bw1Var.y2 || bw1Var.w2 || z3 || lka.K >= 3 || bw1Var.a0.T0()) {
            return;
        }
        ol.r(in1Var);
        ol.e3(in1Var, 4000L);
    }

    @Override // zz1
    public final void O1() {
        bw1 bw1Var = this.b;
        ek5 ek5Var = bw1Var.v2;
        if (ek5Var != null) {
            ek5Var.f(true);
        }
        ek5 ek5Var2 = bw1Var.x2;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
        }
    }

    @Override // zz1
    public final void P1() {
        a aVar;
        bw1 bw1Var = this.b;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.o0) {
            return;
        }
        r7 r7Var = bw1Var.j0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        q6 q6Var = bw1Var.g0;
        if (q6Var != null) {
            q6Var.e(8);
        }
        os2 os2Var = bw1Var.f0;
        if (os2Var != null) {
            os2Var.b(false);
        }
    }

    @Override // zz1
    public final void R() {
        a aVar;
        bw1 bw1Var = this.b;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.o0 || bw1Var.f8() || !TextUtils.isEmpty(bw1Var.a0.getSlowModeTimer())) {
            return;
        }
        r7 r7Var = bw1Var.j0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        q6 q6Var = bw1Var.g0;
        if (q6Var != null) {
            q6Var.e(0);
        }
        os2 os2Var = bw1Var.f0;
        if (os2Var != null) {
            os2Var.b(true);
        }
    }

    @Override // zz1
    public final void R0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // zz1
    public final boolean S0() {
        bw1 bw1Var = this.b;
        TLRPC.User user = bw1Var.f;
        return (user == null || lhc.D(user) || bw1Var.f.bot || bw1Var.h != null || bw1Var.g4 != 0) ? false : true;
    }

    @Override // zz1
    public final void S1() {
        bw1 bw1Var = this.b;
        d51 d51Var = bw1Var.Y1;
        if (d51Var != null) {
            d51Var.U0(0, null);
        }
        bw1Var.ma();
    }

    @Override // zz1
    public final void V0() {
        int i;
        bw1 bw1Var = this.b;
        Activity parentActivity = bw1Var.getParentActivity();
        i = ((e) bw1Var).currentAccount;
        long j = bw1Var.l6;
        db7 db7Var = bw1Var.y5;
        if (db7Var == null) {
            db7Var = db7.a();
        }
        new cb7(parentActivity, i, j, db7Var, bw1Var, bw1Var.getResourceProvider(), 0, new hm1(bw1Var, (byte) 9)).show();
    }

    @Override // zz1
    public final void W0() {
        this.b.S4();
    }

    @Override // zz1
    public final void Y0() {
        int i;
        int i2;
        bw1 bw1Var = this.b;
        bw1Var.i5();
        ns1 ns1Var = bw1Var.a0;
        boolean z = ns1Var.o4;
        oz1 oz1Var = ns1Var.V0;
        bw1Var.xd.a(z && !(oz1Var != null && oz1Var.getCurrentPage() == 0), true);
        if (z) {
            Activity parentActivity = bw1Var.getParentActivity();
            i2 = ((e) bw1Var).classGuid;
            ol.h3(parentActivity, i2);
            t31 t31Var = t31.x;
            if (t31Var != null && t31Var.m) {
                t31Var.b();
            }
        } else {
            Activity parentActivity2 = bw1Var.getParentActivity();
            i = ((e) bw1Var).classGuid;
            ol.W2(parentActivity2, i);
        }
        fs1 fs1Var = bw1Var.X1;
        float f = 0.0f;
        if (fs1Var != null) {
            fs1Var.animate().alpha((z || bw1Var.isInPreviewMode()) ? 0.0f : 1.0f).setInterpolator(j63.f).start();
        }
        vkb vkbVar = bw1Var.s1;
        if (vkbVar != null) {
            vkbVar.setVisibility(0);
            ViewPropertyAnimator animate = bw1Var.s1.animate();
            if (!z && !bw1Var.isInPreviewMode()) {
                f = 1.0f;
            }
            animate.alpha(f).setInterpolator(j63.f).withEndAction(new wgc((byte) 9, this, z)).start();
        }
    }

    @Override // zz1
    public final void a() {
        this.b.dd();
    }

    @Override // zz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
        bw1 bw1Var = this.b;
        bw1Var.vc(view, charSequence, z);
        r7 r7Var = bw1Var.j0;
        if (r7Var == null || r7Var.getVisibility() == 0) {
            return;
        }
        bw1Var.j0.setVisibility(0);
        q6 q6Var = bw1Var.g0;
        if (q6Var != null) {
            q6Var.e(8);
        }
        os2 os2Var = bw1Var.f0;
        if (os2Var != null) {
            os2Var.b(false);
        }
    }

    @Override // zz1
    public final boolean b0() {
        int i;
        bw1 bw1Var = this.b;
        if ((bw1Var.getMessagesController().u2(bw1Var.a()) && !bw1Var.x4) || (i = bw1Var.g4) == 9 || bw1Var.h4 <= 0) {
            return false;
        }
        if (i != 0) {
            return i == 3 && bw1Var.e7() == bw1Var.getUserConfig().e();
        }
        return true;
    }

    @Override // zz1
    public final void c1(CharSequence charSequence) {
        this.b.ub(charSequence, true);
    }

    @Override // zz1
    public final boolean d1() {
        u87 u87Var;
        w87 w87Var = this.b.x5;
        return (w87Var == null || (u87Var = w87Var.b) == null || u87Var.e.isEmpty()) ? false : true;
    }

    @Override // zz1
    public final void e() {
        vkb vkbVar = this.b.s1;
        if (vkbVar != null) {
            vkbVar.f();
        }
    }

    @Override // zz1
    public final void e0() {
        bw1 bw1Var = this.b;
        bw1Var.N9 = true;
        ku1 ku1Var = bw1Var.D0;
        if (ku1Var != null) {
            ku1Var.F(true);
        }
    }

    @Override // zz1
    public final void e1() {
        int i;
        long j;
        long j2;
        bw1 bw1Var = this.b;
        i = ((e) bw1Var).currentAccount;
        tq0 b = tq0.b(i);
        long j3 = bw1Var.l6;
        long c = (int) bw1Var.c();
        ks9 ks9Var = b.a;
        LongSparseArray q = ks9Var.q(j3, c);
        if (q != null && q.size() > 0) {
            int size = q.size();
            oq0 oq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 >= size) {
                    j = 0;
                    break;
                }
                j4 = q.keyAt(i2);
                oq0Var = (oq0) q.valueAt(i2);
                j = 0;
                if (!oq0Var.e) {
                    break;
                } else {
                    i2++;
                }
            }
            oq0 oq0Var2 = oq0Var;
            long j5 = j4;
            if (oq0Var2 != null && !oq0Var2.e) {
                Runnable runnable = oq0Var2.f;
                if (runnable != null) {
                    ol.r(runnable);
                }
                b.b.H(j3, c, j5, new Object());
                if (oq0Var2.d) {
                    oq0Var2.e = true;
                    j2 = j5;
                } else {
                    ks9Var.I(j3, c, j5);
                    j2 = j5;
                    ds7 notificationCenter = b.getNotificationCenter();
                    pq0 pq0Var = new pq0(j3, oq0Var2.b, c);
                    c = c;
                    notificationCenter.k(ds7.O5, pq0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                tL_messages_setTyping.peer = b.getMessagesController().j1(j3);
                tL_messages_setTyping.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tL_messages_setTyping.flags |= 1;
                    tL_messages_setTyping.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new mq0((byte) 0));
            }
        }
        bw1Var.o5(true);
    }

    @Override // zz1
    public final boolean f() {
        return this.b.V4();
    }

    @Override // zz1
    public final void f0() {
        this.b.za(0, false);
    }

    @Override // zz1
    public final int j() {
        return this.b.m1.R();
    }

    @Override // zz1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // zz1
    public final void m() {
        boolean z;
        bw1 bw1Var = this.b;
        if (bw1Var.B0 != null) {
            bw1Var.d0 = bw1Var.a0.getBackgroundTop();
        }
        fs1 fs1Var = bw1Var.X1;
        if (fs1Var != null) {
            fs1Var.getAdapter().g0 = true;
        }
        if (bw1Var.H5 != null) {
            ol.e3(new ap1(this, (byte) 9), 30L);
        }
        if (bw1Var.a0.U0()) {
            bw1Var.a0.P1();
            z = true;
        } else {
            z = false;
        }
        bw1Var.a0.G1(true, true, z);
        if (bw1Var.G5 != 0) {
            bw1Var.getConnectionsManager().cancelRequest(bw1Var.G5, true);
            bw1Var.G5 = 0;
        }
        bw1Var.gd(0, true);
        bw1Var.Pc(false);
        bw1Var.Gd(false);
    }

    @Override // zz1
    public final void n(float f) {
        bw1 bw1Var = this.b;
        if (f != 0.0f) {
            bw1Var.R4 = true;
        }
        bw1Var.N7();
        bw1Var.P7();
        bw1Var.vd(false, false);
        bw1Var.m1.invalidate();
        t31 t31Var = t31.x;
        if (t31Var == null || bw1Var.Wc == null) {
            return;
        }
        t31Var.l();
    }

    @Override // zz1
    public final void o(boolean z) {
        int i;
        int i2;
        bw1 bw1Var = this.b;
        if (!z) {
            Activity parentActivity = bw1Var.getParentActivity();
            i = ((e) bw1Var).classGuid;
            ol.W2(parentActivity, i);
        } else {
            Activity parentActivity2 = bw1Var.getParentActivity();
            i2 = ((e) bw1Var).classGuid;
            ol.h3(parentActivity2, i2);
            bw1Var.fragmentView.requestLayout();
        }
    }

    @Override // zz1
    public final void o1() {
        int i;
        int i2;
        bw1 bw1Var = this.b;
        if (bw1Var.a8() || (i = bw1Var.g4) == 6 || i == 8) {
            return;
        }
        yg7 messagesController = bw1Var.getMessagesController();
        long j = bw1Var.l6;
        long j2 = bw1Var.s4;
        i2 = ((e) bw1Var).classGuid;
        messagesController.O4(0, i2, j, j2, null);
    }

    @Override // zz1
    public final void p0() {
        bw1 bw1Var = this.b;
        cda sendMessagesHelper = bw1Var.getSendMessagesHelper();
        long j = bw1Var.l6;
        SparseArray sparseArray = sendMessagesHelper.e;
        SparseArray sparseArray2 = sendMessagesHelper.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= sparseArray2.size()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseArray.size()) {
                        break;
                    }
                    TLRPC.Message message = (TLRPC.Message) sparseArray.valueAt(i3);
                    if (message.dialog_id == j) {
                        i = message.id;
                        break;
                    }
                    i3++;
                }
            } else {
                TLRPC.Message message2 = (TLRPC.Message) sparseArray2.valueAt(i2);
                if (message2.dialog_id == j) {
                    i = message2.id;
                    break;
                }
                i2++;
            }
        }
        int i4 = i;
        if (i4 != 0) {
            bw1Var.k(i4, 0, true, 0, true, 0);
        }
    }

    @Override // zz1
    public final void q() {
        this.b.zc(true, false);
    }

    @Override // zz1
    public final void t() {
        vkb vkbVar = this.b.s1;
        if (vkbVar != null) {
            vkbVar.e();
        }
    }

    @Override // zz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        k24 k24Var;
        s87 s87Var;
        int i3;
        long b2;
        w87 w87Var;
        u87 u87Var;
        TLRPC.Message message;
        u87 u87Var2;
        bw1 bw1Var = this.b;
        ArrayList arrayList = bw1Var.M6;
        if (bw1Var.B0 != null) {
            bw1Var.d0 = bw1Var.a0.getBackgroundTop();
        }
        fs1 fs1Var = bw1Var.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            bw1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = bw1Var.h4;
            if (i4 == -1) {
                bw1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                bw1Var.h4 = i4 + 1;
            }
            w87 w87Var2 = bw1Var.x5;
            if (w87Var2 != null && (u87Var2 = w87Var2.b) != null && !u87Var2.e.isEmpty()) {
                bw1Var.h4 = bw1Var.x5.b.e.size() + bw1Var.h4;
            }
            bw1Var.md(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (w87Var = bw1Var.x5) != null && (u87Var = w87Var.b) != null && !u87Var.e.isEmpty() && bw1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            bw1Var.x5.b.b(arrayList2);
            boolean z2 = arrayList2.size() > 0;
            TLRPC.Peer y1 = bw1Var.getMessagesController().y1(bw1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                s87 s87Var2 = (s87) arrayList2.get(i5);
                if (s87Var2 != null && (message = s87Var2.k) != null && !s87.v5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                t31 I = b41.b0(bw1Var).I(R.raw.hint_swipe_reply, of6.M0(2131743945, null), of6.M0(2131743944, null));
                n79 n79Var = ((q31) I.e).a;
                n79Var.setScaleX(1.8f);
                n79Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (ne2.c0(bw1Var.e) && !bw1Var.x4 && (s87Var = bw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = s87Var.j1;
            if (tL_forumTopic != null) {
                b2 = tL_forumTopic.id;
            } else {
                i3 = ((e) bw1Var).currentAccount;
                b2 = s87.b2(i3, bw1Var.F5.k, true, false);
            }
            long j2 = b2;
            if (j2 != 0) {
                bw1Var.getMediaDataController().F(bw1Var.l6, j2, false);
            }
        }
        bw1Var.ac(false, null, null, null, null, z, i, null, false, j, null, true);
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null && ns1Var.getEmojiView() != null && (k24Var = bw1Var.a0.getEmojiView().U0) != null) {
            if (k24Var.e) {
                yg7.s1(k24Var.a).O4(2, 0, k24Var.b, k24Var.c, null);
            }
            k24Var.f = -1L;
        }
        if (bw1Var.getMessagesController().L3() || bw1Var.getMessagesController().H3 > 0 || bw1Var.getMessagesController().b4 >= 2 || bw1Var.getUserConfig().p() || TextUtils.isEmpty(charSequence) || arrayList == null) {
            return;
        }
        for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
            s87 s87Var3 = (s87) arrayList.get(i6);
            if (s87Var3 != null && !s87Var3.O3() && ((s87.Q4(s87Var3.k) || s87Var3.g4()) && s87Var3.k.media_unread)) {
                r8c.z(s87Var3, true);
            }
        }
    }

    @Override // zz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return this.b.Ga;
    }

    @Override // zz1
    public final void y(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // zz1
    public final void z0(int i) {
        int i2 = i == 0 ? 8 : 0;
        bw1 bw1Var = this.b;
        if (bw1Var.r3.getVisibility() != i2) {
            bw1Var.r3.setVisibility(i2);
        }
    }
}
