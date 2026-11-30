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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ca2 extends e implements hq7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public p76 H;
    public pob I;
    public fpb J;
    public kga K;
    public ba2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public te1 P;
    public ArrayList Q;
    public LinearLayout R;
    public oh5 S;
    public tob T;
    public fpb U;
    public y92 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public u92 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public fpb d;
    public boolean d0;
    public oh5 e;
    public boolean e0;
    public oh5 f;
    public kga f0;
    public ArrayList g0;
    public w92 h;
    public cd6 h0;
    public int i0;
    public String j0;
    public gy1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public ev5 q0;
    public fpa r;
    public p92 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public v59 w;
    public v59 x;
    public LinearLayout y;

    public final void a0() {
        boolean z;
        fpa fpaVar = this.r;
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
            fpaVar.a(z, true);
        }
        z = true;
        fpaVar.a(z, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.h7));
        hashSet.add(Integer.valueOf(xrb.g7));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.w6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
    }

    public final void b0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        gy1 gy1Var = this.k0;
        if (gy1Var != null) {
            hl.r(gy1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(xd6.M0(2131748655, null));
                this.h.setTextColorByKey(xrb.p7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    w92 w92Var = this.h;
                    if (z) {
                        w92Var.setText(xd6.M0(2131748651, null));
                    } else {
                        w92Var.setText(xd6.M0(2131748650, null));
                    }
                    this.h.setTextColorByKey(xrb.p7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(xd6.M0(2131748655, null));
                    this.h.setTextColorByKey(xrb.p7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            w92 w92Var2 = this.h;
            if (z2) {
                w92Var2.setText(xd6.M0(2131748653, null));
            } else {
                w92Var2.setText(xd6.M0(2131748652, null));
            }
            this.h.setTextColorByKey(xrb.p7);
            return;
        }
        int length = str.length();
        w92 w92Var3 = this.h;
        if (length > 32) {
            w92Var3.setText(xd6.M0(2131748654, null));
            this.h.setTextColorByKey(xrb.p7);
            return;
        }
        w92Var3.setText(xd6.M0(2131748668, null));
        this.h.setTextColorByKey(xrb.F6);
        this.j0 = str;
        gy1 gy1Var2 = new gy1(this, str, (byte) 27);
        this.k0 = gy1Var2;
        hl.e3(gy1Var2, 300L);
    }

    public final void c0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new s81((byte) 3, this, z)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t92(this, context));
        this.r = this.simpleActionBar.t(xd6.M0(2131745666, null));
        this.n = new u1(context, (byte) 9);
        this.a = new u92(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, rwe.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(xd6.M0(2131743577, null));
        } else {
            boolean z2 = this.b0;
            cpa cpaVar = this.simpleActionBar;
            if (z2) {
                cpaVar.setTitle(xd6.M0(2131752255, null));
            } else {
                cpaVar.setTitle(xd6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, rwe.o(-1, -2));
        oh5 oh5Var = new oh5(context, 23);
        this.f = oh5Var;
        oh5Var.setHeight(46);
        boolean z3 = this.b0;
        oh5 oh5Var2 = this.f;
        if (z3) {
            oh5Var2.setText(xd6.M0(2131752233, null));
        } else {
            oh5Var2.setText(xd6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        v59 v59Var = new v59(context, false);
        this.x = v59Var;
        if (this.b0) {
            v59Var.b(xd6.M0(2131752291, null), xd6.M0(2131752290, null), false, this.W);
        } else {
            v59Var.b(xd6.M0(2131748387, null), xd6.M0(2131748386, null), false, this.W);
        }
        this.s.addView(this.x, rwe.o(-1, -2));
        this.x.setOnClickListener(new s92(this, b));
        v59 v59Var2 = new v59(context, false);
        this.w = v59Var2;
        if (this.b0) {
            v59Var2.b(xd6.M0(2131752280, null), xd6.M0(2131752277, null), false, !this.W);
        } else {
            v59Var2.b(xd6.M0(2131748384, null), xd6.M0(2131748383, null), false, !this.W);
        }
        this.s.addView(this.w, rwe.o(-1, -2));
        this.w.setOnClickListener(new s92(this, (byte) 2));
        kga kgaVar = new kga(context, (jl9) null);
        this.K = kgaVar;
        this.n.addView(kgaVar, rwe.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, rwe.o(-1, -2));
        oh5 oh5Var3 = new oh5(context, 23);
        this.e = oh5Var3;
        this.E.addView(oh5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, rwe.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = xrb.H6;
        vsb.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = xrb.G6;
        vsb.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, rwe.o(-2, 36));
        l7 l7Var = new l7(b, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        vsb.D(this.b, i, null);
        vsb.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(xd6.M0(2131752223, null));
        vsb.v(this.b, i2, null);
        this.b.setCursorSize(hl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, rwe.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, rwe.o(-1, -2));
        p76 p76Var = new p76(context, this, null, true, gd2.T(this.Y));
        this.H = p76Var;
        p76Var.setDelegate(new v92(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        w92 w92Var = new w92(this, context, this.resourceProvider);
        this.h = w92Var;
        w92Var.setBottomPadding(6);
        this.n.addView(this.h, rwe.o(-2, -2));
        fpb fpbVar = new fpb(12, this.resourceProvider, context);
        this.d = fpbVar;
        fpbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, rwe.o(-1, -2));
        cd6 cd6Var = new cd6(context);
        this.h0 = cd6Var;
        this.n.addView(cd6Var, rwe.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, rwe.o(-1, -2));
        kga kgaVar2 = new kga(context, (jl9) null);
        this.f0 = kgaVar2;
        this.n.addView(kgaVar2, rwe.o(-1, -2));
        u1 u1Var = this.n;
        ba2 ba2Var = new ba2(this, context);
        this.L = ba2Var;
        u1Var.addView(ba2Var, rwe.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        pob pobVar = new pob(context);
        this.I = pobVar;
        pobVar.o(R.drawable.msg_link2, xd6.M0(2131748441, null), false);
        this.I.setOnClickListener(new s92(this, (byte) 3));
        this.n.addView(this.I, rwe.o(-1, -2));
        fpb fpbVar2 = new fpb(12, this.resourceProvider, context);
        this.J = fpbVar2;
        this.n.addView(fpbVar2, rwe.o(-1, -2));
        y92 y92Var = new y92(this, context, this.Y, context);
        this.V = y92Var;
        TLRPC.ChatFull chatFull = this.Z;
        y92Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        y92 y92Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        fpb fpbVar3 = y92Var2.e;
        boolean V = gd2.V(y92Var2.n);
        boolean t0 = gd2.t0(y92Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            fpbVar3.setText(xd6.M0(V ? 2131752260 : t0 ? 2131749149 : 2131749152, null));
        } else {
            fpbVar3.setText(hl.N2(xd6.a0(null, null, V ? 2131752259 : t0 ? 2131749148 : 2131749151, "@" + ig3.q(ef7.s1(wec.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), xrb.Zl, null, new qi5(chatFull2, this, (byte) 15), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        oh5 oh5Var4 = new oh5(context, 23);
        this.S = oh5Var4;
        oh5Var4.setHeight(46);
        this.S.setText(xd6.M0(2131745583, null));
        this.R.addView(this.S, rwe.o(-1, -2));
        tob tobVar = new tob(context);
        this.T = tobVar;
        tobVar.f(xd6.M0(2131745781, null), this.c0, false);
        this.T.setOnClickListener(new s92(this, (byte) 4));
        this.R.addView(this.T, rwe.o(-1, -2));
        this.U = new fpb(12, this.resourceProvider, context);
        if (!this.b0 || gd2.n0(this.Y)) {
            this.U.setText(xd6.M0(2131745779, null));
        } else {
            this.U.setText(xd6.M0(2131745780, null));
        }
        this.R.addView(this.U, rwe.o(-1, -2));
        String K = gd2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        g0();
        return this.fragmentView;
    }

    public final void d0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        hl.e3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = gd2.K(this.Y, true);
            final byte b2 = 0;
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        hl.A3(this.h);
                        f0(false);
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
                if (!gd2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new ph7(this) { // from class: q92
                        public final /* synthetic */ ca2 b;

                        {
                            this.b = this;
                        }

                        @Override // ph7
                        public final void run(long j) {
                            byte b4 = b;
                            ca2 ca2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        ca2Var.a0 = j;
                                        ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j));
                                        ca2Var.d0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        ca2Var.a0 = j;
                                        ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j));
                                        ca2Var.d0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        ca2Var.a0 = j;
                                        ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j));
                                        ef7 messagesController = ca2Var.getMessagesController();
                                        long j2 = -ca2Var.a0;
                                        TLRPC.Chat chat = ca2Var.Y;
                                        boolean z2 = ca2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.r5(j2, 0, z2, null);
                                        ca2Var.d0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                ef7 messagesController = getMessagesController();
                long j = this.a0;
                p92 p92Var = new p92(this, b);
                p92 p92Var2 = new p92(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new ec7(messagesController, j, obj, p92Var, this, tL_channels_updateUsername, p92Var2), 64);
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
                    tL_channels_deactivateAllUsernames.channel = ef7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new o92(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!gd2.T(chat)) {
                        f0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new ph7(this) { // from class: q92
                            public final /* synthetic */ ca2 b;

                            {
                                this.b = this;
                            }

                            @Override // ph7
                            public final void run(long j2) {
                                byte b4 = b3;
                                ca2 ca2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            ca2Var.a0 = j2;
                                            ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ca2Var.d0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            ca2Var.a0 = j2;
                                            ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ca2Var.d0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            ca2Var.a0 = j2;
                                            ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ef7 messagesController2 = ca2Var.getMessagesController();
                                            long j22 = -ca2Var.a0;
                                            TLRPC.Chat chat2 = ca2Var.Y;
                                            boolean z22 = ca2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.r5(j22, 0, z22, null);
                                            ca2Var.d0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    ef7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.r5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !gd2.T(this.Y)) {
                        y92 y92Var = this.V;
                        if (y92Var.f || y92Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new ph7(this) { // from class: q92
                                public final /* synthetic */ ca2 b;

                                {
                                    this.b = this;
                                }

                                @Override // ph7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    ca2 ca2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                ca2Var.a0 = j22;
                                                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ca2Var.d0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                ca2Var.a0 = j22;
                                                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ca2Var.d0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                ca2Var.a0 = j22;
                                                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ef7 messagesController22 = ca2Var.getMessagesController();
                                                long j222 = -ca2Var.a0;
                                                TLRPC.Chat chat22 = ca2Var.Y;
                                                boolean z22 = ca2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.r5(j222, 0, z22, null);
                                                ca2Var.d0();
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
                        ef7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new n85(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        ef7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.q5(j4, 0L, z5, this.X, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                g0();
                return;
            }
            return;
        }
        if (i == lq7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                zm5 zm5Var = this.parentLayout;
                if (zm5Var == null || zm5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    public final void e0() {
        if (getParentActivity() == null) {
            return;
        }
        s66 s66Var = new s66(2, this.currentAccount, null, getParentActivity(), this);
        s66Var.q2 = this.b0;
        s66Var.C2 = new p92(this, (byte) 0);
        showDialog(s66Var);
    }

    public final void f0(boolean z) {
        if (!z) {
            hl.r(this.r0);
        }
        fpa fpaVar = this.r;
        if (fpaVar != null) {
            fpaVar.b(z);
        }
    }

    public final void g0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            fpb fpbVar = this.d;
            int i2 = xrb.B6;
            fpbVar.setTag(Integer.valueOf(i2));
            vsb.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            kga kgaVar = this.K;
            if (z) {
                kgaVar.setVisibility(8);
            } else {
                kgaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            fpb fpbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                fpbVar2.setText(xd6.M0(z3 ? 2131752289 : 2131752224, null));
                this.e.setText(this.W ? xd6.M0(2131752367, null) : xd6.M0(2131752349, null));
            } else {
                fpbVar2.setText(xd6.M0(z3 ? 2131748385 : 2131748382, null));
                this.e.setText(this.W ? xd6.M0(2131752367, null) : xd6.M0(2131752349, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : hl.M(7.0f));
            p76 p76Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            p76Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            w92 w92Var = this.h;
            w92Var.setVisibility((this.W || w92Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(xd6.M0((N0 != null && N0.paid_media_allowed && gd2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748439 : 2131748440, null));
        } else {
            this.d.setText(xd6.M0(2131752506, null));
            fpb fpbVar3 = this.d;
            int i3 = xrb.p7;
            fpbVar3.setTag(Integer.valueOf(i3));
            vsb.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            cd6 cd6Var = this.h0;
            if (z4) {
                cd6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                cd6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        y92 y92Var = this.V;
        if (y92Var != null) {
            y92Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            y92 y92Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            y92Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        ba2 ba2Var = this.L;
        if (ba2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            ba2Var.setVisibility(i);
        }
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f2a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = xrb.i6;
        arrayList.add(new xsb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb((View) null, 4, new Class[]{oqb.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = xrb.d6;
        arrayList.add(new xsb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.T, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.T, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        arrayList.add(new xsb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.h0, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        return arrayList;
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
        hl.F3(this.b);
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
                getMessagesController().a4(this.Y, true);
                if (this.Z == null) {
                    TLRPC.ChatFull F0 = getMessagesStorage().F0(this.a0, gd2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = F0;
                }
            }
            return false;
        }
        this.W = (z || gd2.t0(this.Y)) ? false : true;
        this.b0 = gd2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !gd2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new o92(this, (byte) 3));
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
        getNotificationCenter().b(this, lq7.T);
        getNotificationCenter().b(this, lq7.y1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.T);
        getNotificationCenter().n(this, lq7.y1);
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hl.W2(getParentActivity(), this.classGuid);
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
            cd6 cd6Var = this.h0;
            if (cd6Var != null && cd6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(xrb.w0(null, xrb.h6, false));
            }
        } catch (Exception e) {
            ed4.g(e, true);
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
            ev5 ev5Var = this.q0;
            if (ev5Var != null) {
                ev5Var.updateColors();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
