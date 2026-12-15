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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ub2 extends e implements nv7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public zb6 H;
    public wub I;
    public mvb J;
    public zla K;
    public tb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public eg1 P;
    public ArrayList Q;
    public LinearLayout R;
    public vl5 S;
    public avb T;
    public mvb U;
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
    public mvb d;
    public boolean d0;
    public vl5 e;
    public boolean e0;
    public vl5 f;
    public zla f0;
    public ArrayList g0;
    public ob2 h;
    public mh6 h0;
    public int i0;
    public String j0;
    public kz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public lz5 q0;
    public eva r;
    public hb2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public jb9 w;
    public jb9 x;
    public LinearLayout y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.D6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.b7));
        hashSet.add(Integer.valueOf(cyb.a7));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.q6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
    }

    public final void c0() {
        boolean z;
        eva evaVar = this.r;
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
            evaVar.a(z, true);
        }
        z = true;
        evaVar.a(z, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new lb2(this, context));
        this.r = this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new mb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, h3f.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(hi6.M0(2131743488, null));
        } else {
            boolean z2 = this.b0;
            bva bvaVar = this.simpleActionBar;
            if (z2) {
                bvaVar.setTitle(hi6.M0(2131752257, null));
            } else {
                bvaVar.setTitle(hi6.M0(2131749121, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, h3f.o(-1, -2));
        vl5 vl5Var = new vl5(context, 23);
        this.f = vl5Var;
        vl5Var.setHeight(46);
        boolean z3 = this.b0;
        vl5 vl5Var2 = this.f;
        if (z3) {
            vl5Var2.setText(hi6.M0(2131752235, null));
        } else {
            vl5Var2.setText(hi6.M0(2131749112, null));
        }
        this.s.addView(this.f);
        jb9 jb9Var = new jb9(context, false);
        this.x = jb9Var;
        if (this.b0) {
            jb9Var.b(hi6.M0(2131752293, null), hi6.M0(2131752292, null), false, this.W);
        } else {
            jb9Var.b(hi6.M0(2131748359, null), hi6.M0(2131748358, null), false, this.W);
        }
        this.s.addView(this.x, h3f.o(-1, -2));
        this.x.setOnClickListener(new kb2(this, b));
        jb9 jb9Var2 = new jb9(context, false);
        this.w = jb9Var2;
        if (this.b0) {
            jb9Var2.b(hi6.M0(2131752282, null), hi6.M0(2131752279, null), false, !this.W);
        } else {
            jb9Var2.b(hi6.M0(2131748356, null), hi6.M0(2131748355, null), false, !this.W);
        }
        this.s.addView(this.w, h3f.o(-1, -2));
        this.w.setOnClickListener(new kb2(this, (byte) 2));
        zla zlaVar = new zla(context, (ps9) null);
        this.K = zlaVar;
        this.n.addView(zlaVar, h3f.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, h3f.o(-1, -2));
        vl5 vl5Var3 = new vl5(context, 23);
        this.e = vl5Var3;
        this.E.addView(vl5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, h3f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = cyb.B6;
        ezb.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = cyb.A6;
        ezb.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, h3f.o(-2, 36));
        n7 n7Var = new n7(b, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        ezb.D(this.b, i, null);
        ezb.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(hi6.M0(2131752225, null));
        ezb.v(this.b, i2, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, h3f.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 10));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, h3f.o(-1, -2));
        zb6 zb6Var = new zb6(context, this, null, true, bf2.T(this.Y));
        this.H = zb6Var;
        zb6Var.setDelegate(new nb2(this, context));
        this.H.e(0, null, false);
        this.G.addView(this.H);
        ob2 ob2Var = new ob2(this, context, this.resourceProvider);
        this.h = ob2Var;
        ob2Var.setBottomPadding(6);
        this.n.addView(this.h, h3f.o(-2, -2));
        mvb mvbVar = new mvb(12, this.resourceProvider, context);
        this.d = mvbVar;
        mvbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, h3f.o(-1, -2));
        mh6 mh6Var = new mh6(context);
        this.h0 = mh6Var;
        this.n.addView(mh6Var, h3f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, h3f.o(-1, -2));
        zla zlaVar2 = new zla(context, (ps9) null);
        this.f0 = zlaVar2;
        this.n.addView(zlaVar2, h3f.o(-1, -2));
        u1 u1Var = this.n;
        tb2 tb2Var = new tb2(this, context);
        this.L = tb2Var;
        u1Var.addView(tb2Var, h3f.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        wub wubVar = new wub(context);
        this.I = wubVar;
        wubVar.o(R.drawable.msg_link2, hi6.M0(2131748413, null), false);
        this.I.setOnClickListener(new kb2(this, (byte) 3));
        this.n.addView(this.I, h3f.o(-1, -2));
        mvb mvbVar2 = new mvb(12, this.resourceProvider, context);
        this.J = mvbVar2;
        this.n.addView(mvbVar2, h3f.o(-1, -2));
        qb2 qb2Var = new qb2(this, context, this.Y, context);
        this.V = qb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        qb2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        qb2 qb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        mvb mvbVar3 = qb2Var2.e;
        boolean V = bf2.V(qb2Var2.n);
        boolean t0 = bf2.t0(qb2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            mvbVar3.setText(hi6.M0(V ? 2131752262 : t0 ? 2131749124 : 2131749127, null));
        } else {
            mvbVar3.setText(bm.P2(hi6.a0(null, null, V ? 2131752261 : t0 ? 2131749123 : 2131749126, "@" + si3.q(lj7.s1(dlc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), cyb.Rl, null, new rj5(chatFull2, this, (byte) 18), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        vl5 vl5Var4 = new vl5(context, 23);
        this.S = vl5Var4;
        vl5Var4.setHeight(46);
        this.S.setText(hi6.M0(2131745503, null));
        this.R.addView(this.S, h3f.o(-1, -2));
        avb avbVar = new avb(context);
        this.T = avbVar;
        avbVar.f(hi6.M0(2131745701, null), this.c0, false);
        this.T.setOnClickListener(new kb2(this, (byte) 4));
        this.R.addView(this.T, h3f.o(-1, -2));
        this.U = new mvb(12, this.resourceProvider, context);
        if (!this.b0 || bf2.n0(this.Y)) {
            this.U.setText(hi6.M0(2131745699, null));
        } else {
            this.U.setText(hi6.M0(2131745700, null));
        }
        this.R.addView(this.U, h3f.o(-1, -2));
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
                this.h.setText(hi6.M0(2131748627, null));
                this.h.setTextColorByKey(cyb.j7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    ob2 ob2Var = this.h;
                    if (z) {
                        ob2Var.setText(hi6.M0(2131748623, null));
                    } else {
                        ob2Var.setText(hi6.M0(2131748622, null));
                    }
                    this.h.setTextColorByKey(cyb.j7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(hi6.M0(2131748627, null));
                    this.h.setTextColorByKey(cyb.j7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            ob2 ob2Var2 = this.h;
            if (z2) {
                ob2Var2.setText(hi6.M0(2131748625, null));
            } else {
                ob2Var2.setText(hi6.M0(2131748624, null));
            }
            this.h.setTextColorByKey(cyb.j7);
            return;
        }
        int length = str.length();
        ob2 ob2Var3 = this.h;
        if (length > 32) {
            ob2Var3.setText(hi6.M0(2131748626, null));
            this.h.setTextColorByKey(cyb.j7);
            return;
        }
        ob2Var3.setText(hi6.M0(2131748640, null));
        this.h.setTextColorByKey(cyb.z6);
        this.j0 = str;
        kz1 kz1Var2 = new kz1(this, str, (byte) 25);
        this.k0 = kz1Var2;
        bm.g3(kz1Var2, 300L);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                i0();
                return;
            }
            return;
        }
        if (i == rv7.A1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                fr5 fr5Var = this.parentLayout;
                if (fr5Var == null || fr5Var.getLastFragment() != this) {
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
                    getMessagesController().R(getParentActivity(), this.a0, this, new tl7(this) { // from class: ib2
                        public final /* synthetic */ ub2 b;

                        {
                            this.b = this;
                        }

                        @Override // tl7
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
                                        lj7 messagesController = ub2Var.getMessagesController();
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
                lj7 messagesController = getMessagesController();
                long j = this.a0;
                hb2 hb2Var = new hb2(this, b);
                hb2 hb2Var2 = new hb2(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new lg7(messagesController, j, obj, hb2Var, this, tL_channels_updateUsername, hb2Var2), 64);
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
                    tL_channels_deactivateAllUsernames.channel = lj7.i1(this.Y);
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
                        getMessagesController().R(getParentActivity(), this.a0, this, new tl7(this) { // from class: ib2
                            public final /* synthetic */ ub2 b;

                            {
                                this.b = this;
                            }

                            @Override // tl7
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
                                            lj7 messagesController2 = ub2Var.getMessagesController();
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
                    lj7 messagesController2 = getMessagesController();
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
                            getMessagesController().R(getParentActivity(), this.a0, this, new tl7(this) { // from class: ib2
                                public final /* synthetic */ ub2 b;

                                {
                                    this.b = this;
                                }

                                @Override // tl7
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
                                                lj7 messagesController22 = ub2Var.getMessagesController();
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
                        lj7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new wc5(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        lj7 messagesController4 = getMessagesController();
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
        bb6 bb6Var = new bb6(2, this.currentAccount, null, getParentActivity(), this);
        bb6Var.m2 = this.b0;
        bb6Var.y2 = new hb2(this, (byte) 0);
        showDialog(bb6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final j7a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = cyb.c6;
        arrayList.add(new gzb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb((View) null, 4, new Class[]{uwb.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.j7));
        arrayList.add(new gzb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = cyb.X5;
        arrayList.add(new gzb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.T, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.G6));
        arrayList.add(new gzb(this.T, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.H6));
        arrayList.add(new gzb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(this.h0, 0, new Class[]{mh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (fzb) null, cyb.b6));
        arrayList.add(new gzb(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        return arrayList;
    }

    public final void h0(boolean z) {
        if (!z) {
            bm.r(this.r0);
        }
        eva evaVar = this.r;
        if (evaVar != null) {
            evaVar.b(z);
        }
    }

    public final void i0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            mvb mvbVar = this.d;
            int i2 = cyb.v6;
            mvbVar.setTag(Integer.valueOf(i2));
            ezb.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            zla zlaVar = this.K;
            if (z) {
                zlaVar.setVisibility(8);
            } else {
                zlaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            mvb mvbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                mvbVar2.setText(hi6.M0(z3 ? 2131752291 : 2131752226, null));
                this.e.setText(this.W ? hi6.M0(2131752369, null) : hi6.M0(2131752351, null));
            } else {
                mvbVar2.setText(hi6.M0(z3 ? 2131748357 : 2131748354, null));
                this.e.setText(this.W ? hi6.M0(2131752369, null) : hi6.M0(2131752351, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : bm.M(7.0f));
            zb6 zb6Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            zb6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            ob2 ob2Var = this.h;
            ob2Var.setVisibility((this.W || ob2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(hi6.M0((N0 != null && N0.paid_media_allowed && bf2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748411 : 2131748412, null));
        } else {
            this.d.setText(hi6.M0(2131752508, null));
            mvb mvbVar3 = this.d;
            int i3 = cyb.j7;
            mvbVar3.setTag(Integer.valueOf(i3));
            ezb.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            mh6 mh6Var = this.h0;
            if (z4) {
                mh6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                mh6Var.setVisibility(8);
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
                    TLRPC.ChatFull H0 = getMessagesStorage().H0(this.a0, bf2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = H0;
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
        getNotificationCenter().b(this, rv7.V);
        getNotificationCenter().b(this, rv7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.V);
        getNotificationCenter().n(this, rv7.A1);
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
            mh6 mh6Var = this.h0;
            if (mh6Var != null && mh6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(cyb.v0(null, cyb.b6, false));
            }
        } catch (Exception e) {
            bg4.g(e, true);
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
            lz5 lz5Var = this.q0;
            if (lz5Var != null) {
                lz5Var.updateColors();
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
