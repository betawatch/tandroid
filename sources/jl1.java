// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jl1 extends e implements r28, h06 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public tr5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public vi9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public ni6 T;
    public bj9 U;
    public bj9 V;
    public m4c W;
    public m4c X;
    public wh1 Y;
    public tr5 Z;
    public y3b a;
    public int a0;
    public tfa b;
    public String b0;
    public hl1 c;
    public bl1 c0;
    public qua d;
    public boolean d0;
    public ge0 e;
    public boolean e0;
    public cb1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public fl1 h;
    public boolean h0;
    public m4c i0;
    public final ArrayList j0;
    public zn6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public gl1 r;
    public TLRPC.VideoSize r0;
    public final le0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final i06 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public vwc x0;
    public TLRPC.FileLocation y;
    public ef y0;
    public final zk1 z0;

    public jl1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        byte b = 1;
        this.n0 = true;
        byte b2 = 0;
        this.z0 = new zk1(this, b2);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new le0((z6c) null);
            this.w = new i06(1, true, true);
            TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
            tLMethod_channels_checkUsername.username = "1";
            tLMethod_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new al1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new al1(this, b2));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // h06
    public final boolean C() {
        return false;
    }

    @Override // h06
    public final void M(float f) {
        gl1 gl1Var = this.r;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(f);
    }

    @Override // h06
    public final void U(boolean z, boolean z2) {
        gl1 gl1Var = this.r;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.F6));
    }

    @Override // h06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        hl1 hl1Var;
        final jl1 jl1Var = this;
        hl1 hl1Var2 = jl1Var.c;
        if (hl1Var2 != null) {
            hl1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        jl1Var.setHasOwnBackground(true);
        jl1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        jl1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(jl1Var, (byte) 23));
        v3b v3bVar = jl1Var.simpleActionBar;
        int i = jl1Var.l0;
        jl1Var.a = v3bVar.E(1, uo6.M0(i == 0 ? 2131751676 : jl1Var.x0 == null ? 2131747819 : 2131751277, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        jl1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        tfa tfaVar = new tfa(context, jl1Var.O, jl1Var.resourceProvider, false);
        jl1Var.b = tfaVar;
        tfaVar.setFillViewport(true);
        jl1Var.b.setDrawBackground(true);
        jl1Var.b.setOverScrollMode(0);
        jl1Var.b.addView(jl1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            jl1Var.simpleActionBar.setTitle(uo6.M0(2131747920, null));
            e11 e11Var = new e11(jl1Var, context, c6 == true ? 1 : 0);
            e11Var.setOnTouchListener(new s8((byte) 24));
            e11Var.addView(jl1Var.b, eff.g());
            jl1Var.fragmentView = e11Var;
            FrameLayout frameLayout = new FrameLayout(context);
            jl1Var.O.addView(frameLayout, eff.o(-1, -2));
            ge0 ge0Var = new ge0(b2, context, jl1Var);
            jl1Var.e = ge0Var;
            ge0Var.setRoundRadius(cn.M(32.0f));
            le0 le0Var = jl1Var.s;
            le0Var.j(5L, null, null, null);
            jl1Var.e.setImageDrawable(le0Var);
            ge0 ge0Var2 = jl1Var.e;
            boolean z = uo6.a0;
            frameLayout.addView(ge0Var2, eff.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            cb1 cb1Var = new cb1((Object) jl1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            jl1Var.f = cb1Var;
            cb1Var.setContentDescription(uo6.M0(2131752136, null));
            cb1 cb1Var2 = jl1Var.f;
            boolean z2 = uo6.a0;
            frameLayout.addView(cb1Var2, eff.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            jl1Var.f.setOnClickListener(new cl1(jl1Var, c4 == true ? 1 : 0));
            jl1Var.N = new vi9(R.raw.camera, cn.M(60.0f), cn.M(60.0f), false, null);
            fl1 fl1Var = new fl1(b, context, jl1Var);
            jl1Var.h = fl1Var;
            fl1Var.setScaleType(ImageView.ScaleType.CENTER);
            jl1Var.h.setAnimation(jl1Var.N);
            jl1Var.h.setEnabled(false);
            jl1Var.h.setClickable(false);
            jl1Var.h.setPadding(cn.M(0.0f), 0, 0, cn.M(1.0f));
            fl1 fl1Var2 = jl1Var.h;
            boolean z3 = uo6.a0;
            frameLayout.addView(fl1Var2, eff.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            gl1 gl1Var = new gl1(jl1Var, context, b);
            jl1Var.r = gl1Var;
            gl1Var.setSize(cn.M(30.0f));
            jl1Var.r.setProgressColor(-1);
            jl1Var.r.setNoProgress(false);
            gl1 gl1Var2 = jl1Var.r;
            boolean z4 = uo6.a0;
            frameLayout.addView(gl1Var2, eff.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            jl1Var.p0(false, false);
            hl1 hl1Var3 = new hl1(context, e11Var, jl1Var, 0, false, null, (byte) 0);
            jl1Var = jl1Var;
            jl1Var.c = hl1Var3;
            hl1Var3.N = true;
            hl1Var3.setHint(uo6.M0(2131751047, null));
            String str = jl1Var.I;
            if (str != null) {
                jl1Var.c.setText(str);
                jl1Var.I = null;
            }
            jl1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            jl1Var.c.getEditText().setSingleLine(true);
            jl1Var.c.getEditText().setImeOptions(5);
            jl1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(jl1Var) { // from class: dl1
                public final /* synthetic */ jl1 b;

                {
                    this.b = jl1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    jl1 jl1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(jl1Var2.c.getEditText().getText())) {
                                jl1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                jl1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            jl1Var.c.getEditText().addTextChangedListener(new il1(jl1Var, b));
            hl1 hl1Var4 = jl1Var.c;
            boolean z5 = uo6.a0;
            frameLayout.addView(hl1Var4, eff.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            jl1Var.O.addView(new qua(context, (hd9) null), eff.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            jl1Var.O.addView(frameLayout2, eff.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            jl1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            f8c.D(jl1Var.x, d7c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = jl1Var.x;
            int i2 = d7c.A6;
            f8c.X(editTextBoldCursor2, i2, null);
            jl1Var.x.setBackgroundDrawable(null);
            jl1Var.x.setPadding(0, 0, 0, cn.M(6.0f));
            jl1Var.x.setGravity(uo6.a0 ? 5 : 3);
            jl1Var.x.setInputType(180225);
            jl1Var.x.setImeOptions(6);
            jl1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(v28.E1)});
            jl1Var.x.setHint(uo6.M0(2131751382, null));
            f8c.v(jl1Var.x, i2, null);
            jl1Var.x.setCursorSize(cn.M(20.0f));
            jl1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(jl1Var.x, eff.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = jl1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(jl1Var) { // from class: dl1
                public final /* synthetic */ jl1 b;

                {
                    this.b = jl1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    jl1 jl1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(jl1Var2.c.getEditText().getText())) {
                                jl1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                jl1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            m4c m4cVar = new m4c(context, jl1Var.resourceProvider);
            jl1Var.X = m4cVar;
            m4cVar.setText(uo6.M0(2131751385, null));
            jl1Var.O.addView(jl1Var.X, eff.o(-1, -2));
            y3b y3bVar = jl1Var.a;
            if (y3bVar != null && i == 0 && (hl1Var = jl1Var.c) != null) {
                y3bVar.a(hl1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(jl1Var.b, eff.g());
            jl1Var.fragmentView = frameLayout3;
            cq7 messagesController = jl1Var.getMessagesController();
            long j = jl1Var.m0;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
            boolean z6 = O0 != null && (!fh2.T(O0) || fh2.n0(O0));
            jl1Var.M = z6;
            jl1Var.simpleActionBar.setTitle(uo6.M0(z6 ? 2131749042 : 2131752222, null));
            tr5 tr5Var = new tr5(context, 23);
            jl1Var.K = tr5Var;
            tr5Var.setHeight(46);
            jl1Var.K.setText(uo6.M0(jl1Var.M ? 2131749033 : 2131752200, null));
            jl1Var.O.addView(jl1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            jl1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            jl1Var.O.addView(jl1Var.J, eff.o(-1, -2));
            jl1Var.U = new bj9(context, false);
            Boolean bool = jl1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                jl1Var.e0 = true;
            }
            boolean z7 = jl1Var.M;
            bj9 bj9Var = jl1Var.U;
            if (z7) {
                bj9Var.b(uo6.M0(2131748277, null), uo6.M0(2131748276, null), false, !jl1Var.e0);
            } else {
                bj9Var.b(uo6.M0(2131752247, null), uo6.M0(2131752244, null), false, !jl1Var.e0);
            }
            jl1Var.U.setOnClickListener(new cl1(jl1Var, b2));
            if (bool == null || bool.booleanValue()) {
                jl1Var.J.addView(jl1Var.U, eff.o(-1, -2));
            }
            jl1Var.V = new bj9(context, false);
            if (bool != null && bool.booleanValue()) {
                jl1Var.e0 = false;
            }
            boolean z8 = jl1Var.M;
            bj9 bj9Var2 = jl1Var.V;
            if (z8) {
                bj9Var2.b(uo6.M0(2131748280, null), uo6.M0(2131748279, null), false, jl1Var.e0);
            } else {
                bj9Var2.b(uo6.M0(2131752258, null), uo6.M0(2131752257, null), false, jl1Var.e0);
            }
            jl1Var.V.setOnClickListener(new cl1(jl1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                jl1Var.J.addView(jl1Var.V, eff.o(-1, -2));
            }
            qua quaVar = new qua(context, (hd9) null);
            jl1Var.d = quaVar;
            jl1Var.O.addView(quaVar, eff.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            jl1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            jl1Var.O.addView(jl1Var.Q, eff.o(-1, -2));
            tr5 tr5Var2 = new tr5(context, 23);
            jl1Var.Z = tr5Var2;
            jl1Var.Q.addView(tr5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            jl1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            jl1Var.Q.addView(jl1Var.R, eff.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            jl1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(cq7.w1(jl1Var.currentAccount).S2 + "/");
            jl1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = jl1Var.L;
            int i3 = d7c.B6;
            f8c.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = jl1Var.L;
            int i4 = d7c.A6;
            f8c.X(editTextBoldCursor6, i4, null);
            jl1Var.L.setMaxLines(1);
            jl1Var.L.setLines(1);
            jl1Var.L.setEnabled(false);
            jl1Var.L.setBackgroundDrawable(null);
            jl1Var.L.setPadding(0, 0, 0, 0);
            jl1Var.L.setSingleLine(true);
            jl1Var.L.setInputType(163840);
            jl1Var.L.setImeOptions(6);
            jl1Var.R.addView(jl1Var.L, eff.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            jl1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            f8c.D(jl1Var.x, i3, null);
            f8c.X(jl1Var.x, i4, null);
            jl1Var.x.setMaxLines(1);
            jl1Var.x.setLines(1);
            jl1Var.x.setBackgroundDrawable(null);
            jl1Var.x.setPadding(0, 0, 0, 0);
            jl1Var.x.setSingleLine(true);
            jl1Var.x.setInputType(163872);
            jl1Var.x.setImeOptions(6);
            jl1Var.x.setHint(uo6.M0(2131752190, null));
            f8c.v(jl1Var.x, i4, null);
            jl1Var.x.setCursorSize(cn.M(20.0f));
            jl1Var.x.setCursorWidth(1.5f);
            jl1Var.R.addView(jl1Var.x, eff.o(-1, 36));
            jl1Var.x.addTextChangedListener(new il1(jl1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            jl1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            jl1Var.Q.addView(jl1Var.S, eff.o(-1, -2));
            ni6 ni6Var = new ni6(context, jl1Var, null, true, fh2.T(jl1Var.getMessagesController().O0(Long.valueOf(j))));
            jl1Var.T = ni6Var;
            ni6Var.b(true);
            jl1Var.T.e(0, null, false);
            jl1Var.S.addView(jl1Var.T);
            wh1 wh1Var = new wh1((byte) (c == true ? 1 : 0), context, (Object) jl1Var);
            jl1Var.Y = wh1Var;
            f8c.G(wh1Var, d7c.D6, null);
            f8c.C(jl1Var.Y, d7c.E6, null);
            jl1Var.Y.setTextSize(1, 15.0f);
            jl1Var.Y.setGravity(uo6.a0 ? 5 : 3);
            jl1Var.Y.setVisibility(8);
            jl1Var.Y.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
            jl1Var.Q.addView(jl1Var.Y, eff.t(-2, -2, uo6.a0 ? 5 : 3, 20, 3, 20, 7));
            m4c m4cVar2 = new m4c(context, jl1Var.resourceProvider);
            jl1Var.W = m4cVar2;
            jl1Var.O.addView(m4cVar2, eff.o(-1, -2));
            zn6 zn6Var = new zn6(context);
            jl1Var.k0 = zn6Var;
            jl1Var.O.addView(zn6Var, eff.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            jl1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            jl1Var.O.addView(jl1Var.P, eff.o(-1, -2));
            m4c m4cVar3 = new m4c(context, jl1Var.resourceProvider);
            jl1Var.i0 = m4cVar3;
            jl1Var.O.addView(m4cVar3, eff.o(-1, -2));
            jl1Var.t0();
        }
        return jl1Var.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.U) {
            ef efVar = this.y0;
            if (efVar != null) {
                try {
                    efVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
            return;
        }
        if (i == v28.T) {
            ef efVar2 = this.y0;
            if (efVar2 != null) {
                try {
                    efVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.n0);
            Boolean bool = this.o0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.p0 != null || this.q0 != null || this.r0 != null) {
                cq7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            jl1 jl1Var = new jl1(bundle);
            jl1Var.x0 = this.x0;
            presentFragment(jl1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        i06 i06Var = this.w;
        if (i06Var == null || !i06Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        i06 i06Var = this.w;
        return (i06Var == null || dialog != i06Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // h06
    public final boolean f() {
        return true;
    }

    @Override // h06
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override // h06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        hl1 hl1Var = this.c;
        int i = d7c.e6;
        arrayList.add(new h8c(hl1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        hl1 hl1Var2 = this.c;
        int i2 = d7c.f6;
        arrayList.add(new h8c(hl1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = d7c.c6;
        arrayList.add(new h8c(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.k0, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = d7c.v0(null, d7c.O7, false) + ((d7c.v0(null, d7c.N7, false) + ((d7c.v0(null, d7c.M7, false) + ((d7c.v0(null, d7c.L7, false) + ((d7c.v0(null, d7c.K7, false) + ((d7c.v0(null, d7c.J7, false) + ((d7c.v0(null, d7c.I7, false) + (d7c.v0(null, d7c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v0 != this.A0) {
            this.A0 = v0;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        byte b = 0;
        if (str == null || str.length() <= 0) {
            this.Y.setVisibility(8);
        } else {
            this.Y.setVisibility(0);
        }
        bl1 bl1Var = this.c0;
        if (bl1Var != null) {
            cn.r(bl1Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(uo6.M0(2131748548, null));
                wh1 wh1Var = this.Y;
                int i = d7c.j7;
                wh1Var.setTag(Integer.valueOf(i));
                f8c.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(uo6.M0(2131748544, null));
                    wh1 wh1Var2 = this.Y;
                    int i3 = d7c.j7;
                    wh1Var2.setTag(Integer.valueOf(i3));
                    f8c.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(uo6.M0(2131748548, null));
                    wh1 wh1Var3 = this.Y;
                    int i4 = d7c.j7;
                    wh1Var3.setTag(Integer.valueOf(i4));
                    f8c.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(uo6.M0(2131748546, null));
            wh1 wh1Var4 = this.Y;
            int i5 = d7c.j7;
            wh1Var4.setTag(Integer.valueOf(i5));
            f8c.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        wh1 wh1Var5 = this.Y;
        if (length > 32) {
            wh1Var5.setText(uo6.M0(2131748547, null));
            wh1 wh1Var6 = this.Y;
            int i6 = d7c.j7;
            wh1Var6.setTag(Integer.valueOf(i6));
            f8c.X(this.Y, i6, null);
            return;
        }
        wh1Var5.setText(uo6.M0(2131748561, null));
        wh1 wh1Var7 = this.Y;
        int i7 = d7c.z6;
        wh1Var7.setTag(Integer.valueOf(i7));
        f8c.X(this.Y, i7, null);
        this.b0 = str;
        bl1 bl1Var2 = new bl1(this, str, b);
        this.c0 = bl1Var2;
        cn.h3(bl1Var2, 300L);
    }

    public final /* synthetic */ void k0(String str) {
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
        tLMethod_channels_checkUsername.username = str;
        tLMethod_channels_checkUsername.channel = cq7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new dq0((Object) this, (Object) str, (Object) tLMethod_channels_checkUsername, (byte) 14), 2);
    }

    public final /* synthetic */ void l0(TLRPC.Chat chat) {
        TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
        tLMethod_channels_updateUsername.channel = cq7.k1(chat);
        tLMethod_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_updateUsername, new al1(this, (byte) 2), 64);
    }

    public final void m0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            efVar.X = cn.W2(uo6.a0("RevokeLinkAlert", null, 2131745583, cq7.w1(i).S2 + "/" + fh2.K(currentChannel, false), currentChannel.title));
        } else {
            efVar.X = cn.W2(uo6.a0("RevokeLinkAlertChannel", null, 2131745582, cq7.w1(i).S2 + "/" + fh2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131745585, null), new e31((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(efVar);
    }

    public final /* synthetic */ void n0(ef efVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        s0(false);
        efVar.dismiss();
    }

    public final void o0() {
        zk1 zk1Var = this.z0;
        int i = this.l0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.v0) {
                    q0();
                    return;
                }
                if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    cn.D3(this.c);
                    return;
                }
                this.v0 = true;
                cn.h3(zk1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(cq7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (z) {
                vwc vwcVar = this.x0;
                if (vwcVar != null) {
                    vwcVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131752245, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131752246, null);
                    alertDialog$Builder.j(uo6.M0(2131751964, null), null);
                    showDialog(efVar);
                    return;
                }
                if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    cn.D3(this.Y);
                    return;
                }
                cn.h3(zk1Var, 200L);
                cq7 w1 = cq7.w1(this.currentAccount);
                String str = this.b0;
                zk1 zk1Var2 = new zk1(this, (byte) 3);
                zk1 zk1Var3 = new zk1(this, (byte) 4);
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                long j2 = this.m0;
                tLMethod_channels_updateUsername.channel = w1.j1(j2);
                tLMethod_channels_updateUsername.username = str;
                w1.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new zm7(w1, j2, str, zk1Var2, this, tLMethod_channels_updateUsername, zk1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new ap5(bundle), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        hl1 hl1Var = this.c;
        if (hl1Var == null || !hl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        hl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.T);
        v28.f(this.currentAccount).b(this, v28.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            cq7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
                tLMethod_messages_getExportedChatInvites.peer = getMessagesController().n1(-j);
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().u1(getUserConfig().f());
                tLMethod_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getExportedChatInvites, new al1(this, (byte) 3));
            }
        }
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.a = this;
            i06Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        v28.f(this.currentAccount).n(this, v28.T);
        v28.f(this.currentAccount).n(this, v28.U);
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.c();
        }
        cn.C2(getParentActivity(), this.classGuid);
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.u();
        }
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.v();
        }
        cn.Z2(getParentActivity(), this.classGuid);
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            zn6 zn6Var = this.k0;
            if (zn6Var == null || zn6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(d7c.v0(null, d7c.b6, false));
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        hl1 hl1Var = this.c;
        y04 y04Var = hl1Var.a;
        y04Var.requestFocus();
        d14 d14Var = hl1Var.T;
        if (d14Var != null) {
            ((y42) ((wvd) d14Var).b).v(y04Var);
        } else {
            cn.I3(y04Var);
        }
    }

    public final void p0(boolean z, boolean z2) {
        if (this.h == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        if (!z2) {
            fl1 fl1Var = this.h;
            if (z) {
                fl1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            fl1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            fl1 fl1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fl1Var2, (Property<fl1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<gl1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            fl1 fl1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(fl1Var3, (Property<fl1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<gl1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new a8((byte) 12, (Object) this, z));
        this.n.start();
    }

    public final void q0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131744285, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131744286, null);
        alertDialog$Builder.j(uo6.M0(2131742658, null), null);
        alertDialog$Builder.g(uo6.M0(2131744294, null), new ye1((Object) this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        ph6 ph6Var = new ph6(2, this.currentAccount, null, getParentActivity(), this);
        ph6Var.p2 = true;
        ph6Var.B2 = new zk1(this, (byte) 2);
        showDialog(ph6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            i06 i06Var = this.w;
            if (i06Var != null) {
                i06Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                hl1 hl1Var = this.c;
                if (hl1Var != null) {
                    hl1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0(boolean z) {
        if (!z) {
            cn.r(this.z0);
        }
        y3b y3bVar = this.a;
        if (y3bVar != null) {
            y3bVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            i06 i06Var = this.w;
            if (i06Var != null && (str = i06Var.f) != null) {
                bundle.putString("path", str);
            }
            hl1 hl1Var = this.c;
            if (hl1Var != null) {
                String obj = hl1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.e0 || this.n0) {
            m4c m4cVar = this.W;
            int i2 = d7c.v6;
            m4cVar.setTag(Integer.valueOf(i2));
            f8c.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            m4c m4cVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                m4cVar2.setText(uo6.M0(z2 ? 2131748278 : 2131748275, null));
                this.Z.setText(this.e0 ? uo6.M0(2131752334, null) : uo6.M0(2131752316, null));
            } else {
                m4cVar2.setText(uo6.M0(z2 ? 2131752256 : 2131752191, null));
                this.Z.setText(this.e0 ? uo6.M0(2131752334, null) : uo6.M0(2131752316, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : cn.M(7.0f));
            ni6 ni6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            ni6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            wh1 wh1Var = this.Y;
            if (!this.e0 && wh1Var.length() != 0) {
                i = 0;
            }
            wh1Var.setVisibility(i);
        } else {
            this.W.setText(uo6.M0(2131752476, null));
            m4c m4cVar3 = this.W;
            int i3 = d7c.j7;
            m4cVar3.setTag(Integer.valueOf(i3));
            f8c.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            zn6 zn6Var = this.k0;
            if (z3) {
                zn6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                zn6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        cn.x1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // h06
    public final void a0() {
    }
}
