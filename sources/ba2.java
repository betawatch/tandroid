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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ba2 extends e implements ap7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public l66 H;
    public hnb I;
    public xnb J;
    public efa K;
    public aa2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public te1 P;
    public ArrayList Q;
    public LinearLayout R;
    public kg5 S;
    public lnb T;
    public xnb U;
    public x92 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public t92 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public xnb d;
    public boolean d0;
    public kg5 e;
    public boolean e0;
    public kg5 f;
    public efa f0;
    public ArrayList g0;
    public v92 h;
    public yb6 h0;
    public int i0;
    public String j0;
    public gy1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public bu5 q0;
    public yna r;
    public o92 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public p49 w;
    public p49 x;
    public LinearLayout y;

    public final void Z() {
        boolean z;
        yna ynaVar = this.r;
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
            ynaVar.a(z, true);
        }
        z = true;
        ynaVar.a(z, true);
    }

    public final void a0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        gy1 gy1Var = this.k0;
        if (gy1Var != null) {
            gl.r(gy1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(sc6.M0(2131748655, null));
                this.h.setTextColorByKey(pqb.p7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    v92 v92Var = this.h;
                    if (z) {
                        v92Var.setText(sc6.M0(2131748651, null));
                    } else {
                        v92Var.setText(sc6.M0(2131748650, null));
                    }
                    this.h.setTextColorByKey(pqb.p7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(sc6.M0(2131748655, null));
                    this.h.setTextColorByKey(pqb.p7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            v92 v92Var2 = this.h;
            if (z2) {
                v92Var2.setText(sc6.M0(2131748653, null));
            } else {
                v92Var2.setText(sc6.M0(2131748652, null));
            }
            this.h.setTextColorByKey(pqb.p7);
            return;
        }
        int length = str.length();
        v92 v92Var3 = this.h;
        if (length > 32) {
            v92Var3.setText(sc6.M0(2131748654, null));
            this.h.setTextColorByKey(pqb.p7);
            return;
        }
        v92Var3.setText(sc6.M0(2131748668, null));
        this.h.setTextColorByKey(pqb.F6);
        this.j0 = str;
        gy1 gy1Var2 = new gy1(this, str, (byte) 27);
        this.k0 = gy1Var2;
        gl.e3(gy1Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.h7));
        hashSet.add(Integer.valueOf(pqb.g7));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.w6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
    }

    public final void b0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new s81((byte) 3, this, z)), this.classGuid);
    }

    public final void c0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        gl.e3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = fd2.K(this.Y, true);
            final byte b2 = 0;
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        gl.A3(this.h);
                        e0(false);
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
                if (!fd2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new mg7(this) { // from class: p92
                        public final /* synthetic */ ba2 b;

                        {
                            this.b = this;
                        }

                        @Override // mg7
                        public final void run(long j) {
                            byte b4 = b;
                            ba2 ba2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        ba2Var.a0 = j;
                                        ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j));
                                        ba2Var.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        ba2Var.a0 = j;
                                        ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j));
                                        ba2Var.c0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        ba2Var.a0 = j;
                                        ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j));
                                        ce7 messagesController = ba2Var.getMessagesController();
                                        long j2 = -ba2Var.a0;
                                        TLRPC.Chat chat = ba2Var.Y;
                                        boolean z2 = ba2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.r5(j2, 0, z2, null);
                                        ba2Var.c0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                ce7 messagesController = getMessagesController();
                long j = this.a0;
                o92 o92Var = new o92(this, b);
                o92 o92Var2 = new o92(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new cb7(messagesController, j, obj, o92Var, this, tL_channels_updateUsername, o92Var2), 64);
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
                    tL_channels_deactivateAllUsernames.channel = ce7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new n92(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!fd2.T(chat)) {
                        e0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new mg7(this) { // from class: p92
                            public final /* synthetic */ ba2 b;

                            {
                                this.b = this;
                            }

                            @Override // mg7
                            public final void run(long j2) {
                                byte b4 = b3;
                                ba2 ba2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            ba2Var.a0 = j2;
                                            ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ba2Var.c0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            ba2Var.a0 = j2;
                                            ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ba2Var.c0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            ba2Var.a0 = j2;
                                            ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ce7 messagesController2 = ba2Var.getMessagesController();
                                            long j22 = -ba2Var.a0;
                                            TLRPC.Chat chat2 = ba2Var.Y;
                                            boolean z22 = ba2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.r5(j22, 0, z22, null);
                                            ba2Var.c0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    ce7 messagesController2 = getMessagesController();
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
                    if (!this.b0 && !fd2.T(this.Y)) {
                        x92 x92Var = this.V;
                        if (x92Var.f || x92Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new mg7(this) { // from class: p92
                                public final /* synthetic */ ba2 b;

                                {
                                    this.b = this;
                                }

                                @Override // mg7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    ba2 ba2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                ba2Var.a0 = j22;
                                                ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ba2Var.c0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                ba2Var.a0 = j22;
                                                ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ba2Var.c0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                ba2Var.a0 = j22;
                                                ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ce7 messagesController22 = ba2Var.getMessagesController();
                                                long j222 = -ba2Var.a0;
                                                TLRPC.Chat chat22 = ba2Var.Y;
                                                boolean z22 = ba2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.r5(j222, 0, z22, null);
                                                ba2Var.c0();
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
                        ce7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new j75(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        ce7 messagesController4 = getMessagesController();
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

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s92(this, context));
        this.r = this.simpleActionBar.u(sc6.M0(2131745666, null));
        this.n = new u1(context, (byte) 9);
        this.a = new t92(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, que.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(sc6.M0(2131743577, null));
        } else {
            boolean z2 = this.b0;
            vna vnaVar = this.simpleActionBar;
            if (z2) {
                vnaVar.setTitle(sc6.M0(2131752255, null));
            } else {
                vnaVar.setTitle(sc6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, que.o(-1, -2));
        kg5 kg5Var = new kg5(context, 23);
        this.f = kg5Var;
        kg5Var.setHeight(46);
        boolean z3 = this.b0;
        kg5 kg5Var2 = this.f;
        if (z3) {
            kg5Var2.setText(sc6.M0(2131752233, null));
        } else {
            kg5Var2.setText(sc6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        p49 p49Var = new p49(context, false);
        this.x = p49Var;
        if (this.b0) {
            p49Var.b(sc6.M0(2131752291, null), sc6.M0(2131752290, null), false, this.W);
        } else {
            p49Var.b(sc6.M0(2131748387, null), sc6.M0(2131748386, null), false, this.W);
        }
        this.s.addView(this.x, que.o(-1, -2));
        this.x.setOnClickListener(new r92(this, b));
        p49 p49Var2 = new p49(context, false);
        this.w = p49Var2;
        if (this.b0) {
            p49Var2.b(sc6.M0(2131752280, null), sc6.M0(2131752277, null), false, !this.W);
        } else {
            p49Var2.b(sc6.M0(2131748384, null), sc6.M0(2131748383, null), false, !this.W);
        }
        this.s.addView(this.w, que.o(-1, -2));
        this.w.setOnClickListener(new r92(this, (byte) 2));
        efa efaVar = new efa(context, (ck9) null);
        this.K = efaVar;
        this.n.addView(efaVar, que.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, que.o(-1, -2));
        kg5 kg5Var3 = new kg5(context, 23);
        this.e = kg5Var3;
        this.E.addView(kg5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, que.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = pqb.H6;
        nrb.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = pqb.G6;
        nrb.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, que.o(-2, 36));
        l7 l7Var = new l7(b, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        nrb.D(this.b, i, null);
        nrb.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(sc6.M0(2131752223, null));
        nrb.v(this.b, i2, null);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, que.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, que.o(-1, -2));
        l66 l66Var = new l66(context, this, null, true, fd2.T(this.Y));
        this.H = l66Var;
        l66Var.setDelegate(new u92(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        v92 v92Var = new v92(this, context, this.resourceProvider);
        this.h = v92Var;
        v92Var.setBottomPadding(6);
        this.n.addView(this.h, que.o(-2, -2));
        xnb xnbVar = new xnb(12, this.resourceProvider, context);
        this.d = xnbVar;
        xnbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, que.o(-1, -2));
        yb6 yb6Var = new yb6(context);
        this.h0 = yb6Var;
        this.n.addView(yb6Var, que.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, que.o(-1, -2));
        efa efaVar2 = new efa(context, (ck9) null);
        this.f0 = efaVar2;
        this.n.addView(efaVar2, que.o(-1, -2));
        u1 u1Var = this.n;
        aa2 aa2Var = new aa2(this, context);
        this.L = aa2Var;
        u1Var.addView(aa2Var, que.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        hnb hnbVar = new hnb(context);
        this.I = hnbVar;
        hnbVar.o(R.drawable.msg_link2, sc6.M0(2131748441, null), false);
        this.I.setOnClickListener(new r92(this, (byte) 3));
        this.n.addView(this.I, que.o(-1, -2));
        xnb xnbVar2 = new xnb(12, this.resourceProvider, context);
        this.J = xnbVar2;
        this.n.addView(xnbVar2, que.o(-1, -2));
        x92 x92Var = new x92(this, context, this.Y, context);
        this.V = x92Var;
        TLRPC.ChatFull chatFull = this.Z;
        x92Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        x92 x92Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        xnb xnbVar3 = x92Var2.e;
        boolean V = fd2.V(x92Var2.n);
        boolean t0 = fd2.t0(x92Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            xnbVar3.setText(sc6.M0(V ? 2131752260 : t0 ? 2131749149 : 2131749152, null));
        } else {
            xnbVar3.setText(gl.N2(sc6.a0(null, null, V ? 2131752259 : t0 ? 2131749148 : 2131749151, "@" + fg3.q(ce7.s1(pdc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), pqb.Zl, null, new sh5(chatFull2, this, (byte) 14), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        kg5 kg5Var4 = new kg5(context, 23);
        this.S = kg5Var4;
        kg5Var4.setHeight(46);
        this.S.setText(sc6.M0(2131745583, null));
        this.R.addView(this.S, que.o(-1, -2));
        lnb lnbVar = new lnb(context);
        this.T = lnbVar;
        lnbVar.f(sc6.M0(2131745781, null), this.c0, false);
        this.T.setOnClickListener(new r92(this, (byte) 4));
        this.R.addView(this.T, que.o(-1, -2));
        this.U = new xnb(12, this.resourceProvider, context);
        if (!this.b0 || fd2.n0(this.Y)) {
            this.U.setText(sc6.M0(2131745779, null));
        } else {
            this.U.setText(sc6.M0(2131745780, null));
        }
        this.R.addView(this.U, que.o(-1, -2));
        String K = fd2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        f0();
        return this.fragmentView;
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        o56 o56Var = new o56(2, this.currentAccount, null, getParentActivity(), this);
        o56Var.q2 = this.b0;
        o56Var.C2 = new o92(this, (byte) 0);
        showDialog(o56Var);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                f0();
                return;
            }
            return;
        }
        if (i == ep7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                vl5 vl5Var = this.parentLayout;
                if (vl5Var == null || vl5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    public final void e0(boolean z) {
        if (!z) {
            gl.r(this.r0);
        }
        yna ynaVar = this.r;
        if (ynaVar != null) {
            ynaVar.b(z);
        }
    }

    public final void f0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            xnb xnbVar = this.d;
            int i2 = pqb.B6;
            xnbVar.setTag(Integer.valueOf(i2));
            nrb.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            efa efaVar = this.K;
            if (z) {
                efaVar.setVisibility(8);
            } else {
                efaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            xnb xnbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                xnbVar2.setText(sc6.M0(z3 ? 2131752289 : 2131752224, null));
                this.e.setText(this.W ? sc6.M0(2131752367, null) : sc6.M0(2131752349, null));
            } else {
                xnbVar2.setText(sc6.M0(z3 ? 2131748385 : 2131748382, null));
                this.e.setText(this.W ? sc6.M0(2131752367, null) : sc6.M0(2131752349, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : gl.M(7.0f));
            l66 l66Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            l66Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            v92 v92Var = this.h;
            v92Var.setVisibility((this.W || v92Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(sc6.M0((N0 != null && N0.paid_media_allowed && fd2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748439 : 2131748440, null));
        } else {
            this.d.setText(sc6.M0(2131752506, null));
            xnb xnbVar3 = this.d;
            int i3 = pqb.p7;
            xnbVar3.setTag(Integer.valueOf(i3));
            nrb.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            yb6 yb6Var = this.h0;
            if (z4) {
                yb6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                yb6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        x92 x92Var = this.V;
        if (x92Var != null) {
            x92Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            x92 x92Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            x92Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        aa2 aa2Var = this.L;
        if (aa2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            aa2Var.setVisibility(i);
        }
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final y0a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = pqb.i6;
        arrayList.add(new prb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb((View) null, 4, new Class[]{gpb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = pqb.d6;
        arrayList.add(new prb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.T, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.T, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
        arrayList.add(new prb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.h0, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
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
        gl.F3(this.b);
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
                    TLRPC.ChatFull F0 = getMessagesStorage().F0(this.a0, fd2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = F0;
                }
            }
            return false;
        }
        this.W = (z || fd2.t0(this.Y)) ? false : true;
        this.b0 = fd2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !fd2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new n92(this, (byte) 3));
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
        getNotificationCenter().b(this, ep7.T);
        getNotificationCenter().b(this, ep7.y1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.T);
        getNotificationCenter().n(this, ep7.y1);
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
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
            yb6 yb6Var = this.h0;
            if (yb6Var != null && yb6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(pqb.w0(null, pqb.h6, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof jb) {
                        jb jbVar = (jb) childAt;
                        jbVar.d.p(jbVar.f);
                        jbVar.a.invalidate();
                    }
                }
            }
            bu5 bu5Var = this.q0;
            if (bu5Var != null) {
                bu5Var.updateColors();
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
