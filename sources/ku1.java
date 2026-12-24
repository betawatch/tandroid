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
import org.telegram.tlgen.TLMethod_messages_setTyping;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ku1 implements xz1 {
    public int a;
    public final /* synthetic */ zv1 b;

    public ku1(zv1 zv1Var) {
        this.b = zv1Var;
    }

    @Override // xz1
    public final void A(boolean z) {
        this.b.Bc(false, z);
    }

    @Override // xz1
    public final boolean C0() {
        b0a b0aVar;
        r rVar = this.b.r3;
        if (rVar == null || (b0aVar = rVar.S) == null) {
            return false;
        }
        int i = b0aVar.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // xz1
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        CharSequence charSequence2;
        in5 in5Var;
        TLRPC.ChatFull chatFull;
        MediaController y = MediaController.y();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = false;
        zv1 zv1Var = this.b;
        y.N = !isEmpty || zv1Var.b0.T0();
        hs1 hs1Var = zv1Var.Y1;
        if (hs1Var == null || hs1Var.getAdapter() == null) {
            charSequence2 = charSequence;
        } else {
            charSequence2 = charSequence;
            zv1Var.Y1.getAdapter().U(charSequence2, zv1Var.b0.getCursorPosition(), zv1Var.N6, false, false);
        }
        dx4 dx4Var = zv1Var.c6;
        if (dx4Var != null) {
            bm.r(dx4Var);
            zv1Var.c6 = null;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || bf2.m(chat)) {
            ps1 ps1Var = zv1Var.b0;
            if (ps1Var.N3 && (!ps1Var.T0() || !zv1Var.b0.P2)) {
                if (z) {
                    zv1Var.tb(charSequence2, true);
                } else {
                    zv1Var.X4(charSequence2);
                    dx4 dx4Var2 = new dx4(this, charSequence2, false, (byte) 4);
                    zv1Var.c6 = dx4Var2;
                    bm.h3(dx4Var2, bm.S == null ? 3000L : 1000L);
                }
            }
        }
        zs1 zs1Var = zv1Var.bb;
        if (zs1Var != null) {
            ArrayList arrayList = zs1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((vy3) arrayList.get(i)).n = true;
            }
        }
        rf9 rf9Var = rf9.B;
        if (rf9Var != null) {
            rf9Var.l = true;
        }
        rf9 rf9Var2 = rf9.C;
        if (rf9Var2 != null) {
            rf9Var2.l = true;
        }
        if (z2) {
            return;
        }
        in5 in5Var2 = zv1Var.w2;
        if ((in5Var2 != null && in5Var2.W) || ((in5Var = zv1Var.y2) != null && in5Var.W)) {
            if (in5Var2 != null) {
                in5Var2.f(true);
            }
            in5 in5Var3 = zv1Var.y2;
            if (in5Var3 != null) {
                in5Var3.f(true);
                return;
            }
            return;
        }
        an1 an1Var = zv1Var.sb;
        if (moc.D(zv1Var.f) || ((chatFull = zv1Var.u8) != null && chatFull.slowmode_next_send_date > 0 && zv1Var.h4 == 0)) {
            z3 = true;
        }
        if (zv1Var.z2 || zv1Var.x2 || z3 || hqa.K >= 3 || zv1Var.b0.T0()) {
            return;
        }
        bm.r(an1Var);
        bm.h3(an1Var, 4000L);
    }

    @Override // xz1
    public final void E0() {
        r rVar = this.b.r3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // xz1
    public final void F() {
        nrb nrbVar = this.b.t1;
        if (nrbVar != null) {
            nrbVar.f();
        }
    }

    @Override // xz1
    public final boolean F0() {
        zv1 zv1Var = this.b;
        TLRPC.User user = zv1Var.f;
        return (user == null || moc.D(user) || zv1Var.f.bot || zv1Var.h != null || zv1Var.h4 != 0) ? false : true;
    }

    @Override // xz1
    public final void H1() {
        zv1 zv1Var = this.b;
        l51 l51Var = zv1Var.Z1;
        if (l51Var != null) {
            l51Var.U0(0, null);
        }
        zv1Var.la();
    }

    @Override // xz1
    public final ov1 I() {
        return this.b.E5;
    }

    @Override // xz1
    public final void I0() {
        int i;
        zv1 zv1Var = this.b;
        Activity parentActivity = zv1Var.getParentActivity();
        i = ((e) zv1Var).currentAccount;
        long j = zv1Var.m6;
        te7 te7Var = zv1Var.z5;
        if (te7Var == null) {
            te7Var = te7.a();
        }
        new se7(parentActivity, i, j, te7Var, zv1Var, zv1Var.getResourceProvider(), 0, new lm1(zv1Var, (byte) 9)).show();
    }

    @Override // xz1
    public final void J() {
        a aVar;
        zv1 zv1Var = this.b;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.o0 || zv1Var.e8() || !TextUtils.isEmpty(zv1Var.b0.getSlowModeTimer())) {
            return;
        }
        t7 t7Var = zv1Var.k0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        r6 r6Var = zv1Var.h0;
        if (r6Var != null) {
            r6Var.e(0);
        }
        ht2 ht2Var = zv1Var.g0;
        if (ht2Var != null) {
            ht2Var.b(true);
        }
    }

    @Override // xz1
    public final void K0() {
        this.b.R4();
    }

    @Override // xz1
    public final boolean M() {
        int i;
        zv1 zv1Var = this.b;
        if ((zv1Var.getMessagesController().w2(zv1Var.a()) && !zv1Var.y4) || (i = zv1Var.h4) == 9 || zv1Var.i4 <= 0) {
            return false;
        }
        if (i != 0) {
            return i == 3 && zv1Var.d7() == zv1Var.getUserConfig().e();
        }
        return true;
    }

    @Override // xz1
    public final void M0() {
        int i;
        int i2;
        zv1 zv1Var = this.b;
        zv1Var.h5();
        ps1 ps1Var = zv1Var.b0;
        boolean z = ps1Var.o4;
        mz1 mz1Var = ps1Var.V0;
        zv1Var.Id.a(z && !(mz1Var != null && mz1Var.getCurrentPage() == 0), true);
        if (z) {
            Activity parentActivity = zv1Var.getParentActivity();
            i2 = ((e) zv1Var).classGuid;
            bm.k3(parentActivity, i2);
            b41 b41Var = b41.x;
            if (b41Var != null && b41Var.m) {
                b41Var.b();
            }
        } else {
            Activity parentActivity2 = zv1Var.getParentActivity();
            i = ((e) zv1Var).classGuid;
            bm.Z2(parentActivity2, i);
        }
        hs1 hs1Var = zv1Var.Y1;
        float f = 0.0f;
        if (hs1Var != null) {
            hs1Var.animate().alpha((z || zv1Var.isInPreviewMode()) ? 0.0f : 1.0f).setInterpolator(a73.f).start();
        }
        nrb nrbVar = zv1Var.t1;
        if (nrbVar != null) {
            nrbVar.setVisibility(0);
            ViewPropertyAnimator animate = zv1Var.t1.animate();
            if (!z && !zv1Var.isInPreviewMode()) {
                f = 1.0f;
            }
            animate.alpha(f).setInterpolator(a73.f).withEndAction(new ync((byte) 9, this, z)).start();
        }
    }

    @Override // xz1
    public final void N0(View view, CharSequence charSequence, boolean z) {
        zv1 zv1Var = this.b;
        zv1Var.xc(view, charSequence, z);
        t7 t7Var = zv1Var.k0;
        if (t7Var == null || t7Var.getVisibility() == 0) {
            return;
        }
        zv1Var.k0.setVisibility(0);
        r6 r6Var = zv1Var.h0;
        if (r6Var != null) {
            r6Var.e(8);
        }
        ht2 ht2Var = zv1Var.g0;
        if (ht2Var != null) {
            ht2Var.b(false);
        }
    }

    @Override // xz1
    public final void O0(CharSequence charSequence) {
        this.b.tb(charSequence, true);
    }

    @Override // xz1
    public final void Q() {
        zv1 zv1Var = this.b;
        zv1Var.P9 = true;
        iu1 iu1Var = zv1Var.E0;
        if (iu1Var != null) {
            iu1Var.F(true);
        }
    }

    @Override // xz1
    public final void R() {
        this.b.ya(0, false);
    }

    @Override // xz1
    public final void T() {
        zv1 zv1Var = this.b;
        pia sendMessagesHelper = zv1Var.getSendMessagesHelper();
        long j = zv1Var.m6;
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
            zv1Var.k(i4, 0, true, 0, true, 0);
        }
    }

    @Override // xz1
    public final boolean W0() {
        hc7 hc7Var;
        jc7 jc7Var = this.b.y5;
        return (jc7Var == null || (hc7Var = jc7Var.b) == null || hc7Var.e.isEmpty()) ? false : true;
    }

    @Override // xz1
    public final void c() {
        this.b.id();
    }

    @Override // xz1
    public final void d() {
        nrb nrbVar = this.b.t1;
        if (nrbVar != null) {
            nrbVar.f();
        }
    }

    @Override // xz1
    public final void d1() {
        int i;
        long j;
        long j2;
        zv1 zv1Var = this.b;
        i = ((e) zv1Var).currentAccount;
        dr0 b = dr0.b(i);
        long j3 = zv1Var.m6;
        long c = (int) zv1Var.c();
        vx9 vx9Var = b.a;
        LongSparseArray Z = vx9Var.Z(j3, c);
        if (Z != null && Z.size() > 0) {
            int size = Z.size();
            yq0 yq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 >= size) {
                    j = 0;
                    break;
                }
                j4 = Z.keyAt(i2);
                yq0Var = (yq0) Z.valueAt(i2);
                j = 0;
                if (!yq0Var.e) {
                    break;
                } else {
                    i2++;
                }
            }
            yq0 yq0Var2 = yq0Var;
            long j5 = j4;
            if (yq0Var2 != null && !yq0Var2.e) {
                Runnable runnable = yq0Var2.f;
                if (runnable != null) {
                    bm.r(runnable);
                }
                b.b.e0(j3, c, j5, new Object());
                if (yq0Var2.d) {
                    yq0Var2.e = true;
                    j2 = j5;
                } else {
                    vx9Var.h0(j3, c, j5);
                    j2 = j5;
                    xw7 notificationCenter = b.getNotificationCenter();
                    zq0 zq0Var = new zq0(j3, yq0Var2.b, c);
                    c = c;
                    notificationCenter.k(xw7.T5, zq0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                TLMethod_messages_setTyping tLMethod_messages_setTyping = new TLMethod_messages_setTyping();
                tLMethod_messages_setTyping.peer = b.getMessagesController().l1(j3);
                tLMethod_messages_setTyping.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tLMethod_messages_setTyping.flags |= 1;
                    tLMethod_messages_setTyping.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tLMethod_messages_setTyping, new wq0((byte) 0));
            }
        }
        zv1Var.n5(true);
    }

    @Override // xz1
    public final boolean f() {
        return this.b.U4();
    }

    @Override // xz1
    public final int g() {
        return this.b.n1.J();
    }

    @Override // xz1
    public final TLRPC.Peer h() {
        return null;
    }

    @Override // xz1
    public final void h1() {
        int i;
        int i2;
        zv1 zv1Var = this.b;
        if (zv1Var.Z7() || (i = zv1Var.h4) == 6 || i == 8) {
            return;
        }
        pk7 messagesController = zv1Var.getMessagesController();
        long j = zv1Var.m6;
        long j2 = zv1Var.t4;
        i2 = ((e) zv1Var).classGuid;
        messagesController.S4(0, i2, j, j2, null);
    }

    @Override // xz1
    public final void j0(int i) {
        int i2 = i == 0 ? 8 : 0;
        zv1 zv1Var = this.b;
        if (zv1Var.s3.getVisibility() != i2) {
            zv1Var.s3.setVisibility(i2);
        }
    }

    @Override // xz1
    public final void k1() {
        nrb nrbVar = this.b.t1;
        if (nrbVar != null) {
            nrbVar.e();
        }
    }

    @Override // xz1
    public final void l() {
        boolean z;
        zv1 zv1Var = this.b;
        if (zv1Var.C0 != null) {
            zv1Var.e0 = zv1Var.b0.getBackgroundTop();
        }
        hs1 hs1Var = zv1Var.Y1;
        if (hs1Var != null) {
            hs1Var.getAdapter().g0 = true;
        }
        if (zv1Var.I5 != null) {
            bm.h3(new ep1(this, (byte) 9), 30L);
        }
        if (zv1Var.b0.U0()) {
            zv1Var.b0.P1();
            z = true;
        } else {
            z = false;
        }
        zv1Var.b0.G1(true, true, z);
        if (zv1Var.H5 != 0) {
            zv1Var.getConnectionsManager().cancelRequest(zv1Var.H5, true);
            zv1Var.H5 = 0;
        }
        zv1Var.ld(0, true);
        zv1Var.Sc(false);
        zv1Var.Ld(false);
    }

    @Override // xz1
    public final void l1(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + bm.M(72.0f);
        zv1 zv1Var = this.b;
        if (i < currentActionBarHeight) {
            zv1Var.s5 = false;
            if (zv1Var.t1.getVisibility() == 0) {
                zv1Var.t1.setVisibility(4);
            }
        } else {
            zv1Var.s5 = true;
            if (zv1Var.t1.getVisibility() == 4 && !zv1Var.isInPreviewMode()) {
                zv1Var.t1.setVisibility(0);
            }
        }
        zv1Var.t5 = !zv1Var.b0.U0();
        int i2 = i + (zv1Var.b0.U0() ? 65536 : 0);
        if (this.a != i2) {
            zv1Var.e0 = 0;
        }
        this.a = i2;
    }

    @Override // xz1
    public final void m(float f) {
        zv1 zv1Var = this.b;
        if (f != 0.0f) {
            zv1Var.S4 = true;
        }
        zv1Var.L7();
        zv1Var.N7();
        zv1Var.Ad(false, false);
        zv1Var.n1.invalidate();
        b41 b41Var = b41.x;
        if (b41Var == null || zv1Var.hd == null) {
            return;
        }
        b41Var.l();
    }

    @Override // xz1
    public final int m0() {
        return this.b.n1.getHeight();
    }

    @Override // xz1
    public final void m1() {
        int indexOfChild;
        zv1 zv1Var = this.b;
        if (zv1Var.getParentActivity() != null) {
            if ((zv1Var.e == null && zv1Var.v8 == null) || zv1Var.fragmentView == null) {
                return;
            }
            in5 in5Var = zv1Var.v2;
            if ((in5Var == null || !in5Var.W) && (indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V)) != -1) {
                try {
                    zv1Var.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                in5 in5Var2 = zv1Var.v2;
                if (in5Var2 == null) {
                    in5Var2 = zv1Var.w4(310.0f, 3, indexOfChild + 1, false);
                    zv1Var.v2 = in5Var2;
                }
                TLRPC.UserFull userFull = zv1Var.v8;
                if (userFull != null && userFull.voice_messages_forbidden) {
                    in5Var2.u(bm.W2(wi6.a0(null, null, zv1Var.b0.d1 ? 2131743071 : 2131742994, zv1Var.f.first_name)));
                } else if (bf2.v(zv1Var.e) || bf2.s(zv1Var.e)) {
                    if (bf2.P(20, zv1Var.e)) {
                        zv1Var.v2.u(wi6.M0(2131749226, null));
                    } else if (bf2.P(21, zv1Var.e)) {
                        zv1Var.v2.u(wi6.M0(2131749229, null));
                    } else if (bf2.P(7, zv1Var.e)) {
                        zv1Var.v2.u(wi6.M0(2131749232, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = zv1Var.e.banned_rights;
                        if (tL_chatBannedRights == null) {
                            return;
                        }
                        boolean F1 = bm.F1(tL_chatBannedRights);
                        in5 in5Var3 = zv1Var.v2;
                        if (F1) {
                            in5Var3.u(wi6.M0(2131753940, null));
                        } else {
                            in5Var3.u(wi6.a0("AttachMediaRestricted", null, 2131753941, wi6.v(zv1Var.e.banned_rights.until_date)));
                        }
                    }
                } else {
                    if (zv1Var.U4()) {
                        return;
                    }
                    boolean z = zv1Var.b0.d1;
                    in5 in5Var4 = zv1Var.v2;
                    TLRPC.Chat chat = zv1Var.e;
                    if (z) {
                        in5Var4.u(bf2.L(21, chat));
                    } else {
                        in5Var4.u(bf2.L(20, chat));
                    }
                }
                View sendButton = zv1Var.b0.getSendButton();
                View audioVideoButtonContainer = zv1Var.b0.getAudioVideoButtonContainer();
                if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                    sendButton = audioVideoButtonContainer;
                }
                zv1Var.v2.z(sendButton, true);
            }
        }
    }

    @Override // xz1
    public final void n(boolean z) {
        int i;
        int i2;
        zv1 zv1Var = this.b;
        if (!z) {
            Activity parentActivity = zv1Var.getParentActivity();
            i = ((e) zv1Var).classGuid;
            bm.Z2(parentActivity, i);
        } else {
            Activity parentActivity2 = zv1Var.getParentActivity();
            i2 = ((e) zv1Var).classGuid;
            bm.k3(parentActivity2, i2);
            zv1Var.fragmentView.requestLayout();
        }
    }

    @Override // xz1
    public final void n1(boolean z) {
        zv1 zv1Var = this.b;
        View view = zv1Var.M2;
        if (view != null) {
            view.setVisibility(8);
        }
        zv1Var.u5 = !z;
    }

    @Override // xz1
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override // xz1
    public final void p() {
        this.b.Bc(true, false);
    }

    @Override // xz1
    public final void s() {
        nrb nrbVar = this.b.t1;
        if (nrbVar != null) {
            nrbVar.e();
        }
    }

    @Override // xz1
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
        h34 h34Var;
        fc7 fc7Var;
        int i3;
        long f2;
        jc7 jc7Var;
        hc7 hc7Var;
        TLRPC.Message message;
        hc7 hc7Var2;
        zv1 zv1Var = this.b;
        ArrayList arrayList = zv1Var.N6;
        if (zv1Var.C0 != null) {
            zv1Var.e0 = zv1Var.b0.getBackgroundTop();
        }
        hs1 hs1Var = zv1Var.Y1;
        if (hs1Var != null && hs1Var.getAdapter() != null) {
            zv1Var.Y1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = zv1Var.i4;
            if (i4 == -1) {
                zv1Var.i4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                zv1Var.i4 = i4 + 1;
            }
            jc7 jc7Var2 = zv1Var.y5;
            if (jc7Var2 != null && (hc7Var2 = jc7Var2.b) != null && !hc7Var2.e.isEmpty()) {
                zv1Var.i4 = zv1Var.y5.b.e.size() + zv1Var.i4;
            }
            zv1Var.rd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (jc7Var = zv1Var.y5) != null && (hc7Var = jc7Var.b) != null && !hc7Var.e.isEmpty() && zv1Var.y5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            zv1Var.y5.b.b(arrayList2);
            boolean z2 = arrayList2.size() > 0;
            TLRPC.Peer A1 = zv1Var.getMessagesController().A1(zv1Var.m6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                fc7 fc7Var2 = (fc7) arrayList2.get(i5);
                if (fc7Var2 != null && (message = fc7Var2.k) != null && !fc7.H5(message.peer_id, A1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                b41 I = j41.b0(zv1Var).I(R.raw.hint_swipe_reply, wi6.M0(2131743783, null), wi6.M0(2131743782, null));
                fd9 fd9Var = ((y31) I.e).a;
                fd9Var.setScaleX(1.8f);
                fd9Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (bf2.c0(zv1Var.e) && !zv1Var.y4 && (fc7Var = zv1Var.G5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = fc7Var.j1;
            if (tL_forumTopic != null) {
                f2 = tL_forumTopic.id;
            } else {
                i3 = ((e) zv1Var).currentAccount;
                f2 = fc7.f2(i3, zv1Var.G5.k, true, false);
            }
            long j2 = f2;
            if (j2 != 0) {
                zv1Var.getMediaDataController().G(zv1Var.m6, j2, false);
            }
        }
        zv1Var.dc(false, null, null, null, z, i, null, false, j, true);
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null && ps1Var.getEmojiView() != null && (h34Var = zv1Var.b0.getEmojiView().U0) != null) {
            if (h34Var.e) {
                pk7.u1(h34Var.a).S4(2, 0, h34Var.b, h34Var.c, null);
            }
            h34Var.f = -1L;
        }
        if (zv1Var.getMessagesController().P3() || zv1Var.getMessagesController().J3 > 0 || zv1Var.getMessagesController().d4 >= 2 || zv1Var.getUserConfig().p() || TextUtils.isEmpty(charSequence) || arrayList == null) {
            return;
        }
        for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
            fc7 fc7Var3 = (fc7) arrayList.get(i6);
            if (fc7Var3 != null && !fc7Var3.Y3() && ((fc7.b5(fc7Var3.k) || fc7Var3.q4()) && fc7Var3.k.media_unread)) {
                tfc.z(fc7Var3, true);
            }
        }
    }

    @Override // xz1
    public final boolean u0(long j) {
        return false;
    }

    @Override // xz1
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
        zv1 zv1Var = this.b;
        boolean z2 = false;
        if (zv1Var.r3 == null && CameraView.isCameraAllowed() && zv1Var.getParentActivity() != null) {
            Activity parentActivity = zv1Var.getParentActivity();
            xv1 xv1Var = zv1Var.Ia;
            int i4 = zx5.e;
            r rVar = new r(parentActivity, zv1Var, xv1Var, true);
            zv1Var.r3 = rVar;
            rVar.setAnimationCallback(new km1(zv1Var, (byte) 7));
            zv1Var.r3.setTrimCallback(new km1(zv1Var, (byte) 8));
            zv1Var.r3.setRecordingUiFrameCallback(new cq6(zv1Var, (byte) 14));
            zv1Var.r3.setClipToPadding(false);
            r rVar2 = zv1Var.r3;
            sm0 sm0Var = zv1Var.M;
            mr1 mr1Var = zv1Var.x;
            LinearLayout linearLayout = rVar2.G;
            qm0 c = sm0Var.c(linearLayout, mr1Var, false);
            c.r(bm.M(6.0f));
            c.s(bm.M(21.0f));
            linearLayout.setBackground(c);
            int indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V);
            if (indexOfChild < 0) {
                indexOfChild = zv1Var.n1.getChildCount();
            }
            zv1Var.n1.addView(zv1Var.r3, Math.min(indexOfChild + 1, zv1Var.n1.getChildCount()), o6f.e(-1, -1, 51));
        }
        r rVar3 = zv1Var.r3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                zv1Var.B0.I0();
                zv1Var.E0.O();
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

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers v() {
        return this.b.La;
    }

    @Override // xz1
    public final void w1() {
        zv1 zv1Var = this.b;
        in5 in5Var = zv1Var.w2;
        if (in5Var != null) {
            in5Var.f(true);
        }
        in5 in5Var2 = zv1Var.y2;
        if (in5Var2 != null) {
            in5Var2.f(true);
        }
    }

    @Override // xz1
    public final void x(float f, int i) {
        r rVar = this.b.r3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // xz1
    public final void y() {
        zv1 zv1Var = this.b;
        ps1 ps1Var = zv1Var.b0;
        boolean z = ps1Var.o4;
        mz1 mz1Var = ps1Var.V0;
        boolean z2 = false;
        boolean z3 = mz1Var != null && mz1Var.getCurrentPage() == 0;
        mn0 mn0Var = zv1Var.Id;
        if (z && !z3) {
            z2 = true;
        }
        mn0Var.a(z2, true);
    }

    @Override // xz1
    public final void z1() {
        a aVar;
        zv1 zv1Var = this.b;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.o0) {
            return;
        }
        t7 t7Var = zv1Var.k0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        r6 r6Var = zv1Var.h0;
        if (r6Var != null) {
            r6Var.e(8);
        }
        ht2 ht2Var = zv1Var.g0;
        if (ht2Var != null) {
            ht2Var.b(false);
        }
    }
}
