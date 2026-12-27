// default package

import android.app.Activity;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aw1 implements s12 {
    public int a;
    public final /* synthetic */ qx1 b;

    public aw1(qx1 qx1Var) {
        this.b = qx1Var;
    }

    @Override // s12
    public final void B0() {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override // s12
    public final fx1 D() {
        return this.b.I5;
    }

    @Override // s12
    public final boolean D0() {
        qx1 qx1Var = this.b;
        TLRPC.User user = qx1Var.f;
        return (user == null || nee.D(user) || qx1Var.f.bot || qx1Var.h != null || qx1Var.k4 != 0) ? false : true;
    }

    @Override // s12
    public final void E0() {
        int i;
        qx1 qx1Var = this.b;
        Activity parentActivity = qx1Var.getParentActivity();
        i = ((e) qx1Var).currentAccount;
        long j = qx1Var.q6;
        wj7 wj7Var = qx1Var.D5;
        if (wj7Var == null) {
            wj7Var = wj7.a();
        }
        new vj7(parentActivity, i, j, wj7Var, qx1Var, qx1Var.getResourceProvider(), 0, new bo1(qx1Var, (byte) 10)).show();
    }

    @Override // s12
    public final void F0() {
        this.b.Z4();
    }

    @Override // s12
    public final void G0() {
        int i;
        int i2;
        qx1 qx1Var = this.b;
        qx1Var.p5();
        du1 du1Var = qx1Var.e0;
        boolean z = du1Var.r4;
        i12 i12Var = du1Var.Y0;
        qx1Var.Od.a(z && !(i12Var != null && i12Var.getCurrentPage() == 0), true);
        if (z) {
            Activity parentActivity = qx1Var.getParentActivity();
            i2 = ((e) qx1Var).classGuid;
            an.l3(parentActivity, i2);
            p51 p51Var = p51.x;
            if (p51Var != null && p51Var.m) {
                p51Var.b();
            }
        } else {
            Activity parentActivity2 = qx1Var.getParentActivity();
            i = ((e) qx1Var).classGuid;
            an.a3(parentActivity2, i);
        }
        vt1 vt1Var = qx1Var.b2;
        float f = 0.0f;
        if (vt1Var != null) {
            vt1Var.animate().alpha((z || qx1Var.isInPreviewMode()) ? 0.0f : 1.0f).setInterpolator(c93.f).start();
        }
        vxb vxbVar = qx1Var.w1;
        if (vxbVar != null) {
            vxbVar.setVisibility(0);
            ViewPropertyAnimator animate = qx1Var.w1.animate();
            if (!z && !qx1Var.isInPreviewMode()) {
                f = 1.0f;
            }
            animate.alpha(f).setInterpolator(c93.f).withEndAction(new zde((byte) 9, this, z)).start();
        }
    }

    @Override // s12
    public final void I() {
        a aVar;
        qx1 qx1Var = this.b;
        aVar = ((e) qx1Var).actionBar;
        if (aVar.r0 || qx1Var.q8() || !TextUtils.isEmpty(qx1Var.e0.getSlowModeTimer())) {
            return;
        }
        t7 t7Var = qx1Var.n0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        r6 r6Var = qx1Var.k0;
        if (r6Var != null) {
            r6Var.e(0);
        }
        iv2 iv2Var = qx1Var.j0;
        if (iv2Var != null) {
            iv2Var.b(true);
        }
    }

    @Override // s12
    public final void I0(View view, CharSequence charSequence, boolean z) {
        qx1 qx1Var = this.b;
        qx1Var.Kc(view, charSequence, z);
        t7 t7Var = qx1Var.n0;
        if (t7Var == null || t7Var.getVisibility() == 0) {
            return;
        }
        qx1Var.n0.setVisibility(0);
        r6 r6Var = qx1Var.k0;
        if (r6Var != null) {
            r6Var.e(8);
        }
        iv2 iv2Var = qx1Var.j0;
        if (iv2Var != null) {
            iv2Var.b(false);
        }
    }

    @Override // s12
    public final void J0(CharSequence charSequence) {
        this.b.Fb(charSequence, true);
    }

    @Override // s12
    public final boolean N() {
        int i;
        qx1 qx1Var = this.b;
        if ((qx1Var.getMessagesController().z2(qx1Var.a()) && !qx1Var.B4) || (i = qx1Var.k4) == 9 || qx1Var.l4 <= 0) {
            return false;
        }
        if (i != 0) {
            return i == 3 && qx1Var.o7() == qx1Var.getUserConfig().e();
        }
        return true;
    }

    @Override // s12
    public final void S() {
        qx1 qx1Var = this.b;
        qx1Var.U9 = true;
        yv1 yv1Var = qx1Var.H0;
        if (yv1Var != null) {
            yv1Var.F(true);
        }
    }

    @Override // s12
    public final boolean U0() {
        jh7 jh7Var;
        lh7 lh7Var = this.b.C5;
        return (lh7Var == null || (jh7Var = lh7Var.b) == null || jh7Var.e.isEmpty()) ? false : true;
    }

    @Override // s12
    public final void W0() {
        int i;
        long j;
        long j2;
        qx1 qx1Var = this.b;
        i = ((e) qx1Var).currentAccount;
        qs0 b = qs0.b(i);
        long j3 = qx1Var.q6;
        long c = (int) qx1Var.c();
        h3a h3aVar = b.a;
        LongSparseArray B = h3aVar.B(j3, c);
        if (B != null && B.size() > 0) {
            int size = B.size();
            ls0 ls0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 >= size) {
                    j = 0;
                    break;
                }
                j4 = B.keyAt(i2);
                ls0Var = (ls0) B.valueAt(i2);
                j = 0;
                if (!ls0Var.e) {
                    break;
                } else {
                    i2++;
                }
            }
            ls0 ls0Var2 = ls0Var;
            long j5 = j4;
            if (ls0Var2 != null && !ls0Var2.e) {
                Runnable runnable = ls0Var2.f;
                if (runnable != null) {
                    an.r(runnable);
                }
                b.b.R(j3, c, j5, new Object());
                if (ls0Var2.d) {
                    ls0Var2.e = true;
                    j2 = j5;
                } else {
                    h3aVar.S(j3, c, j5);
                    j2 = j5;
                    q28 notificationCenter = b.getNotificationCenter();
                    ms0 ms0Var = new ms0(j3, ls0Var2.b, c);
                    c = c;
                    notificationCenter.k(q28.U5, ms0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                fad fadVar = new fad();
                fadVar.peer = b.getMessagesController().n1(j3);
                fadVar.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    fadVar.flags |= 1;
                    fadVar.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(fadVar, new js0((byte) 0));
            }
        }
        qx1Var.v5(true);
    }

    @Override // s12
    public final void X() {
        this.b.Ka(0, false);
    }

    @Override // s12
    public final void Z0() {
        int i;
        int i2;
        qx1 qx1Var = this.b;
        if (qx1Var.l8() || (i = qx1Var.k4) == 6 || i == 8) {
            return;
        }
        wp7 messagesController = qx1Var.getMessagesController();
        long j = qx1Var.q6;
        long j2 = qx1Var.w4;
        i2 = ((e) qx1Var).classGuid;
        messagesController.W4(0, i2, j, j2, null);
    }

    @Override // s12
    public final void a() {
        this.b.wd();
    }

    @Override // s12
    public final void b0() {
        qx1 qx1Var = this.b;
        xoa sendMessagesHelper = qx1Var.getSendMessagesHelper();
        long j = qx1Var.q6;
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
            qx1Var.l(i4, 0, true, 0, true, 0);
        }
    }

    @Override // s12
    public final void c() {
        vxb vxbVar = this.b.w1;
        if (vxbVar != null) {
            vxbVar.f();
        }
    }

    @Override // s12
    public final void c1() {
        vxb vxbVar = this.b.w1;
        if (vxbVar != null) {
            vxbVar.e();
        }
    }

    @Override // s12
    public final boolean d() {
        return this.b.c5();
    }

    @Override // s12
    public final void d1(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + an.M(72.0f);
        qx1 qx1Var = this.b;
        if (i < currentActionBarHeight) {
            qx1Var.w5 = false;
            if (qx1Var.w1.getVisibility() == 0) {
                qx1Var.w1.setVisibility(4);
            }
        } else {
            qx1Var.w5 = true;
            if (qx1Var.w1.getVisibility() == 4 && !qx1Var.isInPreviewMode()) {
                qx1Var.w1.setVisibility(0);
            }
        }
        qx1Var.x5 = !qx1Var.e0.Z0();
        int i2 = i + (qx1Var.e0.Z0() ? 65536 : 0);
        if (this.a != i2) {
            qx1Var.h0 = 0;
        }
        this.a = i2;
    }

    @Override // s12
    public final int e() {
        return this.b.q1.J();
    }

    @Override // s12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // s12
    public final void g() {
        boolean z;
        qx1 qx1Var = this.b;
        if (qx1Var.F0 != null) {
            qx1Var.h0 = qx1Var.e0.getBackgroundTop();
        }
        vt1 vt1Var = qx1Var.b2;
        if (vt1Var != null) {
            vt1Var.getAdapter().j0 = true;
        }
        if (qx1Var.M5 != null) {
            an.i3(new sq1(this, (byte) 10), 30L);
        }
        if (qx1Var.e0.Z0()) {
            qx1Var.e0.V1();
            z = true;
        } else {
            z = false;
        }
        qx1Var.e0.M1(true, true, z);
        if (qx1Var.L5 != 0) {
            qx1Var.getConnectionsManager().cancelRequest(qx1Var.L5, true);
            qx1Var.L5 = 0;
        }
        qx1Var.zd(0, true);
        qx1Var.fd(false);
        qx1Var.Zd(false);
    }

    @Override // s12
    public final void h(float f) {
        qx1 qx1Var = this.b;
        if (f != 0.0f) {
            qx1Var.W4 = true;
        }
        qx1Var.W7();
        qx1Var.Y7();
        qx1Var.Od(false, false);
        qx1Var.q1.invalidate();
        p51 p51Var = p51.x;
        if (p51Var == null || qx1Var.nd == null) {
            return;
        }
        p51Var.l();
    }

    @Override // s12
    public final void k(boolean z) {
        int i;
        int i2;
        qx1 qx1Var = this.b;
        if (!z) {
            Activity parentActivity = qx1Var.getParentActivity();
            i = ((e) qx1Var).classGuid;
            an.a3(parentActivity, i);
        } else {
            Activity parentActivity2 = qx1Var.getParentActivity();
            i2 = ((e) qx1Var).classGuid;
            an.l3(parentActivity2, i2);
            qx1Var.fragmentView.requestLayout();
        }
    }

    @Override // s12
    public final void l() {
        this.b.Oc(true, false);
    }

    @Override // s12
    public final void l0(int i) {
        int i2 = i == 0 ? 8 : 0;
        qx1 qx1Var = this.b;
        if (qx1Var.v3.getVisibility() != i2) {
            qx1Var.v3.setVisibility(i2);
        }
    }

    @Override // s12
    public final void m() {
        vxb vxbVar = this.b.w1;
        if (vxbVar != null) {
            vxbVar.e();
        }
    }

    @Override // s12
    public final void m1() {
        int indexOfChild;
        qx1 qx1Var = this.b;
        if (qx1Var.getParentActivity() != null) {
            if ((qx1Var.e == null && qx1Var.z8 == null) || qx1Var.fragmentView == null) {
                return;
            }
            ls5 ls5Var = qx1Var.y2;
            if ((ls5Var == null || !ls5Var.c0) && (indexOfChild = qx1Var.q1.indexOfChild(qx1Var.Y)) != -1) {
                try {
                    qx1Var.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                ls5 ls5Var2 = qx1Var.y2;
                if (ls5Var2 == null) {
                    ls5Var2 = qx1Var.D4(310.0f, 3, indexOfChild + 1, false);
                    qx1Var.y2 = ls5Var2;
                }
                TLRPC.UserFull userFull = qx1Var.z8;
                if (userFull != null && userFull.voice_messages_forbidden) {
                    ls5Var2.v(an.X2(oo6.a0(null, null, qx1Var.e0.g1 ? 2131743043 : 2131742966, qx1Var.f.first_name)));
                } else if (xg2.v(qx1Var.e) || xg2.s(qx1Var.e)) {
                    if (xg2.P(20, qx1Var.e)) {
                        qx1Var.y2.v(oo6.M0(2131749196, null));
                    } else if (xg2.P(21, qx1Var.e)) {
                        qx1Var.y2.v(oo6.M0(2131749199, null));
                    } else if (xg2.P(7, qx1Var.e)) {
                        qx1Var.y2.v(oo6.M0(2131749202, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = qx1Var.e.banned_rights;
                        if (tL_chatBannedRights == null) {
                            return;
                        }
                        boolean F1 = an.F1(tL_chatBannedRights);
                        ls5 ls5Var3 = qx1Var.y2;
                        if (F1) {
                            ls5Var3.v(oo6.M0(2131753908, null));
                        } else {
                            ls5Var3.v(oo6.a0("AttachMediaRestricted", null, 2131753909, oo6.v(qx1Var.e.banned_rights.until_date)));
                        }
                    }
                } else {
                    if (qx1Var.c5()) {
                        return;
                    }
                    boolean z = qx1Var.e0.g1;
                    ls5 ls5Var4 = qx1Var.y2;
                    TLRPC.Chat chat = qx1Var.e;
                    if (z) {
                        ls5Var4.v(xg2.L(21, chat));
                    } else {
                        ls5Var4.v(xg2.L(20, chat));
                    }
                }
                View sendButton = qx1Var.e0.getSendButton();
                View audioVideoButtonContainer = qx1Var.e0.getAudioVideoButtonContainer();
                if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                    sendButton = audioVideoButtonContainer;
                }
                qx1Var.y2.A(sendButton, true);
            }
        }
    }

    @Override // s12
    public final void n1(boolean z) {
        qx1 qx1Var = this.b;
        View view = qx1Var.P2;
        if (view != null) {
            view.setVisibility(8);
        }
        qx1Var.y5 = !z;
    }

    @Override // s12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        c74 c74Var;
        hh7 hh7Var;
        int i3;
        long i22;
        lh7 lh7Var;
        jh7 jh7Var;
        TLRPC.Message message;
        jh7 jh7Var2;
        qx1 qx1Var = this.b;
        ArrayList arrayList = qx1Var.R6;
        if (qx1Var.F0 != null) {
            qx1Var.h0 = qx1Var.e0.getBackgroundTop();
        }
        vt1 vt1Var = qx1Var.b2;
        if (vt1Var != null && vt1Var.getAdapter() != null) {
            qx1Var.b2.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = qx1Var.l4;
            if (i4 == -1) {
                qx1Var.l4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                qx1Var.l4 = i4 + 1;
            }
            lh7 lh7Var2 = qx1Var.C5;
            if (lh7Var2 != null && (jh7Var2 = lh7Var2.b) != null && !jh7Var2.e.isEmpty()) {
                qx1Var.l4 = qx1Var.C5.b.e.size() + qx1Var.l4;
            }
            qx1Var.Fd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (lh7Var = qx1Var.C5) != null && (jh7Var = lh7Var.b) != null && !jh7Var.e.isEmpty() && qx1Var.C5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            qx1Var.C5.b.b(arrayList2);
            boolean z2 = arrayList2.size() > 0;
            TLRPC.Peer C1 = qx1Var.getMessagesController().C1(qx1Var.q6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                hh7 hh7Var2 = (hh7) arrayList2.get(i5);
                if (hh7Var2 != null && (message = hh7Var2.k) != null && !hh7.J5(message.peer_id, C1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                p51 I = w51.b0(qx1Var).I(R.raw.hint_swipe_reply, oo6.M0(2131743755, null), oo6.M0(2131743754, null));
                ti9 ti9Var = ((m51) I.e).a;
                ti9Var.setScaleX(1.8f);
                ti9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (xg2.c0(qx1Var.e) && !qx1Var.B4 && (hh7Var = qx1Var.K5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = hh7Var.j1;
            if (tL_forumTopic != null) {
                i22 = tL_forumTopic.id;
            } else {
                i3 = ((e) qx1Var).currentAccount;
                i22 = hh7.i2(i3, qx1Var.K5.k, true, false);
            }
            long j2 = i22;
            if (j2 != 0) {
                qx1Var.getMediaDataController().G(qx1Var.q6, j2, false);
            }
        }
        qx1Var.pc(false, null, null, null, null, z, i, null, false, j, null, true);
        du1 du1Var = qx1Var.e0;
        if (du1Var != null && du1Var.getEmojiView() != null && (c74Var = qx1Var.e0.getEmojiView().X0) != null) {
            if (c74Var.e) {
                wp7.w1(c74Var.a).W4(2, 0, c74Var.b, c74Var.c, null);
            }
            c74Var.f = -1L;
        }
        if (qx1Var.getMessagesController().T3() || qx1Var.getMessagesController().M3 > 0 || qx1Var.getMessagesController().g4 >= 2 || qx1Var.getUserConfig().p() || TextUtils.isEmpty(charSequence) || arrayList == null) {
            return;
        }
        for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
            hh7 hh7Var3 = (hh7) arrayList.get(i6);
            if (hh7Var3 != null && !hh7Var3.a4() && ((hh7.d5(hh7Var3.k) || hh7Var3.s4()) && hh7Var3.k.media_unread)) {
                j5e.z(hh7Var3, true);
            }
        }
    }

    @Override // s12
    public final void o1(int i, int i2, int i3, long j, long j2, boolean z) {
        qx1 qx1Var = this.b;
        boolean z2 = false;
        if (qx1Var.u3 == null && CameraView.isCameraAllowed() && qx1Var.getParentActivity() != null) {
            Activity parentActivity = qx1Var.getParentActivity();
            ox1 ox1Var = qx1Var.Na;
            int i4 = o36.e;
            s sVar = new s(parentActivity, qx1Var, ox1Var, true);
            qx1Var.u3 = sVar;
            sVar.setAnimationCallback(new ao1(qx1Var, (byte) 7));
            qx1Var.u3.setTrimCallback(new ao1(qx1Var, (byte) 8));
            qx1Var.u3.setRecordingUiFrameCallback(new vv6(qx1Var));
            qx1Var.u3.setClipToPadding(false);
            s sVar2 = qx1Var.u3;
            go0 go0Var = qx1Var.P;
            dt1 dt1Var = qx1Var.x;
            pje pjeVar = sVar2.R1;
            bqd bqdVar = sVar2.h;
            rz rzVar = new rz(sVar2, dt1Var, bqdVar != null && bqdVar.a(), (byte) 5);
            eo0 c = go0Var.c(pjeVar, rzVar, false);
            sVar2.P2 = c;
            c.r(0);
            pjeVar.setGlass(sVar2.P2);
            View[] viewArr = {sVar2.M, sVar2.L, sVar2.X0};
            for (int i5 = 0; i5 < 3; i5++) {
                View view = viewArr[i5];
                eo0 c2 = go0Var.c(view, rzVar, false);
                c2.r(an.M(3.0f));
                c2.s(an.M(22.0f));
                view.setBackground(c2);
            }
            int indexOfChild = qx1Var.q1.indexOfChild(qx1Var.Y);
            if (indexOfChild < 0) {
                indexOfChild = qx1Var.q1.getChildCount();
            }
            qx1Var.q1.addView(qx1Var.u3, Math.min(indexOfChild + 1, qx1Var.q1.getChildCount()), hyg.e(-1, -1, 51));
        }
        s sVar3 = qx1Var.u3;
        if (sVar3 != null) {
            if (i == 0) {
                sVar3.O();
                qx1Var.E0.I0();
                qx1Var.H0.O();
            } else {
                if (i == 1 || i == 3 || i == 4) {
                    sVar3.K(i, i2, i3, j, j2, z);
                    return;
                }
                if (i == 2) {
                    z2 = true;
                } else if (i != 5) {
                    return;
                }
                sVar3.l(z2);
            }
        }
    }

    @Override // s12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return this.b.Qa;
    }

    @Override // s12
    public final void p1() {
        qx1 qx1Var = this.b;
        ls5 ls5Var = qx1Var.z2;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
        ls5 ls5Var2 = qx1Var.B2;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
        }
    }

    @Override // s12
    public final int r0() {
        return this.b.q1.getHeight();
    }

    @Override // s12
    public final void s(float f, int i) {
        s sVar = this.b.u3;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // s12
    public final void s1() {
        a aVar;
        qx1 qx1Var = this.b;
        aVar = ((e) qx1Var).actionBar;
        if (aVar.r0) {
            return;
        }
        t7 t7Var = qx1Var.n0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        r6 r6Var = qx1Var.k0;
        if (r6Var != null) {
            r6Var.e(8);
        }
        iv2 iv2Var = qx1Var.j0;
        if (iv2Var != null) {
            iv2Var.b(false);
        }
    }

    @Override // s12
    public final void v() {
        qx1 qx1Var = this.b;
        du1 du1Var = qx1Var.e0;
        boolean z = du1Var.r4;
        i12 i12Var = du1Var.Y0;
        boolean z2 = false;
        boolean z3 = i12Var != null && i12Var.getCurrentPage() == 0;
        bp0 bp0Var = qx1Var.Od;
        if (z && !z3) {
            z2 = true;
        }
        bp0Var.a(z2, true);
    }

    @Override // s12
    public final TL_stories.StoryItem v0() {
        return null;
    }

    @Override // s12
    public final boolean w0(long j) {
        return false;
    }

    @Override // s12
    public final void x(boolean z) {
        this.b.Oc(false, z);
    }

    @Override // s12
    public final boolean y0() {
        s sVar = this.b.u3;
        return sVar != null && sVar.z();
    }

    @Override // s12
    public final void y1() {
        qx1 qx1Var = this.b;
        y61 y61Var = qx1Var.c2;
        if (y61Var != null) {
            y61Var.U0(0, null);
        }
        qx1Var.xa();
    }

    @Override // s12
    public final void z() {
        vxb vxbVar = this.b.w1;
        if (vxbVar != null) {
            vxbVar.f();
        }
    }

    @Override // s12
    public final void z0(CharSequence charSequence, boolean z, boolean z2) {
        CharSequence charSequence2;
        ls5 ls5Var;
        TLRPC.ChatFull chatFull;
        MediaController x = MediaController.x();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = false;
        qx1 qx1Var = this.b;
        x.Q = !isEmpty || qx1Var.e0.Y0();
        vt1 vt1Var = qx1Var.b2;
        if (vt1Var == null || vt1Var.getAdapter() == null) {
            charSequence2 = charSequence;
        } else {
            charSequence2 = charSequence;
            qx1Var.b2.getAdapter().U(charSequence2, qx1Var.e0.getCursorPosition(), qx1Var.R6, false, false);
        }
        y15 y15Var = qx1Var.g6;
        if (y15Var != null) {
            an.r(y15Var);
            qx1Var.g6 = null;
        }
        TLRPC.Chat chat = qx1Var.e;
        if (chat == null || xg2.m(chat)) {
            du1 du1Var = qx1Var.e0;
            if (du1Var.Q3 && (!du1Var.Y0() || !qx1Var.e0.S2)) {
                if (z) {
                    qx1Var.Fb(charSequence2, true);
                } else {
                    qx1Var.f5(charSequence2);
                    y15 y15Var2 = new y15((Object) this, (Object) charSequence2, false, (byte) 4);
                    qx1Var.g6 = y15Var2;
                    an.i3(y15Var2, an.S == null ? 3000L : 1000L);
                }
            }
        }
        nu1 nu1Var = qx1Var.gb;
        if (nu1Var != null) {
            ArrayList arrayList = nu1Var.J;
            for (int i = 0; i < arrayList.size(); i++) {
                ((r24) arrayList.get(i)).n = true;
            }
        }
        gl9 gl9Var = gl9.B;
        if (gl9Var != null) {
            gl9Var.l = true;
        }
        gl9 gl9Var2 = gl9.C;
        if (gl9Var2 != null) {
            gl9Var2.l = true;
        }
        if (z2) {
            return;
        }
        ls5 ls5Var2 = qx1Var.z2;
        if ((ls5Var2 != null && ls5Var2.c0) || ((ls5Var = qx1Var.B2) != null && ls5Var.c0)) {
            if (ls5Var2 != null) {
                ls5Var2.f(true);
            }
            ls5 ls5Var3 = qx1Var.B2;
            if (ls5Var3 != null) {
                ls5Var3.f(true);
                return;
            }
            return;
        }
        qo1 qo1Var = qx1Var.xb;
        if (nee.D(qx1Var.f) || ((chatFull = qx1Var.y8) != null && chatFull.slowmode_next_send_date > 0 && qx1Var.k4 == 0)) {
            z3 = true;
        }
        if (qx1Var.C2 || qx1Var.A2 || z3 || pwa.K >= 3 || qx1Var.e0.Y0()) {
            return;
        }
        an.r(qo1Var);
        an.i3(qo1Var, 4000L);
    }
}
