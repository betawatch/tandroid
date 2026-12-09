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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tb2 extends e implements zu7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public cb6 H;
    public gtb I;
    public wtb J;
    public ska K;
    public sb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public cg1 P;
    public ArrayList Q;
    public LinearLayout R;
    public zk5 S;
    public ktb T;
    public wtb U;
    public pb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public lb2 a;
    public long a0;
    public n7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public wtb d;
    public boolean d0;
    public zk5 e;
    public boolean e0;
    public zk5 f;
    public ska f0;
    public ArrayList g0;
    public nb2 h;
    public pg6 h0;
    public int i0;
    public String j0;
    public kz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public py5 q0;
    public aua r;
    public gb2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public oa9 w;
    public oa9 x;
    public LinearLayout y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.h7));
        hashSet.add(Integer.valueOf(nwb.g7));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.w6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
    }

    public final void b0() {
        boolean z;
        aua auaVar = this.r;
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
            auaVar.a(z, true);
        }
        z = true;
        auaVar.a(z, true);
    }

    public final void c0(String str) {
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
                this.h.setText(kh6.M0(2131748644, null));
                this.h.setTextColorByKey(nwb.p7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    nb2 nb2Var = this.h;
                    if (z) {
                        nb2Var.setText(kh6.M0(2131748640, null));
                    } else {
                        nb2Var.setText(kh6.M0(2131748639, null));
                    }
                    this.h.setTextColorByKey(nwb.p7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(kh6.M0(2131748644, null));
                    this.h.setTextColorByKey(nwb.p7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            nb2 nb2Var2 = this.h;
            if (z2) {
                nb2Var2.setText(kh6.M0(2131748642, null));
            } else {
                nb2Var2.setText(kh6.M0(2131748641, null));
            }
            this.h.setTextColorByKey(nwb.p7);
            return;
        }
        int length = str.length();
        nb2 nb2Var3 = this.h;
        if (length > 32) {
            nb2Var3.setText(kh6.M0(2131748643, null));
            this.h.setTextColorByKey(nwb.p7);
            return;
        }
        nb2Var3.setText(kh6.M0(2131748657, null));
        this.h.setTextColorByKey(nwb.F6);
        this.j0 = str;
        kz1 kz1Var2 = new kz1(this, str, (byte) 27);
        this.k0 = kz1Var2;
        bm.g3(kz1Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new kb2(this, context));
        this.r = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new lb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, k1f.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(kh6.M0(2131743518, null));
        } else {
            boolean z2 = this.b0;
            xta xtaVar = this.simpleActionBar;
            if (z2) {
                xtaVar.setTitle(kh6.M0(2131752256, null));
            } else {
                xtaVar.setTitle(kh6.M0(2131749138, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, k1f.o(-1, -2));
        zk5 zk5Var = new zk5(context, 23);
        this.f = zk5Var;
        zk5Var.setHeight(46);
        boolean z3 = this.b0;
        zk5 zk5Var2 = this.f;
        if (z3) {
            zk5Var2.setText(kh6.M0(2131752234, null));
        } else {
            zk5Var2.setText(kh6.M0(2131749129, null));
        }
        this.s.addView(this.f);
        oa9 oa9Var = new oa9(context, false);
        this.x = oa9Var;
        if (this.b0) {
            oa9Var.b(kh6.M0(2131752292, null), kh6.M0(2131752291, null), false, this.W);
        } else {
            oa9Var.b(kh6.M0(2131748376, null), kh6.M0(2131748375, null), false, this.W);
        }
        this.s.addView(this.x, k1f.o(-1, -2));
        this.x.setOnClickListener(new jb2(this, b));
        oa9 oa9Var2 = new oa9(context, false);
        this.w = oa9Var2;
        if (this.b0) {
            oa9Var2.b(kh6.M0(2131752281, null), kh6.M0(2131752278, null), false, !this.W);
        } else {
            oa9Var2.b(kh6.M0(2131748373, null), kh6.M0(2131748372, null), false, !this.W);
        }
        this.s.addView(this.w, k1f.o(-1, -2));
        this.w.setOnClickListener(new jb2(this, (byte) 2));
        ska skaVar = new ska(context, (op9) null);
        this.K = skaVar;
        this.n.addView(skaVar, k1f.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, k1f.o(-1, -2));
        zk5 zk5Var3 = new zk5(context, 23);
        this.e = zk5Var3;
        this.E.addView(zk5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, k1f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = nwb.H6;
        lxb.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = nwb.G6;
        lxb.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, k1f.o(-2, 36));
        n7 n7Var = new n7(b, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        lxb.D(this.b, i, null);
        lxb.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(kh6.M0(2131752224, null));
        lxb.v(this.b, i2, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, k1f.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, k1f.o(-1, -2));
        cb6 cb6Var = new cb6(context, this, null, true, we2.T(this.Y));
        this.H = cb6Var;
        cb6Var.setDelegate(new mb2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        nb2 nb2Var = new nb2(this, context, this.resourceProvider);
        this.h = nb2Var;
        nb2Var.setBottomPadding(6);
        this.n.addView(this.h, k1f.o(-2, -2));
        wtb wtbVar = new wtb(12, this.resourceProvider, context);
        this.d = wtbVar;
        wtbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, k1f.o(-1, -2));
        pg6 pg6Var = new pg6(context);
        this.h0 = pg6Var;
        this.n.addView(pg6Var, k1f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, k1f.o(-1, -2));
        ska skaVar2 = new ska(context, (op9) null);
        this.f0 = skaVar2;
        this.n.addView(skaVar2, k1f.o(-1, -2));
        u1 u1Var = this.n;
        sb2 sb2Var = new sb2(this, context);
        this.L = sb2Var;
        u1Var.addView(sb2Var, k1f.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        gtb gtbVar = new gtb(context);
        this.I = gtbVar;
        gtbVar.o(R.drawable.msg_link2, kh6.M0(2131748430, null), false);
        this.I.setOnClickListener(new jb2(this, (byte) 3));
        this.n.addView(this.I, k1f.o(-1, -2));
        wtb wtbVar2 = new wtb(12, this.resourceProvider, context);
        this.J = wtbVar2;
        this.n.addView(wtbVar2, k1f.o(-1, -2));
        pb2 pb2Var = new pb2(this, context, this.Y, context);
        this.V = pb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        pb2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        pb2 pb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        wtb wtbVar3 = pb2Var2.e;
        boolean V = we2.V(pb2Var2.n);
        boolean t0 = we2.t0(pb2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            wtbVar3.setText(kh6.M0(V ? 2131752261 : t0 ? 2131749141 : 2131749144, null));
        } else {
            wtbVar3.setText(bm.P2(kh6.a0(null, null, V ? 2131752260 : t0 ? 2131749140 : 2131749143, "@" + gi3.q(xi7.s1(njc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), nwb.Xl, null, new ui5(chatFull2, this, (byte) 19), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        zk5 zk5Var4 = new zk5(context, 23);
        this.S = zk5Var4;
        zk5Var4.setHeight(46);
        this.S.setText(kh6.M0(2131745527, null));
        this.R.addView(this.S, k1f.o(-1, -2));
        ktb ktbVar = new ktb(context);
        this.T = ktbVar;
        ktbVar.f(kh6.M0(2131745725, null), this.c0, false);
        this.T.setOnClickListener(new jb2(this, (byte) 4));
        this.R.addView(this.T, k1f.o(-1, -2));
        this.U = new wtb(12, this.resourceProvider, context);
        if (!this.b0 || we2.n0(this.Y)) {
            this.U.setText(kh6.M0(2131745723, null));
        } else {
            this.U.setText(kh6.M0(2131745724, null));
        }
        this.R.addView(this.U, k1f.o(-1, -2));
        String K = we2.K(this.Y, true);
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
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new ca1((byte) 3, this, z)), this.classGuid);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                h0();
                return;
            }
            return;
        }
        if (i == dv7.A1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                jq5 jq5Var = this.parentLayout;
                if (jq5Var == null || jq5Var.getLastFragment() != this) {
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
        bm.g3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = we2.K(this.Y, true);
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
                if (!we2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new gl7(this) { // from class: hb2
                        public final /* synthetic */ tb2 b;

                        {
                            this.b = this;
                        }

                        @Override // gl7
                        public final void run(long j) {
                            byte b4 = b;
                            tb2 tb2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        tb2Var.a0 = j;
                                        tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j));
                                        tb2Var.e0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        tb2Var.a0 = j;
                                        tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j));
                                        tb2Var.e0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        tb2Var.a0 = j;
                                        tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j));
                                        xi7 messagesController = tb2Var.getMessagesController();
                                        long j2 = -tb2Var.a0;
                                        TLRPC.Chat chat = tb2Var.Y;
                                        boolean z2 = tb2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        tb2Var.e0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                xi7 messagesController = getMessagesController();
                long j = this.a0;
                gb2 gb2Var = new gb2(this, b);
                gb2 gb2Var2 = new gb2(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new xf7(messagesController, j, obj, gb2Var, this, tL_channels_updateUsername, gb2Var2), 64);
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
                    tL_channels_deactivateAllUsernames.channel = xi7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new fb2(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!we2.T(chat)) {
                        g0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new gl7(this) { // from class: hb2
                            public final /* synthetic */ tb2 b;

                            {
                                this.b = this;
                            }

                            @Override // gl7
                            public final void run(long j2) {
                                byte b4 = b3;
                                tb2 tb2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            tb2Var.a0 = j2;
                                            tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            tb2Var.e0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            tb2Var.a0 = j2;
                                            tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            tb2Var.e0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            tb2Var.a0 = j2;
                                            tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            xi7 messagesController2 = tb2Var.getMessagesController();
                                            long j22 = -tb2Var.a0;
                                            TLRPC.Chat chat2 = tb2Var.Y;
                                            boolean z22 = tb2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            tb2Var.e0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    xi7 messagesController2 = getMessagesController();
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
                    if (!this.b0 && !we2.T(this.Y)) {
                        pb2 pb2Var = this.V;
                        if (pb2Var.f || pb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new gl7(this) { // from class: hb2
                                public final /* synthetic */ tb2 b;

                                {
                                    this.b = this;
                                }

                                @Override // gl7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    tb2 tb2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                tb2Var.a0 = j22;
                                                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                tb2Var.e0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                tb2Var.a0 = j22;
                                                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                tb2Var.e0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                tb2Var.a0 = j22;
                                                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                xi7 messagesController22 = tb2Var.getMessagesController();
                                                long j222 = -tb2Var.a0;
                                                TLRPC.Chat chat22 = tb2Var.Y;
                                                boolean z22 = tb2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                tb2Var.e0();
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
                        xi7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new zb5(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        xi7 messagesController4 = getMessagesController();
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
        fa6 fa6Var = new fa6(2, this.currentAccount, null, getParentActivity(), this);
        fa6Var.m2 = this.b0;
        fa6Var.y2 = new gb2(this, (byte) 0);
        showDialog(fa6Var);
    }

    public final void g0(boolean z) {
        if (!z) {
            bm.r(this.r0);
        }
        aua auaVar = this.r;
        if (auaVar != null) {
            auaVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k6a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = nwb.i6;
        arrayList.add(new nxb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb((View) null, 4, new Class[]{evb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = nwb.d6;
        arrayList.add(new nxb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.T, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.T, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
        arrayList.add(new nxb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.h0, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        return arrayList;
    }

    public final void h0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            wtb wtbVar = this.d;
            int i2 = nwb.B6;
            wtbVar.setTag(Integer.valueOf(i2));
            lxb.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            ska skaVar = this.K;
            if (z) {
                skaVar.setVisibility(8);
            } else {
                skaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            wtb wtbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                wtbVar2.setText(kh6.M0(z3 ? 2131752290 : 2131752225, null));
                this.e.setText(this.W ? kh6.M0(2131752368, null) : kh6.M0(2131752350, null));
            } else {
                wtbVar2.setText(kh6.M0(z3 ? 2131748374 : 2131748371, null));
                this.e.setText(this.W ? kh6.M0(2131752368, null) : kh6.M0(2131752350, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : bm.M(7.0f));
            cb6 cb6Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            cb6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            nb2 nb2Var = this.h;
            nb2Var.setVisibility((this.W || nb2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(kh6.M0((N0 != null && N0.paid_media_allowed && we2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748428 : 2131748429, null));
        } else {
            this.d.setText(kh6.M0(2131752507, null));
            wtb wtbVar3 = this.d;
            int i3 = nwb.p7;
            wtbVar3.setTag(Integer.valueOf(i3));
            lxb.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            pg6 pg6Var = this.h0;
            if (z4) {
                pg6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                pg6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        pb2 pb2Var = this.V;
        if (pb2Var != null) {
            pb2Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            pb2 pb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            pb2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        sb2 sb2Var = this.L;
        if (sb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            sb2Var.setVisibility(i);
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
                    TLRPC.ChatFull F0 = getMessagesStorage().F0(this.a0, we2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = F0;
                }
            }
            return false;
        }
        this.W = (z || we2.t0(this.Y)) ? false : true;
        this.b0 = we2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !we2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new fb2(this, (byte) 3));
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
        getNotificationCenter().b(this, dv7.V);
        getNotificationCenter().b(this, dv7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.V);
        getNotificationCenter().n(this, dv7.A1);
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
            pg6 pg6Var = this.h0;
            if (pg6Var != null && pg6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(nwb.x0(null, nwb.h6, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
            py5 py5Var = this.q0;
            if (py5Var != null) {
                py5Var.updateColors();
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
