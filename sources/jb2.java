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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jb2 extends e implements zr7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public f96 H;
    public pqb I;
    public frb J;
    public eia K;
    public ib2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public sf1 P;
    public ArrayList Q;
    public LinearLayout R;
    public fj5 S;
    public tqb T;
    public frb U;
    public fb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public bb2 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public frb d;
    public boolean d0;
    public fj5 e;
    public boolean e0;
    public fj5 f;
    public eia f0;
    public ArrayList g0;
    public db2 h;
    public te6 h0;
    public int i0;
    public String j0;
    public fz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public ww5 q0;
    public dra r;
    public wa2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public q79 w;
    public q79 x;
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
        dra draVar = this.r;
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
            draVar.a(z, true);
        }
        z = true;
        draVar.a(z, true);
    }

    public final void c0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        fz1 fz1Var = this.k0;
        if (fz1Var != null) {
            ol.r(fz1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(of6.M0(2131748652, null));
                this.h.setTextColorByKey(wtb.p7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    db2 db2Var = this.h;
                    if (z) {
                        db2Var.setText(of6.M0(2131748648, null));
                    } else {
                        db2Var.setText(of6.M0(2131748647, null));
                    }
                    this.h.setTextColorByKey(wtb.p7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(of6.M0(2131748652, null));
                    this.h.setTextColorByKey(wtb.p7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            db2 db2Var2 = this.h;
            if (z2) {
                db2Var2.setText(of6.M0(2131748650, null));
            } else {
                db2Var2.setText(of6.M0(2131748649, null));
            }
            this.h.setTextColorByKey(wtb.p7);
            return;
        }
        int length = str.length();
        db2 db2Var3 = this.h;
        if (length > 32) {
            db2Var3.setText(of6.M0(2131748651, null));
            this.h.setTextColorByKey(wtb.p7);
            return;
        }
        db2Var3.setText(of6.M0(2131748665, null));
        this.h.setTextColorByKey(wtb.F6);
        this.j0 = str;
        fz1 fz1Var2 = new fz1(this, str, (byte) 26);
        this.k0 = fz1Var2;
        ol.e3(fz1Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ab2(this, context));
        this.r = this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new bb2(this, context, this.n, this.resourceProvider);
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
            this.simpleActionBar.setTitle(of6.M0(2131743571, null));
        } else {
            boolean z2 = this.b0;
            ara araVar = this.simpleActionBar;
            if (z2) {
                araVar.setTitle(of6.M0(2131752255, null));
            } else {
                araVar.setTitle(of6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, sye.o(-1, -2));
        fj5 fj5Var = new fj5(context, 23);
        this.f = fj5Var;
        fj5Var.setHeight(46);
        boolean z3 = this.b0;
        fj5 fj5Var2 = this.f;
        if (z3) {
            fj5Var2.setText(of6.M0(2131752233, null));
        } else {
            fj5Var2.setText(of6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        q79 q79Var = new q79(context, false);
        this.x = q79Var;
        if (this.b0) {
            q79Var.b(of6.M0(2131752291, null), of6.M0(2131752290, null), false, this.W);
        } else {
            q79Var.b(of6.M0(2131748384, null), of6.M0(2131748383, null), false, this.W);
        }
        this.s.addView(this.x, sye.o(-1, -2));
        this.x.setOnClickListener(new za2(this, b));
        q79 q79Var2 = new q79(context, false);
        this.w = q79Var2;
        if (this.b0) {
            q79Var2.b(of6.M0(2131752280, null), of6.M0(2131752277, null), false, !this.W);
        } else {
            q79Var2.b(of6.M0(2131748381, null), of6.M0(2131748380, null), false, !this.W);
        }
        this.s.addView(this.w, sye.o(-1, -2));
        this.w.setOnClickListener(new za2(this, (byte) 2));
        eia eiaVar = new eia(context, (cn9) null);
        this.K = eiaVar;
        this.n.addView(eiaVar, sye.o(-1, -2));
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
        fj5 fj5Var3 = new fj5(context, 23);
        this.e = fj5Var3;
        this.E.addView(fj5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, sye.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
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
        this.b.setHint(of6.M0(2131752223, null));
        uub.v(this.b, i2, null);
        this.b.setCursorSize(ol.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, sye.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, sye.o(-1, -2));
        f96 f96Var = new f96(context, this, null, true, ne2.T(this.Y));
        this.H = f96Var;
        f96Var.setDelegate(new cb2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        db2 db2Var = new db2(this, context, this.resourceProvider);
        this.h = db2Var;
        db2Var.setBottomPadding(6);
        this.n.addView(this.h, sye.o(-2, -2));
        frb frbVar = new frb(12, this.resourceProvider, context);
        this.d = frbVar;
        frbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, sye.o(-1, -2));
        te6 te6Var = new te6(context);
        this.h0 = te6Var;
        this.n.addView(te6Var, sye.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, sye.o(-1, -2));
        eia eiaVar2 = new eia(context, (cn9) null);
        this.f0 = eiaVar2;
        this.n.addView(eiaVar2, sye.o(-1, -2));
        u1 u1Var = this.n;
        ib2 ib2Var = new ib2(this, context);
        this.L = ib2Var;
        u1Var.addView(ib2Var, sye.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        pqb pqbVar = new pqb(context);
        this.I = pqbVar;
        pqbVar.o(R.drawable.msg_link2, of6.M0(2131748438, null), false);
        this.I.setOnClickListener(new za2(this, (byte) 3));
        this.n.addView(this.I, sye.o(-1, -2));
        frb frbVar2 = new frb(12, this.resourceProvider, context);
        this.J = frbVar2;
        this.n.addView(frbVar2, sye.o(-1, -2));
        fb2 fb2Var = new fb2(this, context, this.Y, context);
        this.V = fb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        fb2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        fb2 fb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        frb frbVar3 = fb2Var2.e;
        boolean V = ne2.V(fb2Var2.n);
        boolean t0 = ne2.t0(fb2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            frbVar3.setText(of6.M0(V ? 2131752260 : t0 ? 2131749149 : 2131749152, null));
        } else {
            frbVar3.setText(ol.N2(of6.a0(null, null, V ? 2131752259 : t0 ? 2131749148 : 2131749151, "@" + uh3.q(yg7.s1(xgc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), wtb.Zl, null, new nk5(chatFull2, this, (byte) 14), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        fj5 fj5Var4 = new fj5(context, 23);
        this.S = fj5Var4;
        fj5Var4.setHeight(46);
        this.S.setText(of6.M0(2131745578, null));
        this.R.addView(this.S, sye.o(-1, -2));
        tqb tqbVar = new tqb(context);
        this.T = tqbVar;
        tqbVar.f(of6.M0(2131745776, null), this.c0, false);
        this.T.setOnClickListener(new za2(this, (byte) 4));
        this.R.addView(this.T, sye.o(-1, -2));
        this.U = new frb(12, this.resourceProvider, context);
        if (!this.b0 || ne2.n0(this.Y)) {
            this.U.setText(of6.M0(2131745774, null));
        } else {
            this.U.setText(of6.M0(2131745775, null));
        }
        this.R.addView(this.U, sye.o(-1, -2));
        String K = ne2.K(this.Y, true);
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
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new q91((byte) 3, this, z)), this.classGuid);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                h0();
                return;
            }
            return;
        }
        if (i == ds7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                qo5 qo5Var = this.parentLayout;
                if (qo5Var == null || qo5Var.getLastFragment() != this) {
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
        ol.e3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = ne2.K(this.Y, true);
            final byte b2 = 0;
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        ol.A3(this.h);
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
                if (!ne2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new ij7(this) { // from class: xa2
                        public final /* synthetic */ jb2 b;

                        {
                            this.b = this;
                        }

                        @Override // ij7
                        public final void run(long j) {
                            byte b4 = b;
                            jb2 jb2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        jb2Var.a0 = j;
                                        jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j));
                                        jb2Var.e0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        jb2Var.a0 = j;
                                        jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j));
                                        jb2Var.e0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        jb2Var.a0 = j;
                                        jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j));
                                        yg7 messagesController = jb2Var.getMessagesController();
                                        long j2 = -jb2Var.a0;
                                        TLRPC.Chat chat = jb2Var.Y;
                                        boolean z2 = jb2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.q5(j2, 0, z2, null);
                                        jb2Var.e0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                yg7 messagesController = getMessagesController();
                long j = this.a0;
                wa2 wa2Var = new wa2(this, b);
                wa2 wa2Var2 = new wa2(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new xd7(messagesController, j, obj, wa2Var, this, tL_channels_updateUsername, wa2Var2), 64);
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
                    tL_channels_deactivateAllUsernames.channel = yg7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new va2(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!ne2.T(chat)) {
                        g0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new ij7(this) { // from class: xa2
                            public final /* synthetic */ jb2 b;

                            {
                                this.b = this;
                            }

                            @Override // ij7
                            public final void run(long j2) {
                                byte b4 = b3;
                                jb2 jb2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            jb2Var.a0 = j2;
                                            jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            jb2Var.e0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            jb2Var.a0 = j2;
                                            jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            jb2Var.e0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            jb2Var.a0 = j2;
                                            jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            yg7 messagesController2 = jb2Var.getMessagesController();
                                            long j22 = -jb2Var.a0;
                                            TLRPC.Chat chat2 = jb2Var.Y;
                                            boolean z22 = jb2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.q5(j22, 0, z22, null);
                                            jb2Var.e0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    yg7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.q5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !ne2.T(this.Y)) {
                        fb2 fb2Var = this.V;
                        if (fb2Var.f || fb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new ij7(this) { // from class: xa2
                                public final /* synthetic */ jb2 b;

                                {
                                    this.b = this;
                                }

                                @Override // ij7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    jb2 jb2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                jb2Var.a0 = j22;
                                                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                jb2Var.e0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                jb2Var.a0 = j22;
                                                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                jb2Var.e0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                jb2Var.a0 = j22;
                                                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                yg7 messagesController22 = jb2Var.getMessagesController();
                                                long j222 = -jb2Var.a0;
                                                TLRPC.Chat chat22 = jb2Var.Y;
                                                boolean z22 = jb2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.q5(j222, 0, z22, null);
                                                jb2Var.e0();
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
                        yg7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ea5(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        yg7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.p5(j4, 0L, z5, this.X, false, null, null);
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
        i86 i86Var = new i86(2, this.currentAccount, null, getParentActivity(), this);
        i86Var.m2 = this.b0;
        i86Var.y2 = new wa2(this, (byte) 0);
        showDialog(i86Var);
    }

    public final void g0(boolean z) {
        if (!z) {
            ol.r(this.r0);
        }
        dra draVar = this.r;
        if (draVar != null) {
            draVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final x3a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = wtb.i6;
        arrayList.add(new wub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub((View) null, 4, new Class[]{nsb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = wtb.d6;
        arrayList.add(new wub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.T, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.T, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        arrayList.add(new wub(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.h0, 0, new Class[]{te6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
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
            frb frbVar = this.d;
            int i2 = wtb.B6;
            frbVar.setTag(Integer.valueOf(i2));
            uub.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            eia eiaVar = this.K;
            if (z) {
                eiaVar.setVisibility(8);
            } else {
                eiaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            frb frbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                frbVar2.setText(of6.M0(z3 ? 2131752289 : 2131752224, null));
                this.e.setText(this.W ? of6.M0(2131752367, null) : of6.M0(2131752349, null));
            } else {
                frbVar2.setText(of6.M0(z3 ? 2131748382 : 2131748379, null));
                this.e.setText(this.W ? of6.M0(2131752367, null) : of6.M0(2131752349, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : ol.M(7.0f));
            f96 f96Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            f96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            db2 db2Var = this.h;
            db2Var.setVisibility((this.W || db2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(of6.M0((N0 != null && N0.paid_media_allowed && ne2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748436 : 2131748437, null));
        } else {
            this.d.setText(of6.M0(2131752506, null));
            frb frbVar3 = this.d;
            int i3 = wtb.p7;
            frbVar3.setTag(Integer.valueOf(i3));
            uub.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            te6 te6Var = this.h0;
            if (z4) {
                te6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                te6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        fb2 fb2Var = this.V;
        if (fb2Var != null) {
            fb2Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            fb2 fb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            fb2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        ib2 ib2Var = this.L;
        if (ib2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            ib2Var.setVisibility(i);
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
        ol.F3(this.b);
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
                getMessagesController().Z3(this.Y, true);
                if (this.Z == null) {
                    TLRPC.ChatFull F0 = getMessagesStorage().F0(this.a0, ne2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = F0;
                }
            }
            return false;
        }
        this.W = (z || ne2.t0(this.Y)) ? false : true;
        this.b0 = ne2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !ne2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new va2(this, (byte) 3));
        }
        if (this.W && this.Z != null) {
            getMessagesController().d3(this.classGuid, this.a0, true);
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
        getNotificationCenter().b(this, ds7.T);
        getNotificationCenter().b(this, ds7.y1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.T);
        getNotificationCenter().n(this, ds7.y1);
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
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
            te6 te6Var = this.h0;
            if (te6Var != null && te6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(wtb.w0(null, wtb.h6, false));
            }
        } catch (Exception e) {
            ue4.g(e, true);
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
            ww5 ww5Var = this.q0;
            if (ww5Var != null) {
                ww5Var.updateColors();
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
