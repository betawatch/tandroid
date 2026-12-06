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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ob2 extends e implements ut7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public w96 H;
    public ksb I;
    public atb J;
    public xja K;
    public nb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public yf1 P;
    public ArrayList Q;
    public LinearLayout R;
    public vj5 S;
    public osb T;
    public atb U;
    public kb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public gb2 a;
    public long a0;
    public n7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public atb d;
    public boolean d0;
    public vj5 e;
    public boolean e0;
    public vj5 f;
    public xja f0;
    public ArrayList g0;
    public ib2 h;
    public kf6 h0;
    public int i0;
    public String j0;
    public kz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public lx5 q0;
    public dta r;
    public bb2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public j99 w;
    public j99 x;
    public LinearLayout y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.h7));
        hashSet.add(Integer.valueOf(svb.g7));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.w6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
    }

    public final void b0() {
        boolean z;
        dta dtaVar = this.r;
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
            dtaVar.a(z, true);
        }
        z = true;
        dtaVar.a(z, true);
    }

    public final void c0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        kz1 kz1Var = this.k0;
        if (kz1Var != null) {
            ul.r(kz1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(fg6.M0(2131748653, null));
                this.h.setTextColorByKey(svb.p7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    ib2 ib2Var = this.h;
                    if (z) {
                        ib2Var.setText(fg6.M0(2131748649, null));
                    } else {
                        ib2Var.setText(fg6.M0(2131748648, null));
                    }
                    this.h.setTextColorByKey(svb.p7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(fg6.M0(2131748653, null));
                    this.h.setTextColorByKey(svb.p7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            ib2 ib2Var2 = this.h;
            if (z2) {
                ib2Var2.setText(fg6.M0(2131748651, null));
            } else {
                ib2Var2.setText(fg6.M0(2131748650, null));
            }
            this.h.setTextColorByKey(svb.p7);
            return;
        }
        int length = str.length();
        ib2 ib2Var3 = this.h;
        if (length > 32) {
            ib2Var3.setText(fg6.M0(2131748652, null));
            this.h.setTextColorByKey(svb.p7);
            return;
        }
        ib2Var3.setText(fg6.M0(2131748666, null));
        this.h.setTextColorByKey(svb.F6);
        this.j0 = str;
        kz1 kz1Var2 = new kz1(this, str, (byte) 26);
        this.k0 = kz1Var2;
        ul.f3(kz1Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fb2(this, context));
        this.r = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new gb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, n0f.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(fg6.M0(2131743527, null));
        } else {
            boolean z2 = this.b0;
            ata ataVar = this.simpleActionBar;
            if (z2) {
                ataVar.setTitle(fg6.M0(2131752256, null));
            } else {
                ataVar.setTitle(fg6.M0(2131749147, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, n0f.o(-1, -2));
        vj5 vj5Var = new vj5(context, 23);
        this.f = vj5Var;
        vj5Var.setHeight(46);
        boolean z3 = this.b0;
        vj5 vj5Var2 = this.f;
        if (z3) {
            vj5Var2.setText(fg6.M0(2131752234, null));
        } else {
            vj5Var2.setText(fg6.M0(2131749138, null));
        }
        this.s.addView(this.f);
        j99 j99Var = new j99(context, false);
        this.x = j99Var;
        if (this.b0) {
            j99Var.b(fg6.M0(2131752292, null), fg6.M0(2131752291, null), false, this.W);
        } else {
            j99Var.b(fg6.M0(2131748385, null), fg6.M0(2131748384, null), false, this.W);
        }
        this.s.addView(this.x, n0f.o(-1, -2));
        this.x.setOnClickListener(new eb2(this, b));
        j99 j99Var2 = new j99(context, false);
        this.w = j99Var2;
        if (this.b0) {
            j99Var2.b(fg6.M0(2131752281, null), fg6.M0(2131752278, null), false, !this.W);
        } else {
            j99Var2.b(fg6.M0(2131748382, null), fg6.M0(2131748381, null), false, !this.W);
        }
        this.s.addView(this.w, n0f.o(-1, -2));
        this.w.setOnClickListener(new eb2(this, (byte) 2));
        xja xjaVar = new xja(context, (to9) null);
        this.K = xjaVar;
        this.n.addView(xjaVar, n0f.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, n0f.o(-1, -2));
        vj5 vj5Var3 = new vj5(context, 23);
        this.e = vj5Var3;
        this.E.addView(vj5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, n0f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = svb.H6;
        qwb.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = svb.G6;
        qwb.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, n0f.o(-2, 36));
        n7 n7Var = new n7(b, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        qwb.D(this.b, i, null);
        qwb.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(fg6.M0(2131752224, null));
        qwb.v(this.b, i2, null);
        this.b.setCursorSize(ul.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, n0f.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, n0f.o(-1, -2));
        w96 w96Var = new w96(context, this, null, true, se2.T(this.Y));
        this.H = w96Var;
        w96Var.setDelegate(new hb2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        ib2 ib2Var = new ib2(this, context, this.resourceProvider);
        this.h = ib2Var;
        ib2Var.setBottomPadding(6);
        this.n.addView(this.h, n0f.o(-2, -2));
        atb atbVar = new atb(12, this.resourceProvider, context);
        this.d = atbVar;
        atbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, n0f.o(-1, -2));
        kf6 kf6Var = new kf6(context);
        this.h0 = kf6Var;
        this.n.addView(kf6Var, n0f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, n0f.o(-1, -2));
        xja xjaVar2 = new xja(context, (to9) null);
        this.f0 = xjaVar2;
        this.n.addView(xjaVar2, n0f.o(-1, -2));
        u1 u1Var = this.n;
        nb2 nb2Var = new nb2(this, context);
        this.L = nb2Var;
        u1Var.addView(nb2Var, n0f.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        ksb ksbVar = new ksb(context);
        this.I = ksbVar;
        ksbVar.o(R.drawable.msg_link2, fg6.M0(2131748439, null), false);
        this.I.setOnClickListener(new eb2(this, (byte) 3));
        this.n.addView(this.I, n0f.o(-1, -2));
        atb atbVar2 = new atb(12, this.resourceProvider, context);
        this.J = atbVar2;
        this.n.addView(atbVar2, n0f.o(-1, -2));
        kb2 kb2Var = new kb2(this, context, this.Y, context);
        this.V = kb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        kb2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        kb2 kb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        atb atbVar3 = kb2Var2.e;
        boolean V = se2.V(kb2Var2.n);
        boolean t0 = se2.t0(kb2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            atbVar3.setText(fg6.M0(V ? 2131752261 : t0 ? 2131749150 : 2131749153, null));
        } else {
            atbVar3.setText(ul.O2(fg6.a0(null, null, V ? 2131752260 : t0 ? 2131749149 : 2131749152, "@" + ai3.q(qh7.s1(uic.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), svb.Xl, null, new uh5(chatFull2, this, (byte) 16), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        vj5 vj5Var4 = new vj5(context, 23);
        this.S = vj5Var4;
        vj5Var4.setHeight(46);
        this.S.setText(fg6.M0(2131745536, null));
        this.R.addView(this.S, n0f.o(-1, -2));
        osb osbVar = new osb(context);
        this.T = osbVar;
        osbVar.f(fg6.M0(2131745734, null), this.c0, false);
        this.T.setOnClickListener(new eb2(this, (byte) 4));
        this.R.addView(this.T, n0f.o(-1, -2));
        this.U = new atb(12, this.resourceProvider, context);
        if (!this.b0 || se2.n0(this.Y)) {
            this.U.setText(fg6.M0(2131745732, null));
        } else {
            this.U.setText(fg6.M0(2131745733, null));
        }
        this.R.addView(this.U, n0f.o(-1, -2));
        String K = se2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        h0();
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new w91((byte) 3, this, z)), this.classGuid);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                h0();
                return;
            }
            return;
        }
        if (i == yt7.A1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                fp5 fp5Var = this.parentLayout;
                if (fp5Var == null || fp5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    public final void e0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        ul.f3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = se2.K(this.Y, true);
            final byte b2 = 0;
            if (!this.W) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        ul.B3(this.h);
                        g0(false);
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
                if (!se2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new ak7(this) { // from class: cb2
                        public final /* synthetic */ ob2 b;

                        {
                            this.b = this;
                        }

                        @Override // ak7
                        public final void run(long j) {
                            byte b4 = b;
                            ob2 ob2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        ob2Var.a0 = j;
                                        ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j));
                                        ob2Var.e0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        ob2Var.a0 = j;
                                        ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j));
                                        ob2Var.e0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        ob2Var.a0 = j;
                                        ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j));
                                        qh7 messagesController = ob2Var.getMessagesController();
                                        long j2 = -ob2Var.a0;
                                        TLRPC.Chat chat = ob2Var.Y;
                                        boolean z2 = ob2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        ob2Var.e0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                qh7 messagesController = getMessagesController();
                long j = this.a0;
                bb2 bb2Var = new bb2(this, b);
                bb2 bb2Var2 = new bb2(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new se7(messagesController, j, obj, bb2Var, this, tL_channels_updateUsername, bb2Var2), 64);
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
                    tL_channels_deactivateAllUsernames.channel = qh7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new ab2(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!se2.T(chat)) {
                        g0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new ak7(this) { // from class: cb2
                            public final /* synthetic */ ob2 b;

                            {
                                this.b = this;
                            }

                            @Override // ak7
                            public final void run(long j2) {
                                byte b4 = b3;
                                ob2 ob2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            ob2Var.a0 = j2;
                                            ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ob2Var.e0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            ob2Var.a0 = j2;
                                            ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ob2Var.e0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            ob2Var.a0 = j2;
                                            ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j2));
                                            qh7 messagesController2 = ob2Var.getMessagesController();
                                            long j22 = -ob2Var.a0;
                                            TLRPC.Chat chat2 = ob2Var.Y;
                                            boolean z22 = ob2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            ob2Var.e0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    qh7 messagesController2 = getMessagesController();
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
                    if (!this.b0 && !se2.T(this.Y)) {
                        kb2 kb2Var = this.V;
                        if (kb2Var.f || kb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new ak7(this) { // from class: cb2
                                public final /* synthetic */ ob2 b;

                                {
                                    this.b = this;
                                }

                                @Override // ak7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    ob2 ob2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                ob2Var.a0 = j22;
                                                ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ob2Var.e0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                ob2Var.a0 = j22;
                                                ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ob2Var.e0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                ob2Var.a0 = j22;
                                                ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(j22));
                                                qh7 messagesController22 = ob2Var.getMessagesController();
                                                long j222 = -ob2Var.a0;
                                                TLRPC.Chat chat22 = ob2Var.Y;
                                                boolean z22 = ob2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                ob2Var.e0();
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
                        qh7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ua5(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        qh7 messagesController4 = getMessagesController();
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

    public final void f0() {
        if (getParentActivity() == null) {
            return;
        }
        z86 z86Var = new z86(2, this.currentAccount, null, getParentActivity(), this);
        z86Var.m2 = this.b0;
        z86Var.y2 = new bb2(this, (byte) 0);
        showDialog(z86Var);
    }

    public final void g0(boolean z) {
        if (!z) {
            ul.r(this.r0);
        }
        dta dtaVar = this.r;
        if (dtaVar != null) {
            dtaVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q5a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = svb.i6;
        arrayList.add(new swb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb((View) null, 4, new Class[]{iub.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = svb.d6;
        arrayList.add(new swb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.T, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.T, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
        arrayList.add(new swb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.h0, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        return arrayList;
    }

    public final void h0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            atb atbVar = this.d;
            int i2 = svb.B6;
            atbVar.setTag(Integer.valueOf(i2));
            qwb.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            xja xjaVar = this.K;
            if (z) {
                xjaVar.setVisibility(8);
            } else {
                xjaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            atb atbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                atbVar2.setText(fg6.M0(z3 ? 2131752290 : 2131752225, null));
                this.e.setText(this.W ? fg6.M0(2131752368, null) : fg6.M0(2131752350, null));
            } else {
                atbVar2.setText(fg6.M0(z3 ? 2131748383 : 2131748380, null));
                this.e.setText(this.W ? fg6.M0(2131752368, null) : fg6.M0(2131752350, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : ul.M(7.0f));
            w96 w96Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            w96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            ib2 ib2Var = this.h;
            ib2Var.setVisibility((this.W || ib2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(fg6.M0((N0 != null && N0.paid_media_allowed && se2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748437 : 2131748438, null));
        } else {
            this.d.setText(fg6.M0(2131752507, null));
            atb atbVar3 = this.d;
            int i3 = svb.p7;
            atbVar3.setTag(Integer.valueOf(i3));
            qwb.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            kf6 kf6Var = this.h0;
            if (z4) {
                kf6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                kf6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        kb2 kb2Var = this.V;
        if (kb2Var != null) {
            kb2Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            kb2 kb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            kb2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        nb2 nb2Var = this.L;
        if (nb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            nb2Var.setVisibility(i);
        }
        b0();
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
        ul.G3(this.b);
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
                    TLRPC.ChatFull F0 = getMessagesStorage().F0(this.a0, se2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = F0;
                }
            }
            return false;
        }
        this.W = (z || se2.t0(this.Y)) ? false : true;
        this.b0 = se2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !se2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new ab2(this, (byte) 3));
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
        getNotificationCenter().b(this, yt7.V);
        getNotificationCenter().b(this, yt7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.V);
        getNotificationCenter().n(this, yt7.A1);
        ul.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ul.X2(getParentActivity(), this.classGuid);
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
            kf6 kf6Var = this.h0;
            if (kf6Var != null && kf6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(svb.x0(null, svb.h6, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof mb) {
                        mb mbVar = (mb) childAt;
                        mbVar.d.p(mbVar.f);
                        mbVar.a.invalidate();
                    }
                }
            }
            lx5 lx5Var = this.q0;
            if (lx5Var != null) {
                lx5Var.updateColors();
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
