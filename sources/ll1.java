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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ll1 extends e implements f38, l06 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public xr5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public vj9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public pi6 T;
    public bk9 U;
    public bk9 V;
    public s5c W;
    public s5c X;
    public yh1 Y;
    public xr5 Z;
    public y4b a;
    public int a0;
    public sga b;
    public String b0;
    public jl1 c;
    public dl1 c0;
    public qva d;
    public boolean d0;
    public ge0 e;
    public boolean e0;
    public eb1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public hl1 h;
    public boolean h0;
    public s5c i0;
    public final ArrayList j0;
    public co6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public il1 r;
    public TLRPC.VideoSize r0;
    public final le0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final m06 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public dyc x0;
    public TLRPC.FileLocation y;
    public ef y0;
    public final bl1 z0;

    public ll1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        byte b = 1;
        this.n0 = true;
        byte b2 = 0;
        this.z0 = new bl1(this, b2);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new le0((h8c) null);
            this.w = new m06(1, true, true);
            TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
            tLMethod_channels_checkUsername.username = "1";
            tLMethod_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new cl1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new cl1(this, b2));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // l06
    public final boolean C() {
        return false;
    }

    @Override // l06
    public final void M(float f) {
        il1 il1Var = this.r;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(f);
    }

    @Override // l06
    public final void U(boolean z, boolean z2) {
        il1 il1Var = this.r;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.b7));
        hashSet.add(Integer.valueOf(l8c.a7));
        hashSet.add(Integer.valueOf(l8c.F6));
    }

    @Override // l06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        jl1 jl1Var;
        final ll1 ll1Var = this;
        jl1 jl1Var2 = ll1Var.c;
        if (jl1Var2 != null) {
            jl1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        ll1Var.setHasOwnBackground(true);
        ll1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ll1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(ll1Var, (byte) 23));
        v4b v4bVar = ll1Var.simpleActionBar;
        int i = ll1Var.l0;
        ll1Var.a = v4bVar.D(1, xo6.M0(i == 0 ? 2131751676 : ll1Var.x0 == null ? 2131747816 : 2131751277, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        ll1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        sga sgaVar = new sga(context, ll1Var.O, ll1Var.resourceProvider, false);
        ll1Var.b = sgaVar;
        sgaVar.setFillViewport(true);
        ll1Var.b.setDrawBackground(true);
        ll1Var.b.setOverScrollMode(0);
        ll1Var.b.addView(ll1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            ll1Var.simpleActionBar.setTitle(xo6.M0(2131747917, null));
            f11 f11Var = new f11(ll1Var, context, c6 == true ? 1 : 0);
            f11Var.setOnTouchListener(new s8((byte) 24));
            f11Var.addView(ll1Var.b, mgf.g());
            ll1Var.fragmentView = f11Var;
            FrameLayout frameLayout = new FrameLayout(context);
            ll1Var.O.addView(frameLayout, mgf.o(-1, -2));
            ge0 ge0Var = new ge0(b2, context, ll1Var);
            ll1Var.e = ge0Var;
            ge0Var.setRoundRadius(cn.M(32.0f));
            le0 le0Var = ll1Var.s;
            le0Var.j(5L, null, null, null);
            ll1Var.e.setImageDrawable(le0Var);
            ge0 ge0Var2 = ll1Var.e;
            boolean z = xo6.a0;
            frameLayout.addView(ge0Var2, mgf.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            eb1 eb1Var = new eb1((Object) ll1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            ll1Var.f = eb1Var;
            eb1Var.setContentDescription(xo6.M0(2131752136, null));
            eb1 eb1Var2 = ll1Var.f;
            boolean z2 = xo6.a0;
            frameLayout.addView(eb1Var2, mgf.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            ll1Var.f.setOnClickListener(new el1(ll1Var, c4 == true ? 1 : 0));
            ll1Var.N = new vj9(R.raw.camera, cn.M(60.0f), cn.M(60.0f), false, null);
            hl1 hl1Var = new hl1(b, context, ll1Var);
            ll1Var.h = hl1Var;
            hl1Var.setScaleType(ImageView.ScaleType.CENTER);
            ll1Var.h.setAnimation(ll1Var.N);
            ll1Var.h.setEnabled(false);
            ll1Var.h.setClickable(false);
            ll1Var.h.setPadding(cn.M(0.0f), 0, 0, cn.M(1.0f));
            hl1 hl1Var2 = ll1Var.h;
            boolean z3 = xo6.a0;
            frameLayout.addView(hl1Var2, mgf.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            il1 il1Var = new il1(ll1Var, context, b);
            ll1Var.r = il1Var;
            il1Var.setSize(cn.M(30.0f));
            ll1Var.r.setProgressColor(-1);
            ll1Var.r.setNoProgress(false);
            il1 il1Var2 = ll1Var.r;
            boolean z4 = xo6.a0;
            frameLayout.addView(il1Var2, mgf.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            ll1Var.p0(false, false);
            jl1 jl1Var3 = new jl1(context, f11Var, ll1Var, 0, false, null, (byte) 0);
            ll1Var = ll1Var;
            ll1Var.c = jl1Var3;
            jl1Var3.N = true;
            jl1Var3.setHint(xo6.M0(2131751047, null));
            String str = ll1Var.I;
            if (str != null) {
                ll1Var.c.setText(str);
                ll1Var.I = null;
            }
            ll1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ll1Var.c.getEditText().setSingleLine(true);
            ll1Var.c.getEditText().setImeOptions(5);
            ll1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ll1Var) { // from class: fl1
                public final /* synthetic */ ll1 b;

                {
                    this.b = ll1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    ll1 ll1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(ll1Var2.c.getEditText().getText())) {
                                ll1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                ll1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            ll1Var.c.getEditText().addTextChangedListener(new kl1(ll1Var, b));
            jl1 jl1Var4 = ll1Var.c;
            boolean z5 = xo6.a0;
            frameLayout.addView(jl1Var4, mgf.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            ll1Var.O.addView(new qva(context, (dg9) null), mgf.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            ll1Var.O.addView(frameLayout2, mgf.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ll1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            n9c.D(ll1Var.x, l8c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = ll1Var.x;
            int i2 = l8c.A6;
            n9c.X(editTextBoldCursor2, i2, null);
            ll1Var.x.setBackgroundDrawable(null);
            ll1Var.x.setPadding(0, 0, 0, cn.M(6.0f));
            ll1Var.x.setGravity(xo6.a0 ? 5 : 3);
            ll1Var.x.setInputType(180225);
            ll1Var.x.setImeOptions(6);
            ll1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(j38.E1)});
            ll1Var.x.setHint(xo6.M0(2131751382, null));
            n9c.v(ll1Var.x, i2, null);
            ll1Var.x.setCursorSize(cn.M(20.0f));
            ll1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(ll1Var.x, mgf.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = ll1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(ll1Var) { // from class: fl1
                public final /* synthetic */ ll1 b;

                {
                    this.b = ll1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    ll1 ll1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(ll1Var2.c.getEditText().getText())) {
                                ll1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                ll1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            s5c s5cVar = new s5c(context, ll1Var.resourceProvider);
            ll1Var.X = s5cVar;
            s5cVar.setText(xo6.M0(2131751385, null));
            ll1Var.O.addView(ll1Var.X, mgf.o(-1, -2));
            y4b y4bVar = ll1Var.a;
            if (y4bVar != null && i == 0 && (jl1Var = ll1Var.c) != null) {
                y4bVar.a(jl1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(ll1Var.b, mgf.g());
            ll1Var.fragmentView = frameLayout3;
            pq7 messagesController = ll1Var.getMessagesController();
            long j = ll1Var.m0;
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
            boolean z6 = N0 != null && (!hh2.T(N0) || hh2.n0(N0));
            ll1Var.M = z6;
            ll1Var.simpleActionBar.setTitle(xo6.M0(z6 ? 2131749039 : 2131752222, null));
            xr5 xr5Var = new xr5(context, 23);
            ll1Var.K = xr5Var;
            xr5Var.setHeight(46);
            ll1Var.K.setText(xo6.M0(ll1Var.M ? 2131749030 : 2131752200, null));
            ll1Var.O.addView(ll1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            ll1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            ll1Var.O.addView(ll1Var.J, mgf.o(-1, -2));
            ll1Var.U = new bk9(context, false);
            Boolean bool = ll1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                ll1Var.e0 = true;
            }
            boolean z7 = ll1Var.M;
            bk9 bk9Var = ll1Var.U;
            if (z7) {
                bk9Var.b(xo6.M0(2131748274, null), xo6.M0(2131748273, null), false, !ll1Var.e0);
            } else {
                bk9Var.b(xo6.M0(2131752247, null), xo6.M0(2131752244, null), false, !ll1Var.e0);
            }
            ll1Var.U.setOnClickListener(new el1(ll1Var, b2));
            if (bool == null || bool.booleanValue()) {
                ll1Var.J.addView(ll1Var.U, mgf.o(-1, -2));
            }
            ll1Var.V = new bk9(context, false);
            if (bool != null && bool.booleanValue()) {
                ll1Var.e0 = false;
            }
            boolean z8 = ll1Var.M;
            bk9 bk9Var2 = ll1Var.V;
            if (z8) {
                bk9Var2.b(xo6.M0(2131748277, null), xo6.M0(2131748276, null), false, ll1Var.e0);
            } else {
                bk9Var2.b(xo6.M0(2131752258, null), xo6.M0(2131752257, null), false, ll1Var.e0);
            }
            ll1Var.V.setOnClickListener(new el1(ll1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ll1Var.J.addView(ll1Var.V, mgf.o(-1, -2));
            }
            qva qvaVar = new qva(context, (dg9) null);
            ll1Var.d = qvaVar;
            ll1Var.O.addView(qvaVar, mgf.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            ll1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            ll1Var.O.addView(ll1Var.Q, mgf.o(-1, -2));
            xr5 xr5Var2 = new xr5(context, 23);
            ll1Var.Z = xr5Var2;
            ll1Var.Q.addView(xr5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ll1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            ll1Var.Q.addView(ll1Var.R, mgf.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            ll1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(pq7.v1(ll1Var.currentAccount).S2 + "/");
            ll1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = ll1Var.L;
            int i3 = l8c.B6;
            n9c.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = ll1Var.L;
            int i4 = l8c.A6;
            n9c.X(editTextBoldCursor6, i4, null);
            ll1Var.L.setMaxLines(1);
            ll1Var.L.setLines(1);
            ll1Var.L.setEnabled(false);
            ll1Var.L.setBackgroundDrawable(null);
            ll1Var.L.setPadding(0, 0, 0, 0);
            ll1Var.L.setSingleLine(true);
            ll1Var.L.setInputType(163840);
            ll1Var.L.setImeOptions(6);
            ll1Var.R.addView(ll1Var.L, mgf.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            ll1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            n9c.D(ll1Var.x, i3, null);
            n9c.X(ll1Var.x, i4, null);
            ll1Var.x.setMaxLines(1);
            ll1Var.x.setLines(1);
            ll1Var.x.setBackgroundDrawable(null);
            ll1Var.x.setPadding(0, 0, 0, 0);
            ll1Var.x.setSingleLine(true);
            ll1Var.x.setInputType(163872);
            ll1Var.x.setImeOptions(6);
            ll1Var.x.setHint(xo6.M0(2131752190, null));
            n9c.v(ll1Var.x, i4, null);
            ll1Var.x.setCursorSize(cn.M(20.0f));
            ll1Var.x.setCursorWidth(1.5f);
            ll1Var.R.addView(ll1Var.x, mgf.o(-1, 36));
            ll1Var.x.addTextChangedListener(new kl1(ll1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            ll1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            ll1Var.Q.addView(ll1Var.S, mgf.o(-1, -2));
            pi6 pi6Var = new pi6(context, ll1Var, null, true, hh2.T(ll1Var.getMessagesController().N0(Long.valueOf(j))));
            ll1Var.T = pi6Var;
            pi6Var.b(true);
            ll1Var.T.e(0, null, false);
            ll1Var.S.addView(ll1Var.T);
            yh1 yh1Var = new yh1((byte) (c == true ? 1 : 0), context, (Object) ll1Var);
            ll1Var.Y = yh1Var;
            n9c.G(yh1Var, l8c.D6, null);
            n9c.C(ll1Var.Y, l8c.E6, null);
            ll1Var.Y.setTextSize(1, 15.0f);
            ll1Var.Y.setGravity(xo6.a0 ? 5 : 3);
            ll1Var.Y.setVisibility(8);
            ll1Var.Y.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
            ll1Var.Q.addView(ll1Var.Y, mgf.t(-2, -2, xo6.a0 ? 5 : 3, 20, 3, 20, 7));
            s5c s5cVar2 = new s5c(context, ll1Var.resourceProvider);
            ll1Var.W = s5cVar2;
            ll1Var.O.addView(s5cVar2, mgf.o(-1, -2));
            co6 co6Var = new co6(context);
            ll1Var.k0 = co6Var;
            ll1Var.O.addView(co6Var, mgf.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            ll1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            ll1Var.O.addView(ll1Var.P, mgf.o(-1, -2));
            s5c s5cVar3 = new s5c(context, ll1Var.resourceProvider);
            ll1Var.i0 = s5cVar3;
            ll1Var.O.addView(s5cVar3, mgf.o(-1, -2));
            ll1Var.t0();
        }
        return ll1Var.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.U) {
            ef efVar = this.y0;
            if (efVar != null) {
                try {
                    efVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
            return;
        }
        if (i == j38.T) {
            ef efVar2 = this.y0;
            if (efVar2 != null) {
                try {
                    efVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    tk4.g(e2, true);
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
                pq7.v1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            ll1 ll1Var = new ll1(bundle);
            ll1Var.x0 = this.x0;
            presentFragment(ll1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        m06 m06Var = this.w;
        if (m06Var == null || !m06Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        m06 m06Var = this.w;
        return (m06Var == null || dialog != m06Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // l06
    public final boolean f() {
        return true;
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final sga getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        jl1 jl1Var = this.c;
        int i = l8c.e6;
        arrayList.add(new p9c(jl1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        jl1 jl1Var2 = this.c;
        int i2 = l8c.f6;
        arrayList.add(new p9c(jl1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = l8c.c6;
        arrayList.add(new p9c(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.k0, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = l8c.v0(null, l8c.O7, false) + ((l8c.v0(null, l8c.N7, false) + ((l8c.v0(null, l8c.M7, false) + ((l8c.v0(null, l8c.L7, false) + ((l8c.v0(null, l8c.K7, false) + ((l8c.v0(null, l8c.J7, false) + ((l8c.v0(null, l8c.I7, false) + (l8c.v0(null, l8c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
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
        dl1 dl1Var = this.c0;
        if (dl1Var != null) {
            cn.r(dl1Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(xo6.M0(2131748545, null));
                yh1 yh1Var = this.Y;
                int i = l8c.j7;
                yh1Var.setTag(Integer.valueOf(i));
                n9c.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(xo6.M0(2131748541, null));
                    yh1 yh1Var2 = this.Y;
                    int i3 = l8c.j7;
                    yh1Var2.setTag(Integer.valueOf(i3));
                    n9c.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(xo6.M0(2131748545, null));
                    yh1 yh1Var3 = this.Y;
                    int i4 = l8c.j7;
                    yh1Var3.setTag(Integer.valueOf(i4));
                    n9c.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(xo6.M0(2131748543, null));
            yh1 yh1Var4 = this.Y;
            int i5 = l8c.j7;
            yh1Var4.setTag(Integer.valueOf(i5));
            n9c.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        yh1 yh1Var5 = this.Y;
        if (length > 32) {
            yh1Var5.setText(xo6.M0(2131748544, null));
            yh1 yh1Var6 = this.Y;
            int i6 = l8c.j7;
            yh1Var6.setTag(Integer.valueOf(i6));
            n9c.X(this.Y, i6, null);
            return;
        }
        yh1Var5.setText(xo6.M0(2131748558, null));
        yh1 yh1Var7 = this.Y;
        int i7 = l8c.z6;
        yh1Var7.setTag(Integer.valueOf(i7));
        n9c.X(this.Y, i7, null);
        this.b0 = str;
        dl1 dl1Var2 = new dl1(this, str, b);
        this.c0 = dl1Var2;
        cn.h3(dl1Var2, 300L);
    }

    public final /* synthetic */ void k0(String str) {
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
        tLMethod_channels_checkUsername.username = str;
        tLMethod_channels_checkUsername.channel = pq7.v1(this.currentAccount).i1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new eq0((Object) this, (Object) str, (Object) tLMethod_channels_checkUsername, (byte) 14), 2);
    }

    public final /* synthetic */ void l0(TLRPC.Chat chat) {
        TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
        tLMethod_channels_updateUsername.channel = pq7.j1(chat);
        tLMethod_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_updateUsername, new cl1(this, (byte) 2), 64);
    }

    public final void m0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            efVar.X = cn.W2(xo6.a0("RevokeLinkAlert", null, 2131745580, pq7.v1(i).S2 + "/" + hh2.K(currentChannel, false), currentChannel.title));
        } else {
            efVar.X = cn.W2(xo6.a0("RevokeLinkAlertChannel", null, 2131745579, pq7.v1(i).S2 + "/" + hh2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131745582, null), new g31((Object) this, (Object) currentChannel, (byte) 10));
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
        bl1 bl1Var = this.z0;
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
                cn.h3(bl1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(pq7.v1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (z) {
                dyc dycVar = this.x0;
                if (dycVar != null) {
                    dycVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131752245, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131752246, null);
                    alertDialog$Builder.j(xo6.M0(2131751964, null), null);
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
                cn.h3(bl1Var, 200L);
                pq7 v1 = pq7.v1(this.currentAccount);
                String str = this.b0;
                bl1 bl1Var2 = new bl1(this, (byte) 3);
                bl1 bl1Var3 = new bl1(this, (byte) 4);
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                long j2 = this.m0;
                tLMethod_channels_updateUsername.channel = v1.i1(j2);
                tLMethod_channels_updateUsername.username = str;
                v1.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new on7(v1, j2, str, bl1Var2, this, tLMethod_channels_updateUsername, bl1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new ep5(bundle), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jl1 jl1Var = this.c;
        if (jl1Var == null || !jl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        jl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.T);
        j38.f(this.currentAccount).b(this, j38.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            pq7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull O0 = messagesController.O0(j);
            if (O0 != null) {
                this.g0 = O0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
                tLMethod_messages_getExportedChatInvites.peer = getMessagesController().m1(-j);
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().t1(getUserConfig().f());
                tLMethod_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getExportedChatInvites, new cl1(this, (byte) 3));
            }
        }
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.a = this;
            m06Var.b = this;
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
        j38.f(this.currentAccount).n(this, j38.T);
        j38.f(this.currentAccount).n(this, j38.U);
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.c();
        }
        cn.C2(getParentActivity(), this.classGuid);
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.u();
        }
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.v();
        }
        cn.Z2(getParentActivity(), this.classGuid);
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            co6 co6Var = this.k0;
            if (co6Var == null || co6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(l8c.v0(null, l8c.b6, false));
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        jl1 jl1Var = this.c;
        a14 a14Var = jl1Var.a;
        a14Var.requestFocus();
        f14 f14Var = jl1Var.T;
        if (f14Var != null) {
            ((a52) ((fxd) f14Var).b).v(a14Var);
        } else {
            cn.I3(a14Var);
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
            hl1 hl1Var = this.h;
            if (z) {
                hl1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            hl1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            hl1 hl1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(hl1Var2, (Property<hl1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<il1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            hl1 hl1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(hl1Var3, (Property<hl1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<il1, Float>) property2, 0.0f));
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
        String M0 = xo6.M0(2131744282, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131744283, null);
        alertDialog$Builder.j(xo6.M0(2131742655, null), null);
        alertDialog$Builder.g(xo6.M0(2131744291, null), new af1((Object) this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        rh6 rh6Var = new rh6(2, this.currentAccount, null, getParentActivity(), this);
        rh6Var.p2 = true;
        rh6Var.B2 = new bl1(this, (byte) 2);
        showDialog(rh6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            m06 m06Var = this.w;
            if (m06Var != null) {
                m06Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                jl1 jl1Var = this.c;
                if (jl1Var != null) {
                    jl1Var.setText(string);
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
        y4b y4bVar = this.a;
        if (y4bVar != null) {
            y4bVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            m06 m06Var = this.w;
            if (m06Var != null && (str = m06Var.f) != null) {
                bundle.putString("path", str);
            }
            jl1 jl1Var = this.c;
            if (jl1Var != null) {
                String obj = jl1Var.getText().toString();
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
            s5c s5cVar = this.W;
            int i2 = l8c.v6;
            s5cVar.setTag(Integer.valueOf(i2));
            n9c.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            s5c s5cVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                s5cVar2.setText(xo6.M0(z2 ? 2131748275 : 2131748272, null));
                this.Z.setText(this.e0 ? xo6.M0(2131752334, null) : xo6.M0(2131752316, null));
            } else {
                s5cVar2.setText(xo6.M0(z2 ? 2131752256 : 2131752191, null));
                this.Z.setText(this.e0 ? xo6.M0(2131752334, null) : xo6.M0(2131752316, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : cn.M(7.0f));
            pi6 pi6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            pi6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            yh1 yh1Var = this.Y;
            if (!this.e0 && yh1Var.length() != 0) {
                i = 0;
            }
            yh1Var.setVisibility(i);
        } else {
            this.W.setText(xo6.M0(2131752476, null));
            s5c s5cVar3 = this.W;
            int i3 = l8c.j7;
            s5cVar3.setTag(Integer.valueOf(i3));
            n9c.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            co6 co6Var = this.k0;
            if (z3) {
                co6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                co6Var.setVisibility(8);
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

    @Override // l06
    public final void a0() {
    }
}
