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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kb2 extends e implements as7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public h96 H;
    public qqb I;
    public grb J;
    public fia K;
    public jb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public tf1 P;
    public ArrayList Q;
    public LinearLayout R;
    public hj5 S;
    public uqb T;
    public grb U;
    public gb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public cb2 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public grb d;
    public boolean d0;
    public hj5 e;
    public boolean e0;
    public hj5 f;
    public fia f0;
    public ArrayList g0;
    public eb2 h;
    public ve6 h0;
    public int i0;
    public String j0;
    public gz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public yw5 q0;
    public era r;
    public xa2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public r79 w;
    public r79 x;
    public LinearLayout y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.h7));
        hashSet.add(Integer.valueOf(wtb.g7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.w6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
    }

    public final void b0() {
        boolean z;
        era eraVar = this.r;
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
            eraVar.a(z, true);
        }
        z = true;
        eraVar.a(z, true);
    }

    public final void c0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        gz1 gz1Var = this.k0;
        if (gz1Var != null) {
            pl.r(gz1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(qf6.M0(2131748652, null));
                this.h.setTextColorByKey(wtb.p7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    eb2 eb2Var = this.h;
                    if (z) {
                        eb2Var.setText(qf6.M0(2131748648, null));
                    } else {
                        eb2Var.setText(qf6.M0(2131748647, null));
                    }
                    this.h.setTextColorByKey(wtb.p7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(qf6.M0(2131748652, null));
                    this.h.setTextColorByKey(wtb.p7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            eb2 eb2Var2 = this.h;
            if (z2) {
                eb2Var2.setText(qf6.M0(2131748650, null));
            } else {
                eb2Var2.setText(qf6.M0(2131748649, null));
            }
            this.h.setTextColorByKey(wtb.p7);
            return;
        }
        int length = str.length();
        eb2 eb2Var3 = this.h;
        if (length > 32) {
            eb2Var3.setText(qf6.M0(2131748651, null));
            this.h.setTextColorByKey(wtb.p7);
            return;
        }
        eb2Var3.setText(qf6.M0(2131748665, null));
        this.h.setTextColorByKey(wtb.F6);
        this.j0 = str;
        gz1 gz1Var2 = new gz1(this, str, (byte) 26);
        this.k0 = gz1Var2;
        pl.f3(gz1Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new bb2(this, context));
        this.r = this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new cb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, sye.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(qf6.M0(2131743569, null));
        } else {
            boolean z2 = this.b0;
            bra braVar = this.simpleActionBar;
            if (z2) {
                braVar.setTitle(qf6.M0(2131752255, null));
            } else {
                braVar.setTitle(qf6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, sye.o(-1, -2));
        hj5 hj5Var = new hj5(context, 23);
        this.f = hj5Var;
        hj5Var.setHeight(46);
        boolean z3 = this.b0;
        hj5 hj5Var2 = this.f;
        if (z3) {
            hj5Var2.setText(qf6.M0(2131752233, null));
        } else {
            hj5Var2.setText(qf6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        r79 r79Var = new r79(context, false);
        this.x = r79Var;
        if (this.b0) {
            r79Var.b(qf6.M0(2131752291, null), qf6.M0(2131752290, null), false, this.W);
        } else {
            r79Var.b(qf6.M0(2131748384, null), qf6.M0(2131748383, null), false, this.W);
        }
        this.s.addView(this.x, sye.o(-1, -2));
        this.x.setOnClickListener(new ab2(this, b));
        r79 r79Var2 = new r79(context, false);
        this.w = r79Var2;
        if (this.b0) {
            r79Var2.b(qf6.M0(2131752280, null), qf6.M0(2131752277, null), false, !this.W);
        } else {
            r79Var2.b(qf6.M0(2131748381, null), qf6.M0(2131748380, null), false, !this.W);
        }
        this.s.addView(this.w, sye.o(-1, -2));
        this.w.setOnClickListener(new ab2(this, (byte) 2));
        fia fiaVar = new fia(context, (ep9) null);
        this.K = fiaVar;
        this.n.addView(fiaVar, sye.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, sye.o(-1, -2));
        hj5 hj5Var3 = new hj5(context, 23);
        this.e = hj5Var3;
        this.E.addView(hj5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, sye.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = wtb.H6;
        uub.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = wtb.G6;
        uub.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, sye.o(-2, 36));
        l7 l7Var = new l7(b, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        uub.D(this.b, i, null);
        uub.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(qf6.M0(2131752223, null));
        uub.v(this.b, i2, null);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, sye.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, sye.o(-1, -2));
        h96 h96Var = new h96(context, this, null, true, oe2.T(this.Y));
        this.H = h96Var;
        h96Var.setDelegate(new db2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        eb2 eb2Var = new eb2(this, context, this.resourceProvider);
        this.h = eb2Var;
        eb2Var.setBottomPadding(6);
        this.n.addView(this.h, sye.o(-2, -2));
        grb grbVar = new grb(12, this.resourceProvider, context);
        this.d = grbVar;
        grbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, sye.o(-1, -2));
        ve6 ve6Var = new ve6(context);
        this.h0 = ve6Var;
        this.n.addView(ve6Var, sye.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, sye.o(-1, -2));
        fia fiaVar2 = new fia(context, (ep9) null);
        this.f0 = fiaVar2;
        this.n.addView(fiaVar2, sye.o(-1, -2));
        u1 u1Var = this.n;
        jb2 jb2Var = new jb2(this, context);
        this.L = jb2Var;
        u1Var.addView(jb2Var, sye.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        qqb qqbVar = new qqb(context);
        this.I = qqbVar;
        qqbVar.o(R.drawable.msg_link2, qf6.M0(2131748438, null), false);
        this.I.setOnClickListener(new ab2(this, (byte) 3));
        this.n.addView(this.I, sye.o(-1, -2));
        grb grbVar2 = new grb(12, this.resourceProvider, context);
        this.J = grbVar2;
        this.n.addView(grbVar2, sye.o(-1, -2));
        gb2 gb2Var = new gb2(this, context, this.Y, context);
        this.V = gb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        gb2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        gb2 gb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        grb grbVar3 = gb2Var2.e;
        boolean V = oe2.V(gb2Var2.n);
        boolean t0 = oe2.t0(gb2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            grbVar3.setText(qf6.M0(V ? 2131752260 : t0 ? 2131749149 : 2131749152, null));
        } else {
            grbVar3.setText(pl.O2(qf6.a0(null, null, V ? 2131752259 : t0 ? 2131749148 : 2131749151, "@" + vh3.q(ah7.s1(ygc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), wtb.Zl, null, new pk5(chatFull2, this, (byte) 14), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        hj5 hj5Var4 = new hj5(context, 23);
        this.S = hj5Var4;
        hj5Var4.setHeight(46);
        this.S.setText(qf6.M0(2131745576, null));
        this.R.addView(this.S, sye.o(-1, -2));
        uqb uqbVar = new uqb(context);
        this.T = uqbVar;
        uqbVar.f(qf6.M0(2131745774, null), this.c0, false);
        this.T.setOnClickListener(new ab2(this, (byte) 4));
        this.R.addView(this.T, sye.o(-1, -2));
        this.U = new grb(12, this.resourceProvider, context);
        if (!this.b0 || oe2.n0(this.Y)) {
            this.U.setText(qf6.M0(2131745772, null));
        } else {
            this.U.setText(qf6.M0(2131745773, null));
        }
        this.R.addView(this.U, sye.o(-1, -2));
        String K = oe2.K(this.Y, true);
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
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new r91((byte) 3, this, z)), this.classGuid);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                h0();
                return;
            }
            return;
        }
        if (i == es7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                so5 so5Var = this.parentLayout;
                if (so5Var == null || so5Var.getLastFragment() != this) {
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
        pl.f3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = oe2.K(this.Y, true);
            final byte b2 = 0;
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pl.B3(this.h);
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
                if (!oe2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) { // from class: ya2
                        public final /* synthetic */ kb2 b;

                        {
                            this.b = this;
                        }

                        @Override // jj7
                        public final void run(long j) {
                            byte b4 = b;
                            kb2 kb2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        kb2Var.a0 = j;
                                        kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j));
                                        kb2Var.e0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        kb2Var.a0 = j;
                                        kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j));
                                        kb2Var.e0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        kb2Var.a0 = j;
                                        kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j));
                                        ah7 messagesController = kb2Var.getMessagesController();
                                        long j2 = -kb2Var.a0;
                                        TLRPC.Chat chat = kb2Var.Y;
                                        boolean z2 = kb2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        kb2Var.e0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                ah7 messagesController = getMessagesController();
                long j = this.a0;
                xa2 xa2Var = new xa2(this, b);
                xa2 xa2Var2 = new xa2(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new yd7(messagesController, j, obj, xa2Var, this, tL_channels_updateUsername, xa2Var2), 64);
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
                    tL_channels_deactivateAllUsernames.channel = ah7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new wa2(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!oe2.T(chat)) {
                        g0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) { // from class: ya2
                            public final /* synthetic */ kb2 b;

                            {
                                this.b = this;
                            }

                            @Override // jj7
                            public final void run(long j2) {
                                byte b4 = b3;
                                kb2 kb2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            kb2Var.a0 = j2;
                                            kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            kb2Var.e0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            kb2Var.a0 = j2;
                                            kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            kb2Var.e0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            kb2Var.a0 = j2;
                                            kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ah7 messagesController2 = kb2Var.getMessagesController();
                                            long j22 = -kb2Var.a0;
                                            TLRPC.Chat chat2 = kb2Var.Y;
                                            boolean z22 = kb2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            kb2Var.e0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    ah7 messagesController2 = getMessagesController();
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
                    if (!this.b0 && !oe2.T(this.Y)) {
                        gb2 gb2Var = this.V;
                        if (gb2Var.f || gb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) { // from class: ya2
                                public final /* synthetic */ kb2 b;

                                {
                                    this.b = this;
                                }

                                @Override // jj7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    kb2 kb2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                kb2Var.a0 = j22;
                                                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                kb2Var.e0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                kb2Var.a0 = j22;
                                                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                kb2Var.e0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                kb2Var.a0 = j22;
                                                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ah7 messagesController22 = kb2Var.getMessagesController();
                                                long j222 = -kb2Var.a0;
                                                TLRPC.Chat chat22 = kb2Var.Y;
                                                boolean z22 = kb2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                kb2Var.e0();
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
                        ah7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ga5(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        ah7 messagesController4 = getMessagesController();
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
        k86 k86Var = new k86(2, this.currentAccount, null, getParentActivity(), this);
        k86Var.m2 = this.b0;
        k86Var.y2 = new xa2(this, (byte) 0);
        showDialog(k86Var);
    }

    public final void g0(boolean z) {
        if (!z) {
            pl.r(this.r0);
        }
        era eraVar = this.r;
        if (eraVar != null) {
            eraVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final y3a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = wtb.i6;
        arrayList.add(new wub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub((View) null, 4, new Class[]{osb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = wtb.d6;
        arrayList.add(new wub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.T, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.T, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        arrayList.add(new wub(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.h0, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    public final void h0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            grb grbVar = this.d;
            int i2 = wtb.B6;
            grbVar.setTag(Integer.valueOf(i2));
            uub.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            fia fiaVar = this.K;
            if (z) {
                fiaVar.setVisibility(8);
            } else {
                fiaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            grb grbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                grbVar2.setText(qf6.M0(z3 ? 2131752289 : 2131752224, null));
                this.e.setText(this.W ? qf6.M0(2131752367, null) : qf6.M0(2131752349, null));
            } else {
                grbVar2.setText(qf6.M0(z3 ? 2131748382 : 2131748379, null));
                this.e.setText(this.W ? qf6.M0(2131752367, null) : qf6.M0(2131752349, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : pl.M(7.0f));
            h96 h96Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            h96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            eb2 eb2Var = this.h;
            eb2Var.setVisibility((this.W || eb2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(qf6.M0((N0 != null && N0.paid_media_allowed && oe2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748436 : 2131748437, null));
        } else {
            this.d.setText(qf6.M0(2131752506, null));
            grb grbVar3 = this.d;
            int i3 = wtb.p7;
            grbVar3.setTag(Integer.valueOf(i3));
            uub.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            ve6 ve6Var = this.h0;
            if (z4) {
                ve6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                ve6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        gb2 gb2Var = this.V;
        if (gb2Var != null) {
            gb2Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            gb2 gb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            gb2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        jb2 jb2Var = this.L;
        if (jb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            jb2Var.setVisibility(i);
        }
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        l7 l7Var;
        super.onBecomeFullyVisible();
        if (!this.o0 || (l7Var = this.b) == null) {
            return;
        }
        l7Var.requestFocus();
        pl.G3(this.b);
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
                    TLRPC.ChatFull F0 = getMessagesStorage().F0(this.a0, oe2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = F0;
                }
            }
            return false;
        }
        this.W = (z || oe2.t0(this.Y)) ? false : true;
        this.b0 = oe2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !oe2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new wa2(this, (byte) 3));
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
        getNotificationCenter().b(this, es7.T);
        getNotificationCenter().b(this, es7.y1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.T);
        getNotificationCenter().n(this, es7.y1);
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pl.X2(getParentActivity(), this.classGuid);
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
            ve6 ve6Var = this.h0;
            if (ve6Var != null && ve6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(wtb.w0(null, wtb.h6, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof kb) {
                        kb kbVar = (kb) childAt;
                        kbVar.d.p(kbVar.f);
                        kbVar.a.invalidate();
                    }
                }
            }
            yw5 yw5Var = this.q0;
            if (yw5Var != null) {
                yw5Var.updateColors();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
