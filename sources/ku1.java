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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ku1 implements xz1 {
    public int a;
    public final /* synthetic */ zv1 b;

    public ku1(zv1 zv1Var) {
        this.b = zv1Var;
    }

    @Override // xz1
    public final void B() {
        zv1 zv1Var = this.b;
        ns1 ns1Var = zv1Var.a0;
        boolean z = ns1Var.o4;
        mz1 mz1Var = ns1Var.V0;
        boolean z2 = false;
        boolean z3 = mz1Var != null && mz1Var.getCurrentPage() == 0;
        fn0 fn0Var = zv1Var.wd;
        if (z && !z3) {
            z2 = true;
        }
        fn0Var.a(z2, true);
    }

    @Override // xz1
    public final void B1() {
        aib aibVar = this.b.s1;
        if (aibVar != null) {
            aibVar.e();
        }
    }

    @Override // xz1
    public final void C(boolean z) {
        this.b.Ac(false, z);
    }

    @Override // xz1
    public final void C1(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + hm.L(72.0f);
        zv1 zv1Var = this.b;
        if (i < currentActionBarHeight) {
            zv1Var.r5 = false;
            if (zv1Var.s1.getVisibility() == 0) {
                zv1Var.s1.setVisibility(4);
            }
        } else {
            zv1Var.r5 = true;
            if (zv1Var.s1.getVisibility() == 4 && !zv1Var.isInPreviewMode()) {
                zv1Var.s1.setVisibility(0);
            }
        }
        zv1Var.s5 = !zv1Var.a0.V0();
        int i2 = i + (zv1Var.a0.V0() ? 65536 : 0);
        if (this.a != i2) {
            zv1Var.d0 = 0;
        }
        this.a = i2;
    }

    @Override // xz1
    public final void D1() {
        int indexOfChild;
        zv1 zv1Var = this.b;
        if (zv1Var.getParentActivity() != null) {
            if ((zv1Var.e == null && zv1Var.s8 == null) || zv1Var.fragmentView == null) {
                return;
            }
            ei5 ei5Var = zv1Var.u2;
            if ((ei5Var == null || !ei5Var.W) && (indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U)) != -1) {
                try {
                    zv1Var.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                ei5 ei5Var2 = zv1Var.u2;
                if (ei5Var2 == null) {
                    ei5Var2 = zv1Var.x4(310.0f, 3, indexOfChild + 1, false);
                    zv1Var.u2 = ei5Var2;
                }
                TLRPC.UserFull userFull = zv1Var.s8;
                if (userFull != null && userFull.voice_messages_forbidden) {
                    ei5Var2.u(hm.S2(nd6.a0(null, null, zv1Var.a0.d1 ? 2131743217 : 2131743140, zv1Var.f.first_name)));
                } else if (de2.v(zv1Var.e) || de2.s(zv1Var.e)) {
                    if (de2.P(20, zv1Var.e)) {
                        zv1Var.u2.u(nd6.M0(2131749276, null));
                    } else if (de2.P(21, zv1Var.e)) {
                        zv1Var.u2.u(nd6.M0(2131749279, null));
                    } else if (de2.P(7, zv1Var.e)) {
                        zv1Var.u2.u(nd6.M0(2131749282, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = zv1Var.e.banned_rights;
                        if (tL_chatBannedRights == null) {
                            return;
                        }
                        boolean B1 = hm.B1(tL_chatBannedRights);
                        ei5 ei5Var3 = zv1Var.u2;
                        if (B1) {
                            ei5Var3.u(nd6.M0(2131753916, null));
                        } else {
                            ei5Var3.u(nd6.a0("AttachMediaRestricted", null, 2131753917, nd6.v(zv1Var.e.banned_rights.until_date)));
                        }
                    }
                } else {
                    if (zv1Var.V4()) {
                        return;
                    }
                    boolean z = zv1Var.a0.d1;
                    ei5 ei5Var4 = zv1Var.u2;
                    TLRPC.Chat chat = zv1Var.e;
                    if (z) {
                        ei5Var4.u(de2.L(21, chat));
                    } else {
                        ei5Var4.u(de2.L(20, chat));
                    }
                }
                View sendButton = zv1Var.a0.getSendButton();
                View audioVideoButtonContainer = zv1Var.a0.getAudioVideoButtonContainer();
                if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                    sendButton = audioVideoButtonContainer;
                }
                zv1Var.u2.y(sendButton, true);
            }
        }
    }

    @Override // xz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // xz1
    public final void E1(boolean z) {
        zv1 zv1Var = this.b;
        View view = zv1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        zv1Var.t5 = !z;
    }

    @Override // xz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // xz1
    public final boolean H0() {
        as9 as9Var;
        r rVar = this.b.q3;
        if (rVar == null || (as9Var = rVar.S) == null) {
            return false;
        }
        int i = as9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // xz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        zv1 zv1Var = this.b;
        boolean z2 = false;
        if (zv1Var.q3 == null && CameraView.isCameraAllowed() && zv1Var.getParentActivity() != null) {
            Activity parentActivity = zv1Var.getParentActivity();
            xv1 xv1Var = zv1Var.Ca;
            int i4 = xs5.e;
            r rVar = new r(parentActivity, zv1Var, xv1Var, true);
            zv1Var.q3 = rVar;
            rVar.setAnimationCallback(new em1(zv1Var, (byte) 7));
            zv1Var.q3.setTrimCallback(new em1(zv1Var, (byte) 8));
            zv1Var.q3.setRecordingUiFrameCallback(new rk6(zv1Var, (byte) 16));
            zv1Var.q3.setClipToPadding(false);
            r rVar2 = zv1Var.q3;
            lm0 lm0Var = zv1Var.L;
            kr1 kr1Var = zv1Var.x;
            LinearLayout linearLayout = rVar2.G;
            jm0 c = lm0Var.c(linearLayout, kr1Var, false);
            c.r(hm.L(6.0f));
            c.s(hm.L(21.0f));
            linearLayout.setBackground(c);
            int indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = zv1Var.m1.getChildCount();
            }
            zv1Var.m1.addView(zv1Var.q3, Math.min(indexOfChild + 1, zv1Var.m1.getChildCount()), dve.e(-1, -1, 51));
        }
        r rVar3 = zv1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                zv1Var.A0.E0();
                zv1Var.D0.O();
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
    public final void I() {
        aib aibVar = this.b.s1;
        if (aibVar != null) {
            aibVar.f();
        }
    }

    @Override // xz1
    public final ov1 J() {
        return this.b.D5;
    }

    @Override // xz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        CharSequence charSequence2;
        ei5 ei5Var;
        TLRPC.ChatFull chatFull;
        MediaController z3 = MediaController.z();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z4 = false;
        zv1 zv1Var = this.b;
        z3.N = !isEmpty || zv1Var.a0.U0();
        fs1 fs1Var = zv1Var.X1;
        if (fs1Var == null || fs1Var.getAdapter() == null) {
            charSequence2 = charSequence;
        } else {
            charSequence2 = charSequence;
            zv1Var.X1.getAdapter().U(charSequence2, zv1Var.a0.getCursorPosition(), zv1Var.M6, false, false);
        }
        zt4 zt4Var = zv1Var.b6;
        if (zt4Var != null) {
            hm.r(zt4Var);
            zv1Var.b6 = null;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || de2.m(chat)) {
            ns1 ns1Var = zv1Var.a0;
            if (ns1Var.N3 && (!ns1Var.U0() || !zv1Var.a0.P2)) {
                if (z) {
                    zv1Var.ub(charSequence2, true);
                } else {
                    zv1Var.Y4(charSequence2);
                    zt4 zt4Var2 = new zt4(this, charSequence2, false, (byte) 4);
                    zv1Var.b6 = zt4Var2;
                    hm.d3(zt4Var2, hm.S == null ? 3000L : 1000L);
                }
            }
        }
        ys1 ys1Var = zv1Var.Va;
        if (ys1Var != null) {
            ArrayList arrayList = ys1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((xw3) arrayList.get(i)).n = true;
            }
        }
        h79 h79Var = h79.B;
        if (h79Var != null) {
            h79Var.l = true;
        }
        h79 h79Var2 = h79.C;
        if (h79Var2 != null) {
            h79Var2.l = true;
        }
        if (z2) {
            return;
        }
        ei5 ei5Var2 = zv1Var.v2;
        if ((ei5Var2 != null && ei5Var2.W) || ((ei5Var = zv1Var.x2) != null && ei5Var.W)) {
            if (ei5Var2 != null) {
                ei5Var2.f(true);
            }
            ei5 ei5Var3 = zv1Var.x2;
            if (ei5Var3 != null) {
                ei5Var3.f(true);
                return;
            }
            return;
        }
        hn1 hn1Var = zv1Var.mb;
        if (nec.D(zv1Var.f) || ((chatFull = zv1Var.r8) != null && chatFull.slowmode_next_send_date > 0 && zv1Var.g4 == 0)) {
            z4 = true;
        }
        if (zv1Var.y2 || zv1Var.w2 || z4 || rha.L >= 3 || zv1Var.a0.U0()) {
            return;
        }
        hm.r(hn1Var);
        hm.d3(hn1Var, 4000L);
    }

    @Override // xz1
    public final void O1() {
        zv1 zv1Var = this.b;
        ei5 ei5Var = zv1Var.v2;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        ei5 ei5Var2 = zv1Var.x2;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
    }

    @Override // xz1
    public final void P1() {
        a aVar;
        zv1 zv1Var = this.b;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.o0) {
            return;
        }
        r7 r7Var = zv1Var.j0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        q6 q6Var = zv1Var.g0;
        if (q6Var != null) {
            q6Var.e(8);
        }
        es2 es2Var = zv1Var.f0;
        if (es2Var != null) {
            es2Var.b(false);
        }
    }

    @Override // xz1
    public final void R() {
        a aVar;
        zv1 zv1Var = this.b;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.o0 || zv1Var.g8() || !TextUtils.isEmpty(zv1Var.a0.getSlowModeTimer())) {
            return;
        }
        r7 r7Var = zv1Var.j0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        q6 q6Var = zv1Var.g0;
        if (q6Var != null) {
            q6Var.e(0);
        }
        es2 es2Var = zv1Var.f0;
        if (es2Var != null) {
            es2Var.b(true);
        }
    }

    @Override // xz1
    public final void R0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // xz1
    public final boolean S0() {
        zv1 zv1Var = this.b;
        TLRPC.User user = zv1Var.f;
        return (user == null || nec.D(user) || zv1Var.f.bot || zv1Var.h != null || zv1Var.g4 != 0) ? false : true;
    }

    @Override // xz1
    public final void S1() {
        zv1 zv1Var = this.b;
        f51 f51Var = zv1Var.Y1;
        if (f51Var != null) {
            f51Var.s1(0, null);
        }
        zv1Var.na();
    }

    @Override // xz1
    public final boolean V() {
        int i;
        zv1 zv1Var = this.b;
        if ((zv1Var.getMessagesController().w2(zv1Var.a()) && !zv1Var.x4) || (i = zv1Var.g4) == 9 || zv1Var.h4 <= 0) {
            return false;
        }
        if (i != 0) {
            return i == 3 && zv1Var.f7() == zv1Var.getUserConfig().e();
        }
        return true;
    }

    @Override // xz1
    public final void V0() {
        int i;
        zv1 zv1Var = this.b;
        Activity parentActivity = zv1Var.getParentActivity();
        i = ((e) zv1Var).currentAccount;
        long j = zv1Var.l6;
        e97 e97Var = zv1Var.y5;
        if (e97Var == null) {
            e97Var = e97.a();
        }
        new d97(parentActivity, i, j, e97Var, zv1Var, zv1Var.getResourceProvider(), 0, new gm1(zv1Var, (byte) 9)).show();
    }

    @Override // xz1
    public final void W0() {
        this.b.S4();
    }

    @Override // xz1
    public final void Y0() {
        int i;
        int i2;
        zv1 zv1Var = this.b;
        zv1Var.i5();
        ns1 ns1Var = zv1Var.a0;
        boolean z = ns1Var.o4;
        mz1 mz1Var = ns1Var.V0;
        zv1Var.wd.a(z && !(mz1Var != null && mz1Var.getCurrentPage() == 0), true);
        if (z) {
            Activity parentActivity = zv1Var.getParentActivity();
            i2 = ((e) zv1Var).classGuid;
            hm.g3(parentActivity, i2);
            v31 v31Var = v31.x;
            if (v31Var != null && v31Var.m) {
                v31Var.b();
            }
        } else {
            Activity parentActivity2 = zv1Var.getParentActivity();
            i = ((e) zv1Var).classGuid;
            hm.V2(parentActivity2, i);
        }
        fs1 fs1Var = zv1Var.X1;
        float f = 0.0f;
        if (fs1Var != null) {
            fs1Var.animate().alpha((z || zv1Var.isInPreviewMode()) ? 0.0f : 1.0f).setInterpolator(r53.f).start();
        }
        aib aibVar = zv1Var.s1;
        if (aibVar != null) {
            aibVar.setVisibility(0);
            ViewPropertyAnimator animate = zv1Var.s1.animate();
            if (!z && !zv1Var.isInPreviewMode()) {
                f = 1.0f;
            }
            animate.alpha(f).setInterpolator(r53.f).withEndAction(new zdc((byte) 9, this, z)).start();
        }
    }

    @Override // xz1
    public final void a() {
        this.b.ed();
    }

    @Override // xz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
        zv1 zv1Var = this.b;
        zv1Var.wc(view, charSequence, z);
        r7 r7Var = zv1Var.j0;
        if (r7Var == null || r7Var.getVisibility() == 0) {
            return;
        }
        zv1Var.j0.setVisibility(0);
        q6 q6Var = zv1Var.g0;
        if (q6Var != null) {
            q6Var.e(8);
        }
        es2 es2Var = zv1Var.f0;
        if (es2Var != null) {
            es2Var.b(false);
        }
    }

    @Override // xz1
    public final void c1(CharSequence charSequence) {
        this.b.ub(charSequence, true);
    }

    @Override // xz1
    public final boolean d1() {
        u67 u67Var;
        w67 w67Var = this.b.x5;
        return (w67Var == null || (u67Var = w67Var.b) == null || u67Var.e.isEmpty()) ? false : true;
    }

    @Override // xz1
    public final void e() {
        aib aibVar = this.b.s1;
        if (aibVar != null) {
            aibVar.f();
        }
    }

    @Override // xz1
    public final void e0() {
        zv1 zv1Var = this.b;
        zv1Var.M9 = true;
        iu1 iu1Var = zv1Var.D0;
        if (iu1Var != null) {
            iu1Var.F(true);
        }
    }

    @Override // xz1
    public final void e1() {
        int i;
        long j;
        long j2;
        zv1 zv1Var = this.b;
        i = ((e) zv1Var).currentAccount;
        wq0 b = wq0.b(i);
        long j3 = zv1Var.l6;
        long c = (int) zv1Var.c();
        tp9 tp9Var = b.a;
        LongSparseArray C0 = tp9Var.C0(j3, c);
        if (C0 != null && C0.size() > 0) {
            int size = C0.size();
            rq0 rq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 >= size) {
                    j = 0;
                    break;
                }
                j4 = C0.keyAt(i2);
                rq0Var = (rq0) C0.valueAt(i2);
                j = 0;
                if (!rq0Var.e) {
                    break;
                } else {
                    i2++;
                }
            }
            rq0 rq0Var2 = rq0Var;
            long j5 = j4;
            if (rq0Var2 != null && !rq0Var2.e) {
                Runnable runnable = rq0Var2.f;
                if (runnable != null) {
                    hm.r(runnable);
                }
                b.b.J0(j3, c, j5, new Object());
                if (rq0Var2.d) {
                    rq0Var2.e = true;
                    j2 = j5;
                } else {
                    tp9Var.K0(j3, c, j5);
                    j2 = j5;
                    op7 notificationCenter = b.getNotificationCenter();
                    sq0 sq0Var = new sq0(j3, rq0Var2.b, c);
                    c = c;
                    notificationCenter.k(op7.O5, sq0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                tL_messages_setTyping.peer = b.getMessagesController().k1(j3);
                tL_messages_setTyping.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tL_messages_setTyping.flags |= 1;
                    tL_messages_setTyping.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new pq0((byte) 0));
            }
        }
        zv1Var.o5(true);
    }

    @Override // xz1
    public final void f0() {
        this.b.Aa(0, false);
    }

    @Override // xz1
    public final boolean g() {
        return this.b.V4();
    }

    @Override // xz1
    public final int j() {
        return this.b.m1.Q();
    }

    @Override // xz1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // xz1
    public final void m0() {
        zv1 zv1Var = this.b;
        jaa sendMessagesHelper = zv1Var.getSendMessagesHelper();
        long j = zv1Var.l6;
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
            zv1Var.J(i4, 0, 0, 0, true, true);
        }
    }

    @Override // xz1
    public final void n() {
        boolean z;
        zv1 zv1Var = this.b;
        if (zv1Var.B0 != null) {
            zv1Var.d0 = zv1Var.a0.getBackgroundTop();
        }
        fs1 fs1Var = zv1Var.X1;
        if (fs1Var != null) {
            fs1Var.getAdapter().g0 = true;
        }
        if (zv1Var.H5 != null) {
            hm.d3(new zo1(this, (byte) 9), 30L);
        }
        if (zv1Var.a0.V0()) {
            zv1Var.a0.R1();
            z = true;
        } else {
            z = false;
        }
        zv1Var.a0.I1(true, true, z);
        if (zv1Var.G5 != 0) {
            zv1Var.getConnectionsManager().cancelRequest(zv1Var.G5, true);
            zv1Var.G5 = 0;
        }
        zv1Var.hd(0, true);
        zv1Var.Qc(false);
        zv1Var.Hd(false);
    }

    @Override // xz1
    public final void o(float f) {
        zv1 zv1Var = this.b;
        if (f != 0.0f) {
            zv1Var.R4 = true;
        }
        zv1Var.O7();
        zv1Var.Q7();
        zv1Var.wd(false, false);
        zv1Var.m1.invalidate();
        v31 v31Var = v31.x;
        if (v31Var == null || zv1Var.Vc == null) {
            return;
        }
        v31Var.l();
    }

    @Override // xz1
    public final void o1() {
        int i;
        int i2;
        zv1 zv1Var = this.b;
        if (zv1Var.b8() || (i = zv1Var.g4) == 6 || i == 8) {
            return;
        }
        ye7 messagesController = zv1Var.getMessagesController();
        long j = zv1Var.l6;
        long j2 = zv1Var.s4;
        i2 = ((e) zv1Var).classGuid;
        messagesController.Q4(0, i2, j, j2, null);
    }

    @Override // xz1
    public final void p(boolean z) {
        int i;
        int i2;
        zv1 zv1Var = this.b;
        if (!z) {
            Activity parentActivity = zv1Var.getParentActivity();
            i = ((e) zv1Var).classGuid;
            hm.V2(parentActivity, i);
        } else {
            Activity parentActivity2 = zv1Var.getParentActivity();
            i2 = ((e) zv1Var).classGuid;
            hm.g3(parentActivity2, i2);
            zv1Var.fragmentView.requestLayout();
        }
    }

    @Override // xz1
    public final void r() {
        this.b.Ac(true, false);
    }

    @Override // xz1
    public final void v() {
        aib aibVar = this.b.s1;
        if (aibVar != null) {
            aibVar.e();
        }
    }

    @Override // xz1
    public final void v0(int i) {
        int i2 = i == 0 ? 8 : 0;
        zv1 zv1Var = this.b;
        if (zv1Var.r3.getVisibility() != i2) {
            zv1Var.r3.setVisibility(i2);
        }
    }

    @Override // xz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        m14 m14Var;
        s67 s67Var;
        int i3;
        long b2;
        w67 w67Var;
        u67 u67Var;
        TLRPC.Message message;
        u67 u67Var2;
        zv1 zv1Var = this.b;
        ArrayList arrayList = zv1Var.M6;
        if (zv1Var.B0 != null) {
            zv1Var.d0 = zv1Var.a0.getBackgroundTop();
        }
        fs1 fs1Var = zv1Var.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            zv1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = zv1Var.h4;
            if (i4 == -1) {
                zv1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                zv1Var.h4 = i4 + 1;
            }
            w67 w67Var2 = zv1Var.x5;
            if (w67Var2 != null && (u67Var2 = w67Var2.b) != null && !u67Var2.e.isEmpty()) {
                zv1Var.h4 = zv1Var.x5.b.e.size() + zv1Var.h4;
            }
            zv1Var.nd(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (w67Var = zv1Var.x5) != null && (u67Var = w67Var.b) != null && !u67Var.e.isEmpty() && zv1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            zv1Var.x5.b.b(arrayList2);
            boolean z2 = arrayList2.size() > 0;
            TLRPC.Peer z1 = zv1Var.getMessagesController().z1(zv1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                s67 s67Var2 = (s67) arrayList2.get(i5);
                if (s67Var2 != null && (message = s67Var2.k) != null && !s67.u5(message.peer_id, z1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                v31 I = d41.b0(zv1Var).I(R.raw.hint_swipe_reply, nd6.M0(2131743927, null), nd6.M0(2131743926, null));
                t49 t49Var = ((s31) I.e).a;
                t49Var.setScaleX(1.8f);
                t49Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (de2.c0(zv1Var.e) && !zv1Var.x4 && (s67Var = zv1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = s67Var.j1;
            if (tL_forumTopic != null) {
                b2 = tL_forumTopic.id;
            } else {
                i3 = ((e) zv1Var).currentAccount;
                b2 = s67.b2(i3, zv1Var.F5.k, true, false);
            }
            long j2 = b2;
            if (j2 != 0) {
                zv1Var.getMediaDataController().F(zv1Var.l6, j2, false);
            }
        }
        zv1Var.cc(false, null, null, null, z, i, null, false, j, true);
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null && ns1Var.getEmojiView() != null && (m14Var = zv1Var.a0.getEmojiView().U0) != null) {
            if (m14Var.e) {
                ye7.t1(m14Var.a).Q4(2, 0, m14Var.b, m14Var.c, null);
            }
            m14Var.f = -1L;
        }
        if (zv1Var.getMessagesController().N3() || zv1Var.getMessagesController().H3 > 0 || zv1Var.getMessagesController().b4 >= 2 || zv1Var.getUserConfig().p() || TextUtils.isEmpty(charSequence) || arrayList == null) {
            return;
        }
        for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
            s67 s67Var3 = (s67) arrayList.get(i6);
            if (s67Var3 != null && !s67Var3.O3() && ((s67.Q4(s67Var3.k) || s67Var3.g4()) && s67Var3.k.media_unread)) {
                v5c.w(s67Var3, true);
            }
        }
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return this.b.Fa;
    }

    @Override // xz1
    public final void y(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // xz1
    public final int z0() {
        return this.b.m1.getHeight();
    }
}
