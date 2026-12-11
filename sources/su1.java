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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class su1 implements e02 {
    public int a;
    public final /* synthetic */ hw1 b;

    public su1(hw1 hw1Var) {
        this.b = hw1Var;
    }

    @Override // e02
    public final void A() {
        hw1 hw1Var = this.b;
        ws1 ws1Var = hw1Var.a0;
        boolean z = ws1Var.o4;
        tz1 tz1Var = ws1Var.V0;
        boolean z2 = false;
        boolean z3 = tz1Var != null && tz1Var.getCurrentPage() == 0;
        on0 on0Var = hw1Var.Gd;
        if (z && !z3) {
            z2 = true;
        }
        on0Var.a(z2, true);
    }

    @Override // e02
    public final void B(boolean z) {
        this.b.Bc(false, z);
    }

    @Override // e02
    public final void C() {
        jnb jnbVar = this.b.s1;
        if (jnbVar != null) {
            jnbVar.f();
        }
    }

    @Override // e02
    public final void D0(int i) {
        int i2 = i == 0 ? 8 : 0;
        hw1 hw1Var = this.b;
        if (hw1Var.r3.getVisibility() != i2) {
            hw1Var.r3.setVisibility(i2);
        }
    }

    @Override // e02
    public final int E0() {
        return this.b.m1.getHeight();
    }

    @Override // e02
    public final void E1() {
        jnb jnbVar = this.b.s1;
        if (jnbVar != null) {
            jnbVar.e();
        }
    }

    @Override // e02
    public final wv1 I() {
        return this.b.D5;
    }

    @Override // e02
    public final void K() {
        a aVar;
        hw1 hw1Var = this.b;
        aVar = ((e) hw1Var).actionBar;
        if (aVar.o0 || hw1Var.g8() || !TextUtils.isEmpty(hw1Var.a0.getSlowModeTimer())) {
            return;
        }
        t7 t7Var = hw1Var.j0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        r6 r6Var = hw1Var.g0;
        if (r6Var != null) {
            r6Var.e(0);
        }
        xs2 xs2Var = hw1Var.f0;
        if (xs2Var != null) {
            xs2Var.b(true);
        }
    }

    @Override // e02
    public final TL_stories.StoryItem L0() {
        return null;
    }

    @Override // e02
    public final boolean M0(long j) {
        return false;
    }

    @Override // e02
    public final void O1(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + am.M(72.0f);
        hw1 hw1Var = this.b;
        if (i < currentActionBarHeight) {
            hw1Var.r5 = false;
            if (hw1Var.s1.getVisibility() == 0) {
                hw1Var.s1.setVisibility(4);
            }
        } else {
            hw1Var.r5 = true;
            if (hw1Var.s1.getVisibility() == 4 && !hw1Var.isInPreviewMode()) {
                hw1Var.s1.setVisibility(0);
            }
        }
        hw1Var.s5 = !hw1Var.a0.T0();
        int i2 = i + (hw1Var.a0.T0() ? 65536 : 0);
        if (this.a != i2) {
            hw1Var.d0 = 0;
        }
        this.a = i2;
    }

    @Override // e02
    public final void P1() {
        int indexOfChild;
        hw1 hw1Var = this.b;
        if (hw1Var.getParentActivity() != null) {
            if ((hw1Var.e == null && hw1Var.t8 == null) || hw1Var.fragmentView == null) {
                return;
            }
            xl5 xl5Var = hw1Var.u2;
            if ((xl5Var == null || !xl5Var.W) && (indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U)) != -1) {
                try {
                    hw1Var.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                xl5 xl5Var2 = hw1Var.u2;
                if (xl5Var2 == null) {
                    xl5Var2 = hw1Var.y4(310.0f, 3, indexOfChild + 1, false);
                    hw1Var.u2 = xl5Var2;
                }
                TLRPC.UserFull userFull = hw1Var.t8;
                if (userFull != null && userFull.voice_messages_forbidden) {
                    xl5Var2.u(am.V2(jh6.a0(null, null, hw1Var.a0.d1 ? 2131743168 : 2131743091, hw1Var.f.first_name)));
                } else if (ve2.v(hw1Var.e) || ve2.s(hw1Var.e)) {
                    if (ve2.P(20, hw1Var.e)) {
                        hw1Var.u2.u(jh6.M0(2131749284, null));
                    } else if (ve2.P(21, hw1Var.e)) {
                        hw1Var.u2.u(jh6.M0(2131749287, null));
                    } else if (ve2.P(7, hw1Var.e)) {
                        hw1Var.u2.u(jh6.M0(2131749290, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = hw1Var.e.banned_rights;
                        if (tL_chatBannedRights == null) {
                            return;
                        }
                        boolean E1 = am.E1(tL_chatBannedRights);
                        xl5 xl5Var3 = hw1Var.u2;
                        if (E1) {
                            xl5Var3.u(jh6.M0(2131753940, null));
                        } else {
                            xl5Var3.u(jh6.a0("AttachMediaRestricted", null, 2131753941, jh6.v(hw1Var.e.banned_rights.until_date)));
                        }
                    }
                } else {
                    if (hw1Var.W4()) {
                        return;
                    }
                    boolean z = hw1Var.a0.d1;
                    xl5 xl5Var4 = hw1Var.u2;
                    TLRPC.Chat chat = hw1Var.e;
                    if (z) {
                        xl5Var4.u(ve2.L(21, chat));
                    } else {
                        xl5Var4.u(ve2.L(20, chat));
                    }
                }
                View sendButton = hw1Var.a0.getSendButton();
                View audioVideoButtonContainer = hw1Var.a0.getAudioVideoButtonContainer();
                if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                    sendButton = audioVideoButtonContainer;
                }
                hw1Var.u2.y(sendButton, true);
            }
        }
    }

    @Override // e02
    public final void Q1(boolean z) {
        hw1 hw1Var = this.b;
        View view = hw1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        hw1Var.t5 = !z;
    }

    @Override // e02
    public final boolean R0() {
        vw9 vw9Var;
        r rVar = this.b.q3;
        if (rVar == null || (vw9Var = rVar.S) == null) {
            return false;
        }
        int i = vw9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // e02
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
        hw1 hw1Var = this.b;
        boolean z2 = false;
        if (hw1Var.q3 == null && CameraView.isCameraAllowed() && hw1Var.getParentActivity() != null) {
            Activity parentActivity = hw1Var.getParentActivity();
            fw1 fw1Var = hw1Var.Ha;
            int i4 = nw5.e;
            r rVar = new r(parentActivity, hw1Var, fw1Var, true);
            hw1Var.q3 = rVar;
            rVar.setAnimationCallback(new pm1(hw1Var, (byte) 7));
            hw1Var.q3.setTrimCallback(new pm1(hw1Var, (byte) 8));
            hw1Var.q3.setRecordingUiFrameCallback(new no6(hw1Var));
            hw1Var.q3.setClipToPadding(false);
            r rVar2 = hw1Var.q3;
            tm0 tm0Var = hw1Var.L;
            ur1 ur1Var = hw1Var.x;
            LinearLayout linearLayout = rVar2.G;
            rm0 c = tm0Var.c(linearLayout, ur1Var, false);
            c.r(am.M(6.0f));
            c.s(am.M(21.0f));
            linearLayout.setBackground(c);
            int indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = hw1Var.m1.getChildCount();
            }
            hw1Var.m1.addView(hw1Var.q3, Math.min(indexOfChild + 1, hw1Var.m1.getChildCount()), b1f.e(-1, -1, 51));
        }
        r rVar3 = hw1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                hw1Var.A0.G0();
                hw1Var.D0.O();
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

    @Override // e02
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
        CharSequence charSequence2;
        xl5 xl5Var;
        TLRPC.ChatFull chatFull;
        MediaController y = MediaController.y();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = false;
        hw1 hw1Var = this.b;
        y.N = !isEmpty || hw1Var.a0.S0();
        os1 os1Var = hw1Var.X1;
        if (os1Var == null || os1Var.getAdapter() == null) {
            charSequence2 = charSequence;
        } else {
            charSequence2 = charSequence;
            hw1Var.X1.getAdapter().U(charSequence2, hw1Var.a0.getCursorPosition(), hw1Var.M6, false, false);
        }
        gw4 gw4Var = hw1Var.b6;
        if (gw4Var != null) {
            am.r(gw4Var);
            hw1Var.b6 = null;
        }
        TLRPC.Chat chat = hw1Var.e;
        if (chat == null || ve2.m(chat)) {
            ws1 ws1Var = hw1Var.a0;
            if (ws1Var.N3 && (!ws1Var.S0() || !hw1Var.a0.P2)) {
                if (z) {
                    hw1Var.vb(charSequence2, true);
                } else {
                    hw1Var.Z4(charSequence2);
                    gw4 gw4Var2 = new gw4(this, charSequence2, false, (byte) 4);
                    hw1Var.b6 = gw4Var2;
                    am.g3(gw4Var2, am.S == null ? 3000L : 1000L);
                }
            }
        }
        gt1 gt1Var = hw1Var.ab;
        if (gt1Var != null) {
            ArrayList arrayList = gt1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((dy3) arrayList.get(i)).n = true;
            }
        }
        oc9 oc9Var = oc9.B;
        if (oc9Var != null) {
            oc9Var.l = true;
        }
        oc9 oc9Var2 = oc9.C;
        if (oc9Var2 != null) {
            oc9Var2.l = true;
        }
        if (z2) {
            return;
        }
        xl5 xl5Var2 = hw1Var.v2;
        if ((xl5Var2 != null && xl5Var2.W) || ((xl5Var = hw1Var.x2) != null && xl5Var.W)) {
            if (xl5Var2 != null) {
                xl5Var2.f(true);
            }
            xl5 xl5Var3 = hw1Var.x2;
            if (xl5Var3 != null) {
                xl5Var3.f(true);
                return;
            }
            return;
        }
        pn1 pn1Var = hw1Var.rb;
        if (rjc.D(hw1Var.f) || ((chatFull = hw1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && hw1Var.g4 == 0)) {
            z3 = true;
        }
        if (hw1Var.y2 || hw1Var.w2 || z3 || uma.L >= 3 || hw1Var.a0.S0()) {
            return;
        }
        am.r(pn1Var);
        am.g3(pn1Var, 4000L);
    }

    @Override // e02
    public final void V0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // e02
    public final boolean W0() {
        hw1 hw1Var = this.b;
        TLRPC.User user = hw1Var.f;
        return (user == null || rjc.D(user) || hw1Var.f.bot || hw1Var.h != null || hw1Var.g4 != 0) ? false : true;
    }

    @Override // e02
    public final void X1() {
        hw1 hw1Var = this.b;
        xl5 xl5Var = hw1Var.v2;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        xl5 xl5Var2 = hw1Var.x2;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
    }

    @Override // e02
    public final void Z0() {
        int i;
        hw1 hw1Var = this.b;
        Activity parentActivity = hw1Var.getParentActivity();
        i = ((e) hw1Var).currentAccount;
        long j = hw1Var.l6;
        pc7 pc7Var = hw1Var.y5;
        if (pc7Var == null) {
            pc7Var = pc7.a();
        }
        new oc7(parentActivity, i, j, pc7Var, hw1Var, hw1Var.getResourceProvider(), 0, new qm1(hw1Var, (byte) 9)).show();
    }

    @Override // e02
    public final void Z1() {
        a aVar;
        hw1 hw1Var = this.b;
        aVar = ((e) hw1Var).actionBar;
        if (aVar.o0) {
            return;
        }
        t7 t7Var = hw1Var.j0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        r6 r6Var = hw1Var.g0;
        if (r6Var != null) {
            r6Var.e(8);
        }
        xs2 xs2Var = hw1Var.f0;
        if (xs2Var != null) {
            xs2Var.b(false);
        }
    }

    @Override // e02
    public final boolean a0() {
        int i;
        hw1 hw1Var = this.b;
        if ((hw1Var.getMessagesController().v2(hw1Var.a()) && !hw1Var.x4) || (i = hw1Var.g4) == 9 || hw1Var.h4 <= 0) {
            return false;
        }
        if (i != 0) {
            return i == 3 && hw1Var.f7() == hw1Var.getUserConfig().e();
        }
        return true;
    }

    @Override // e02
    public final void a1() {
        this.b.T4();
    }

    @Override // e02
    public final void c() {
        this.b.gd();
    }

    @Override // e02
    public final void c1() {
        int i;
        int i2;
        hw1 hw1Var = this.b;
        hw1Var.j5();
        ws1 ws1Var = hw1Var.a0;
        boolean z = ws1Var.o4;
        tz1 tz1Var = ws1Var.V0;
        hw1Var.Gd.a(z && !(tz1Var != null && tz1Var.getCurrentPage() == 0), true);
        if (z) {
            Activity parentActivity = hw1Var.getParentActivity();
            i2 = ((e) hw1Var).classGuid;
            am.j3(parentActivity, i2);
            e41 e41Var = e41.x;
            if (e41Var != null && e41Var.m) {
                e41Var.b();
            }
        } else {
            Activity parentActivity2 = hw1Var.getParentActivity();
            i = ((e) hw1Var).classGuid;
            am.Y2(parentActivity2, i);
        }
        os1 os1Var = hw1Var.X1;
        float f = 0.0f;
        if (os1Var != null) {
            os1Var.animate().alpha((z || hw1Var.isInPreviewMode()) ? 0.0f : 1.0f).setInterpolator(r63.f).start();
        }
        jnb jnbVar = hw1Var.s1;
        if (jnbVar != null) {
            jnbVar.setVisibility(0);
            ViewPropertyAnimator animate = hw1Var.s1.animate();
            if (!z && !hw1Var.isInPreviewMode()) {
                f = 1.0f;
            }
            animate.alpha(f).setInterpolator(r63.f).withEndAction(new cjc((byte) 9, this, z)).start();
        }
    }

    @Override // e02
    public final void c2() {
        hw1 hw1Var = this.b;
        o51 o51Var = hw1Var.Y1;
        if (o51Var != null) {
            o51Var.U0(0, null);
        }
        hw1Var.na();
    }

    @Override // e02
    public final void d() {
        jnb jnbVar = this.b.s1;
        if (jnbVar != null) {
            jnbVar.f();
        }
    }

    @Override // e02
    public final boolean e() {
        return this.b.W4();
    }

    @Override // e02
    public final void e1(View view, CharSequence charSequence, boolean z) {
        hw1 hw1Var = this.b;
        hw1Var.xc(view, charSequence, z);
        t7 t7Var = hw1Var.j0;
        if (t7Var == null || t7Var.getVisibility() == 0) {
            return;
        }
        hw1Var.j0.setVisibility(0);
        r6 r6Var = hw1Var.g0;
        if (r6Var != null) {
            r6Var.e(8);
        }
        xs2 xs2Var = hw1Var.f0;
        if (xs2Var != null) {
            xs2Var.b(false);
        }
    }

    @Override // e02
    public final void g1(CharSequence charSequence) {
        this.b.vb(charSequence, true);
    }

    @Override // e02
    public final void h0() {
        hw1 hw1Var = this.b;
        hw1Var.N9 = true;
        qu1 qu1Var = hw1Var.D0;
        if (qu1Var != null) {
            qu1Var.F(true);
        }
    }

    @Override // e02
    public final boolean h1() {
        ea7 ea7Var;
        ga7 ga7Var = this.b.x5;
        return (ga7Var == null || (ea7Var = ga7Var.b) == null || ea7Var.e.isEmpty()) ? false : true;
    }

    @Override // e02
    public final int i() {
        return this.b.m1.J();
    }

    @Override // e02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // e02
    public final void l() {
        boolean z;
        hw1 hw1Var = this.b;
        if (hw1Var.B0 != null) {
            hw1Var.d0 = hw1Var.a0.getBackgroundTop();
        }
        os1 os1Var = hw1Var.X1;
        if (os1Var != null) {
            os1Var.getAdapter().g0 = true;
        }
        if (hw1Var.H5 != null) {
            am.g3(new jp1(this, (byte) 9), 30L);
        }
        if (hw1Var.a0.T0()) {
            hw1Var.a0.O1();
            z = true;
        } else {
            z = false;
        }
        hw1Var.a0.F1(true, true, z);
        if (hw1Var.G5 != 0) {
            hw1Var.getConnectionsManager().cancelRequest(hw1Var.G5, true);
            hw1Var.G5 = 0;
        }
        hw1Var.jd(0, true);
        hw1Var.Rc(false);
        hw1Var.Jd(false);
    }

    @Override // e02
    public final void l1() {
        int i;
        long j;
        long j2;
        hw1 hw1Var = this.b;
        i = ((e) hw1Var).currentAccount;
        fr0 b = fr0.b(i);
        long j3 = hw1Var.l6;
        long c = (int) hw1Var.c();
        ou9 ou9Var = b.a;
        LongSparseArray z = ou9Var.z(j3, c);
        if (z != null && z.size() > 0) {
            int size = z.size();
            ar0 ar0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 >= size) {
                    j = 0;
                    break;
                }
                j4 = z.keyAt(i2);
                ar0Var = (ar0) z.valueAt(i2);
                j = 0;
                if (!ar0Var.e) {
                    break;
                } else {
                    i2++;
                }
            }
            ar0 ar0Var2 = ar0Var;
            long j5 = j4;
            if (ar0Var2 != null && !ar0Var2.e) {
                Runnable runnable = ar0Var2.f;
                if (runnable != null) {
                    am.r(runnable);
                }
                b.b.G(j3, c, j5, new Object());
                if (ar0Var2.d) {
                    ar0Var2.e = true;
                    j2 = j5;
                } else {
                    ou9Var.H(j3, c, j5);
                    j2 = j5;
                    ru7 notificationCenter = b.getNotificationCenter();
                    br0 br0Var = new br0(j3, ar0Var2.b, c);
                    c = c;
                    notificationCenter.k(ru7.Q5, br0Var);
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
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new yq0((byte) 0));
            }
        }
        hw1Var.p5(true);
    }

    @Override // e02
    public final void m(float f) {
        hw1 hw1Var = this.b;
        if (f != 0.0f) {
            hw1Var.R4 = true;
        }
        hw1Var.O7();
        hw1Var.Q7();
        hw1Var.yd(false, false);
        hw1Var.m1.invalidate();
        e41 e41Var = e41.x;
        if (e41Var == null || hw1Var.fd == null) {
            return;
        }
        e41Var.l();
    }

    @Override // e02
    public final void o(boolean z) {
        int i;
        int i2;
        hw1 hw1Var = this.b;
        if (!z) {
            Activity parentActivity = hw1Var.getParentActivity();
            i = ((e) hw1Var).classGuid;
            am.Y2(parentActivity, i);
        } else {
            Activity parentActivity2 = hw1Var.getParentActivity();
            i2 = ((e) hw1Var).classGuid;
            am.j3(parentActivity2, i2);
            hw1Var.fragmentView.requestLayout();
        }
    }

    @Override // e02
    public final void o0() {
        this.b.Aa(0, false);
    }

    @Override // e02
    public final void p() {
        this.b.Bc(true, false);
    }

    @Override // e02
    public final void s() {
        jnb jnbVar = this.b.s1;
        if (jnbVar != null) {
            jnbVar.e();
        }
    }

    @Override // e02
    public final void t1() {
        int i;
        int i2;
        hw1 hw1Var = this.b;
        if (hw1Var.b8() || (i = hw1Var.g4) == 6 || i == 8) {
            return;
        }
        li7 messagesController = hw1Var.getMessagesController();
        long j = hw1Var.l6;
        long j2 = hw1Var.s4;
        i2 = ((e) hw1Var).classGuid;
        messagesController.Q4(0, i2, j, j2, null);
    }

    @Override // e02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        r24 r24Var;
        ca7 ca7Var;
        int i3;
        long c2;
        ga7 ga7Var;
        ea7 ea7Var;
        TLRPC.Message message;
        ea7 ea7Var2;
        hw1 hw1Var = this.b;
        ArrayList arrayList = hw1Var.M6;
        if (hw1Var.B0 != null) {
            hw1Var.d0 = hw1Var.a0.getBackgroundTop();
        }
        os1 os1Var = hw1Var.X1;
        if (os1Var != null && os1Var.getAdapter() != null) {
            hw1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = hw1Var.h4;
            if (i4 == -1) {
                hw1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                hw1Var.h4 = i4 + 1;
            }
            ga7 ga7Var2 = hw1Var.x5;
            if (ga7Var2 != null && (ea7Var2 = ga7Var2.b) != null && !ea7Var2.e.isEmpty()) {
                hw1Var.h4 = hw1Var.x5.b.e.size() + hw1Var.h4;
            }
            hw1Var.pd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (ga7Var = hw1Var.x5) != null && (ea7Var = ga7Var.b) != null && !ea7Var.e.isEmpty() && hw1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            hw1Var.x5.b.b(arrayList2);
            boolean z2 = arrayList2.size() > 0;
            TLRPC.Peer y1 = hw1Var.getMessagesController().y1(hw1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                ca7 ca7Var2 = (ca7) arrayList2.get(i5);
                if (ca7Var2 != null && (message = ca7Var2.k) != null && !ca7.x5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                e41 I = m41.b0(hw1Var).I(R.raw.hint_swipe_reply, jh6.M0(2131743878, null), jh6.M0(2131743877, null));
                ca9 ca9Var = ((b41) I.e).a;
                ca9Var.setScaleX(1.8f);
                ca9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (ve2.c0(hw1Var.e) && !hw1Var.x4 && (ca7Var = hw1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = ca7Var.j1;
            if (tL_forumTopic != null) {
                c2 = tL_forumTopic.id;
            } else {
                i3 = ((e) hw1Var).currentAccount;
                c2 = ca7.c2(i3, hw1Var.F5.k, true, false);
            }
            long j2 = c2;
            if (j2 != 0) {
                hw1Var.getMediaDataController().F(hw1Var.l6, j2, false);
            }
        }
        hw1Var.dc(false, null, null, null, z, i, null, false, j, true);
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null && ws1Var.getEmojiView() != null && (r24Var = hw1Var.a0.getEmojiView().U0) != null) {
            if (r24Var.e) {
                li7.s1(r24Var.a).Q4(2, 0, r24Var.b, r24Var.c, null);
            }
            r24Var.f = -1L;
        }
        if (hw1Var.getMessagesController().N3() || hw1Var.getMessagesController().J3 > 0 || hw1Var.getMessagesController().d4 >= 2 || hw1Var.getUserConfig().p() || TextUtils.isEmpty(charSequence) || arrayList == null) {
            return;
        }
        for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
            ca7 ca7Var3 = (ca7) arrayList.get(i6);
            if (ca7Var3 != null && !ca7Var3.P3() && ((ca7.R4(ca7Var3.k) || ca7Var3.h4()) && ca7Var3.k.media_unread)) {
                abc.z(ca7Var3, true);
            }
        }
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return this.b.Ka;
    }

    @Override // e02
    public final void x(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // e02
    public final void y0() {
        hw1 hw1Var = this.b;
        ifa sendMessagesHelper = hw1Var.getSendMessagesHelper();
        long j = hw1Var.l6;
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
            hw1Var.k(i4, 0, true, 0, true, 0);
        }
    }
}
