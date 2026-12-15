// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ub2 extends e implements kv7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public xb6 H;
    public pub I;
    public fvb J;
    public wla K;
    public tb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public eg1 P;
    public ArrayList Q;
    public LinearLayout R;
    public tl5 S;
    public tub T;
    public fvb U;
    public qb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public mb2 a;
    public long a0;
    public n7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public fvb d;
    public boolean d0;
    public tl5 e;
    public boolean e0;
    public tl5 f;
    public wla f0;
    public ArrayList g0;
    public ob2 h;
    public kh6 h0;
    public int i0;
    public String j0;
    public kz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public jz5 q0;
    public bva r;
    public hb2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public gb9 w;
    public gb9 x;
    public LinearLayout y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.D6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.b7));
        hashSet.add(Integer.valueOf(vxb.a7));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.q6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
    }

    public final void c0() {
        boolean z;
        bva bvaVar = this.r;
        if (!this.W && this.b.length() <= 0) {
            ArrayList arrayList = this.O;
            z = false;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList.get(i);
                    if (tL_username == null || !tL_username.active || TextUtils.isEmpty(tL_username.username)) {
                    }
                }
            }
            bvaVar.a(z, true);
        }
        z = true;
        bvaVar.a(z, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new lb2(this, context));
        this.r = this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new mb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, x2f.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(fi6.M0(2131743488, null));
        } else {
            boolean z2 = this.b0;
            yua yuaVar = this.simpleActionBar;
            if (z2) {
                yuaVar.setTitle(fi6.M0(2131752257, null));
            } else {
                yuaVar.setTitle(fi6.M0(2131749121, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, x2f.o(-1, -2));
        tl5 tl5Var = new tl5(context, 23);
        this.f = tl5Var;
        tl5Var.setHeight(46);
        boolean z3 = this.b0;
        tl5 tl5Var2 = this.f;
        if (z3) {
            tl5Var2.setText(fi6.M0(2131752235, null));
        } else {
            tl5Var2.setText(fi6.M0(2131749112, null));
        }
        this.s.addView(this.f);
        gb9 gb9Var = new gb9(context, false);
        this.x = gb9Var;
        if (this.b0) {
            gb9Var.b(fi6.M0(2131752293, null), fi6.M0(2131752292, null), false, this.W);
        } else {
            gb9Var.b(fi6.M0(2131748359, null), fi6.M0(2131748358, null), false, this.W);
        }
        this.s.addView(this.x, x2f.o(-1, -2));
        this.x.setOnClickListener(new kb2(this, b));
        gb9 gb9Var2 = new gb9(context, false);
        this.w = gb9Var2;
        if (this.b0) {
            gb9Var2.b(fi6.M0(2131752282, null), fi6.M0(2131752279, null), false, !this.W);
        } else {
            gb9Var2.b(fi6.M0(2131748356, null), fi6.M0(2131748355, null), false, !this.W);
        }
        this.s.addView(this.w, x2f.o(-1, -2));
        this.w.setOnClickListener(new kb2(this, (byte) 2));
        wla wlaVar = new wla(context, (ms9) null);
        this.K = wlaVar;
        this.n.addView(wlaVar, x2f.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, x2f.o(-1, -2));
        tl5 tl5Var3 = new tl5(context, 23);
        this.e = tl5Var3;
        this.E.addView(tl5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, x2f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = vxb.B6;
        xyb.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = vxb.A6;
        xyb.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, x2f.o(-2, 36));
        n7 n7Var = new n7(b, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        xyb.D(this.b, i, null);
        xyb.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(fi6.M0(2131752225, null));
        xyb.v(this.b, i2, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, x2f.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 10));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, x2f.o(-1, -2));
        xb6 xb6Var = new xb6(context, this, null, true, bf2.T(this.Y));
        this.H = xb6Var;
        xb6Var.setDelegate(new nb2(this, context));
        this.H.e(0, null, false);
        this.G.addView(this.H);
        ob2 ob2Var = new ob2(this, context, this.resourceProvider);
        this.h = ob2Var;
        ob2Var.setBottomPadding(6);
        this.n.addView(this.h, x2f.o(-2, -2));
        fvb fvbVar = new fvb(12, this.resourceProvider, context);
        this.d = fvbVar;
        fvbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, x2f.o(-1, -2));
        kh6 kh6Var = new kh6(context);
        this.h0 = kh6Var;
        this.n.addView(kh6Var, x2f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, x2f.o(-1, -2));
        wla wlaVar2 = new wla(context, (ms9) null);
        this.f0 = wlaVar2;
        this.n.addView(wlaVar2, x2f.o(-1, -2));
        u1 u1Var = this.n;
        tb2 tb2Var = new tb2(this, context);
        this.L = tb2Var;
        u1Var.addView(tb2Var, x2f.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        pub pubVar = new pub(context);
        this.I = pubVar;
        pubVar.o(R.drawable.msg_link2, fi6.M0(2131748413, null), false);
        this.I.setOnClickListener(new kb2(this, (byte) 3));
        this.n.addView(this.I, x2f.o(-1, -2));
        fvb fvbVar2 = new fvb(12, this.resourceProvider, context);
        this.J = fvbVar2;
        this.n.addView(fvbVar2, x2f.o(-1, -2));
        qb2 qb2Var = new qb2(this, context, this.Y, context);
        this.V = qb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        qb2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        qb2 qb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        fvb fvbVar3 = qb2Var2.e;
        boolean V = bf2.V(qb2Var2.n);
        boolean t0 = bf2.t0(qb2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            fvbVar3.setText(fi6.M0(V ? 2131752262 : t0 ? 2131749124 : 2131749127, null));
        } else {
            fvbVar3.setText(bm.P2(fi6.a0(null, null, V ? 2131752261 : t0 ? 2131749123 : 2131749126, "@" + ri3.q(ij7.s1(wkc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), vxb.Rl, null, new pj5(chatFull2, this, (byte) 18), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        tl5 tl5Var4 = new tl5(context, 23);
        this.S = tl5Var4;
        tl5Var4.setHeight(46);
        this.S.setText(fi6.M0(2131745503, null));
        this.R.addView(this.S, x2f.o(-1, -2));
        tub tubVar = new tub(context);
        this.T = tubVar;
        tubVar.f(fi6.M0(2131745701, null), this.c0, false);
        this.T.setOnClickListener(new kb2(this, (byte) 4));
        this.R.addView(this.T, x2f.o(-1, -2));
        this.U = new fvb(12, this.resourceProvider, context);
        if (!this.b0 || bf2.n0(this.Y)) {
            this.U.setText(fi6.M0(2131745699, null));
        } else {
            this.U.setText(fi6.M0(2131745700, null));
        }
        this.R.addView(this.U, x2f.o(-1, -2));
        String K = bf2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        i0();
        return this.fragmentView;
    }

    public final void d0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        kz1 kz1Var = this.k0;
        if (kz1Var != null) {
            bm.r(kz1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(fi6.M0(2131748627, null));
                this.h.setTextColorByKey(vxb.j7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    ob2 ob2Var = this.h;
                    if (z) {
                        ob2Var.setText(fi6.M0(2131748623, null));
                    } else {
                        ob2Var.setText(fi6.M0(2131748622, null));
                    }
                    this.h.setTextColorByKey(vxb.j7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(fi6.M0(2131748627, null));
                    this.h.setTextColorByKey(vxb.j7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            ob2 ob2Var2 = this.h;
            if (z2) {
                ob2Var2.setText(fi6.M0(2131748625, null));
            } else {
                ob2Var2.setText(fi6.M0(2131748624, null));
            }
            this.h.setTextColorByKey(vxb.j7);
            return;
        }
        int length = str.length();
        ob2 ob2Var3 = this.h;
        if (length > 32) {
            ob2Var3.setText(fi6.M0(2131748626, null));
            this.h.setTextColorByKey(vxb.j7);
            return;
        }
        ob2Var3.setText(fi6.M0(2131748640, null));
        this.h.setTextColorByKey(vxb.z6);
        this.j0 = str;
        kz1 kz1Var2 = new kz1(this, str, (byte) 25);
        this.k0 = kz1Var2;
        bm.g3(kz1Var2, 300L);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                i0();
                return;
            }
            return;
        }
        if (i == ov7.A1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                dr5 dr5Var = this.parentLayout;
                if (dr5Var == null || dr5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    public final void e0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new fa1((byte) 3, this, z)), this.classGuid);
    }

    public final void f0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        bm.g3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = bf2.K(this.Y, true);
            final byte b2 = 0;
            if (!this.W) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        bm.C3(this.h);
                        h0(false);
                        return;
                    }
                }
            }
            if (K == null) {
                K = "";
            }
            String obj = this.W ? "" : this.b.getText().toString();
            final byte b3 = 2;
            if (!K.equals(obj)) {
                if (!bf2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new ql7(this) { // from class: ib2
                        public final /* synthetic */ ub2 b;

                        {
                            this.b = this;
                        }

                        @Override // ql7
                        public final void run(long j) {
                            byte b4 = b;
                            ub2 ub2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        ub2Var.a0 = j;
                                        ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j));
                                        ub2Var.f0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        ub2Var.a0 = j;
                                        ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j));
                                        ub2Var.f0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        ub2Var.a0 = j;
                                        ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j));
                                        ij7 messagesController = ub2Var.getMessagesController();
                                        long j2 = -ub2Var.a0;
                                        TLRPC.Chat chat = ub2Var.Y;
                                        boolean z2 = ub2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        ub2Var.f0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                ij7 messagesController = getMessagesController();
                long j = this.a0;
                hb2 hb2Var = new hb2(this, b);
                hb2 hb2Var2 = new hb2(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new ig7(messagesController, j, obj, hb2Var, this, tL_channels_updateUsername, hb2Var2), 64);
                return;
            }
            if (!this.W || (arrayList = this.Y.usernames) == null || arrayList.isEmpty()) {
                z = true;
            } else if (this.t0) {
                z = false;
            } else {
                this.t0 = true;
                boolean z2 = false;
                for (int i = 0; i < this.Y.usernames.size(); i++) {
                    TLRPC.TL_username tL_username = this.Y.usernames.get(i);
                    if (tL_username != null && tL_username.active && !tL_username.editable) {
                        z2 = true;
                    }
                }
                if (z2) {
                    TLRPC.TL_channels_deactivateAllUsernames tL_channels_deactivateAllUsernames = new TLRPC.TL_channels_deactivateAllUsernames();
                    tL_channels_deactivateAllUsernames.channel = ij7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new gb2(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!bf2.T(chat)) {
                        h0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new ql7(this) { // from class: ib2
                            public final /* synthetic */ ub2 b;

                            {
                                this.b = this;
                            }

                            @Override // ql7
                            public final void run(long j2) {
                                byte b4 = b3;
                                ub2 ub2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            ub2Var.a0 = j2;
                                            ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ub2Var.f0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            ub2Var.a0 = j2;
                                            ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ub2Var.f0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            ub2Var.a0 = j2;
                                            ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ij7 messagesController2 = ub2Var.getMessagesController();
                                            long j22 = -ub2Var.a0;
                                            TLRPC.Chat chat2 = ub2Var.Y;
                                            boolean z22 = ub2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            ub2Var.f0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    ij7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.s5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !bf2.T(this.Y)) {
                        qb2 qb2Var = this.V;
                        if (qb2Var.f || qb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new ql7(this) { // from class: ib2
                                public final /* synthetic */ ub2 b;

                                {
                                    this.b = this;
                                }

                                @Override // ql7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    ub2 ub2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                ub2Var.a0 = j22;
                                                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ub2Var.f0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                ub2Var.a0 = j22;
                                                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ub2Var.f0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                ub2Var.a0 = j22;
                                                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ij7 messagesController22 = ub2Var.getMessagesController();
                                                long j222 = -ub2Var.a0;
                                                TLRPC.Chat chat22 = ub2Var.Y;
                                                boolean z22 = ub2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                ub2Var.f0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, null);
                            return;
                        }
                    }
                    if (this.Y.join_to_send != this.V.f) {
                        ij7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new uc5(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        ij7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.r5(j4, 0L, z5, this.X, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void g0() {
        if (getParentActivity() == null) {
            return;
        }
        za6 za6Var = new za6(2, this.currentAccount, null, getParentActivity(), this);
        za6Var.m2 = this.b0;
        za6Var.y2 = new hb2(this, (byte) 0);
        showDialog(za6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g7a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = vxb.c6;
        arrayList.add(new zyb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb((View) null, 4, new Class[]{nwb.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = vxb.X5;
        arrayList.add(new zyb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.T, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.T, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
        arrayList.add(new zyb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.h0, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, vxb.b6));
        arrayList.add(new zyb(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        return arrayList;
    }

    public final void h0(boolean z) {
        if (!z) {
            bm.r(this.r0);
        }
        bva bvaVar = this.r;
        if (bvaVar != null) {
            bvaVar.b(z);
        }
    }

    public final void i0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            fvb fvbVar = this.d;
            int i2 = vxb.v6;
            fvbVar.setTag(Integer.valueOf(i2));
            xyb.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            wla wlaVar = this.K;
            if (z) {
                wlaVar.setVisibility(8);
            } else {
                wlaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            fvb fvbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                fvbVar2.setText(fi6.M0(z3 ? 2131752291 : 2131752226, null));
                this.e.setText(this.W ? fi6.M0(2131752369, null) : fi6.M0(2131752351, null));
            } else {
                fvbVar2.setText(fi6.M0(z3 ? 2131748357 : 2131748354, null));
                this.e.setText(this.W ? fi6.M0(2131752369, null) : fi6.M0(2131752351, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : bm.M(7.0f));
            xb6 xb6Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            xb6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            ob2 ob2Var = this.h;
            ob2Var.setVisibility((this.W || ob2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(fi6.M0((N0 != null && N0.paid_media_allowed && bf2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748411 : 2131748412, null));
        } else {
            this.d.setText(fi6.M0(2131752508, null));
            fvb fvbVar3 = this.d;
            int i3 = vxb.j7;
            fvbVar3.setTag(Integer.valueOf(i3));
            xyb.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            kh6 kh6Var = this.h0;
            if (z4) {
                kh6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                kh6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        qb2 qb2Var = this.V;
        if (qb2Var != null) {
            qb2Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            qb2 qb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            qb2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        tb2 tb2Var = this.L;
        if (tb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            tb2Var.setVisibility(i);
        }
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (!this.o0 || (n7Var = this.b) == null) {
            return;
        }
        n7Var.requestFocus();
        bm.H3(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x004d, code lost:
    
        if (r2 == null) goto L10;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        boolean z = this.o0;
        ArrayList arrayList = this.O;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a0));
        this.Y = M0;
        if (M0 == null) {
            TLRPC.Chat Q = getMessagesStorage().Q(this.a0);
            this.Y = Q;
            if (Q != null) {
                getMessagesController().b4(this.Y, true);
                if (this.Z == null) {
                    TLRPC.ChatFull G0 = getMessagesStorage().G0(this.a0, bf2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = G0;
                }
            }
            return false;
        }
        this.W = (z || bf2.t0(this.Y)) ? false : true;
        this.b0 = bf2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !bf2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new gb2(this, (byte) 3));
        }
        if (this.W && this.Z != null) {
            getMessagesController().e3(this.classGuid, this.a0, true);
        }
        if (this.Y != null) {
            this.N.clear();
            arrayList.clear();
            for (int i = 0; i < this.Y.usernames.size(); i++) {
                if (this.Y.usernames.get(i).active) {
                    arrayList.add(this.Y.usernames.get(i));
                }
            }
            for (int i2 = 0; i2 < this.Y.usernames.size(); i2++) {
                if (!this.Y.usernames.get(i2).active) {
                    arrayList.add(this.Y.usernames.get(i2));
                }
            }
        }
        getNotificationCenter().b(this, ov7.V);
        getNotificationCenter().b(this, ov7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ov7.V);
        getNotificationCenter().n(this, ov7.A1);
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            this.H.setLink(tL_chatInviteExported == null ? null : tL_chatInviteExported.link);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            kh6 kh6Var = this.h0;
            if (kh6Var != null && kh6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(vxb.v0(null, vxb.b6, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
            jz5 jz5Var = this.q0;
            if (jz5Var != null) {
                jz5Var.updateColors();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
