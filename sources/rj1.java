// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rj1 extends e implements zu7, lt5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public zk5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public ia9 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public cb6 R;
    public oa9 S;
    public oa9 T;
    public wtb U;
    public TextView V;
    public eg1 W;
    public zk5 X;
    public int Y;
    public String Z;
    public t7 a;
    public i41 a0;
    public n63 b;
    public boolean b0;
    public bk2 c;
    public boolean c0;
    public xw3 d;
    public boolean d0;
    public ska e;
    public TLRPC.TL_chatInviteExported e0;
    public uc0 f;
    public boolean f0;
    public wtb g0;
    public k91 h;
    public final ArrayList h0;
    public pg6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public oj1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public pj1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public zkc v0;
    public final zc0 w;
    public de w0;
    public final mt5 x;
    public final ij1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public rj1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        byte b = 1;
        this.l0 = true;
        byte b2 = 0;
        this.x0 = new ij1(this, b2);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new zc0((iwb) null);
            this.x = new mt5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new kj1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new kj1(this, b2));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override // lt5
    public final void J(float f) {
        pj1 pj1Var = this.s;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(f);
    }

    @Override // lt5
    public final void P(boolean z, boolean z2) {
        pj1 pj1Var = this.s;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(0.0f);
    }

    @Override // lt5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.h7));
        hashSet.add(Integer.valueOf(nwb.g7));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final rj1 rj1Var = this;
        xw3 xw3Var = rj1Var.d;
        if (xw3Var != null) {
            xw3Var.q();
        }
        rj1Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        rj1Var.actionBar.setAllowOverlayTitle(true);
        rj1Var.actionBar.setActionBarMenuOnItemClick(new t8(rj1Var, (byte) 22));
        s6 x = rj1Var.actionBar.x();
        Drawable e = k10.e(context, R.drawable.ic_ab_done);
        int i2 = nwb.v8;
        final byte b2 = 0;
        int x0 = nwb.x0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(x0, mode));
        bk2 bk2Var = new bk2(nwb.x0(null, i2, false));
        rj1Var.c = bk2Var;
        n63 n63Var = new n63(e, bk2Var);
        rj1Var.b = n63Var;
        int M = bm.M(56.0f);
        String M0 = kh6.M0(2131751312, null);
        boolean z = x.c;
        a aVar = x.b;
        t7 c = x.c(1, 0, null, z ? aVar.r0 : aVar.q0, n63Var, M, M0, null);
        rj1Var.a = c;
        lxb.x(c, e, i2, null, mode);
        byte b3 = 2;
        int i3 = rj1Var.j0;
        if (i3 == 0) {
            rj1Var.actionBar.setTitle(kh6.M0(2131748021, null));
            rz0 rz0Var = new rz0(rj1Var, context, b);
            rz0Var.setOnTouchListener(new r8((byte) 26));
            rj1Var.fragmentView = rz0Var;
            int i4 = nwb.d6;
            rz0Var.setTag(Integer.valueOf(i4));
            lxb.h(i4, null, rj1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            rj1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            rz0Var.addView(rj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            rj1Var.M.addView(frameLayout, k1f.o(-1, -2));
            uc0 uc0Var = new uc0(b3, context, rj1Var);
            rj1Var.f = uc0Var;
            uc0Var.setRoundRadius(bm.M(32.0f));
            zc0 zc0Var = rj1Var.w;
            zc0Var.j(5L, null, null, null);
            rj1Var.f.setImageDrawable(zc0Var);
            uc0 uc0Var2 = rj1Var.f;
            boolean z2 = kh6.a0;
            frameLayout.addView(uc0Var2, k1f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91(rj1Var, context, paint, b);
            rj1Var.h = k91Var;
            k91Var.setContentDescription(kh6.M0(2131752170, null));
            k91 k91Var2 = rj1Var.h;
            boolean z3 = kh6.a0;
            frameLayout.addView(k91Var2, k1f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 12.0f));
            rj1Var.h.setOnClickListener(new lj1(rj1Var, b));
            rj1Var.L = new ia9(R.raw.camera, bm.M(60.0f), bm.M(60.0f), false, null);
            oj1 oj1Var = new oj1(b2, context, rj1Var);
            rj1Var.n = oj1Var;
            oj1Var.setScaleType(ImageView.ScaleType.CENTER);
            rj1Var.n.setAnimation(rj1Var.L);
            rj1Var.n.setEnabled(false);
            rj1Var.n.setClickable(false);
            rj1Var.n.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
            oj1 oj1Var2 = rj1Var.n;
            boolean z4 = kh6.a0;
            frameLayout.addView(oj1Var2, k1f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 15.0f, 12.0f, z4 ? 15.0f : 0.0f, 12.0f));
            pj1 pj1Var = new pj1(rj1Var, context, b2);
            rj1Var.s = pj1Var;
            pj1Var.setSize(bm.M(30.0f));
            rj1Var.s.setProgressColor(-1);
            rj1Var.s.setNoProgress(false);
            pj1 pj1Var2 = rj1Var.s;
            boolean z5 = kh6.a0;
            frameLayout.addView(pj1Var2, k1f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 12.0f));
            rj1Var.j0(false, false);
            xw3 xw3Var2 = new xw3(context, rz0Var, rj1Var, 0, false, null);
            rj1Var = rj1Var;
            rj1Var.d = xw3Var2;
            xw3Var2.setHint(kh6.M0(2131751082, null));
            String str = rj1Var.G;
            if (str != null) {
                rj1Var.d.setText(str);
                rj1Var.G = null;
            }
            rj1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            rj1Var.d.getEditText().setSingleLine(true);
            rj1Var.d.getEditText().setImeOptions(5);
            rj1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(rj1Var) { // from class: mj1
                public final /* synthetic */ rj1 b;

                {
                    this.b = rj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                    t7 t7Var;
                    byte b4 = b2;
                    rj1 rj1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i5 == 5 && !TextUtils.isEmpty(rj1Var2.d.getEditText().getText())) {
                                rj1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i5 == 6 && (t7Var = rj1Var2.a) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            xw3 xw3Var3 = rj1Var.d;
            boolean z6 = kh6.a0;
            frameLayout.addView(xw3Var3, k1f.d(-1, -2.0f, 16, z6 ? 5.0f : 96.0f, 0.0f, z6 ? 96.0f : 5.0f, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            rj1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            lxb.D(rj1Var.y, nwb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = rj1Var.y;
            int i5 = nwb.G6;
            lxb.X(editTextBoldCursor2, i5, null);
            rj1Var.y.setBackgroundDrawable(null);
            lxb.F(rj1Var.y, nwb.k6, nwb.l6, nwb.p7, rj1Var.getResourceProvider());
            rj1Var.y.setPadding(0, 0, 0, bm.M(6.0f));
            rj1Var.y.setGravity(kh6.a0 ? 5 : 3);
            rj1Var.y.setInputType(180225);
            rj1Var.y.setImeOptions(6);
            rj1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(dv7.E1)});
            rj1Var.y.setHint(kh6.M0(2131751417, null));
            lxb.v(rj1Var.y, i5, null);
            rj1Var.y.setCursorSize(bm.M(20.0f));
            rj1Var.y.setCursorWidth(1.5f);
            rj1Var.M.addView(rj1Var.y, k1f.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            rj1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(rj1Var) { // from class: mj1
                public final /* synthetic */ rj1 b;

                {
                    this.b = rj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i52, KeyEvent keyEvent) {
                    t7 t7Var;
                    byte b4 = b;
                    rj1 rj1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i52 == 5 && !TextUtils.isEmpty(rj1Var2.d.getEditText().getText())) {
                                rj1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i52 == 6 && (t7Var = rj1Var2.a) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            rj1Var.y.addTextChangedListener(new qj1(b2));
            TextView textView = new TextView(context);
            rj1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            lxb.X(rj1Var.V, nwb.F6, null);
            rj1Var.V.setGravity(kh6.a0 ? 5 : 3);
            rj1Var.V.setText(kh6.M0(2131751420, null));
            rj1Var.M.addView(rj1Var.V, k1f.t(-2, -2, kh6.a0 ? 5 : 3, 24, 10, 24, 20));
        } else if (i3 == 1) {
            ScrollView scrollView = new ScrollView(context);
            rj1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout2 = new LinearLayout(context);
            rj1Var.M = linearLayout2;
            linearLayout2.setOrientation(1);
            scrollView.addView(rj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            xi7 messagesController = rj1Var.getMessagesController();
            long j = rj1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            boolean z7 = M02 != null && (!we2.T(M02) || we2.n0(M02));
            rj1Var.K = z7;
            rj1Var.actionBar.setTitle(kh6.M0(z7 ? 2131749138 : 2131752256, null));
            View view = rj1Var.fragmentView;
            int i6 = nwb.a7;
            view.setTag(Integer.valueOf(i6));
            lxb.h(i6, null, rj1Var.fragmentView);
            zk5 zk5Var = new zk5(context, 23);
            rj1Var.I = zk5Var;
            zk5Var.setHeight(46);
            zk5 zk5Var2 = rj1Var.I;
            int i7 = nwb.d6;
            lxb.h(i7, null, zk5Var2);
            rj1Var.I.setText(kh6.M0(rj1Var.K ? 2131749129 : 2131752234, null));
            rj1Var.M.addView(rj1Var.I);
            LinearLayout linearLayout3 = new LinearLayout(context);
            rj1Var.H = linearLayout3;
            linearLayout3.setOrientation(1);
            lxb.h(i7, null, rj1Var.H);
            rj1Var.M.addView(rj1Var.H, k1f.o(-1, -2));
            oa9 oa9Var = new oa9(context, false);
            rj1Var.S = oa9Var;
            pg0 M03 = nwb.M0(false);
            int i8 = nwb.i6;
            hxb M2 = lxb.M(i8);
            oa9Var.setBackground(M03);
            lxb.j(oa9Var, M03, null, M2, null);
            Boolean bool = rj1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                rj1Var.c0 = true;
            }
            boolean z8 = rj1Var.K;
            oa9 oa9Var2 = rj1Var.S;
            if (z8) {
                i = 1;
                oa9Var2.b(kh6.M0(2131748373, null), kh6.M0(2131748372, null), false, !rj1Var.c0);
            } else {
                i = 1;
                oa9Var2.b(kh6.M0(2131752281, null), kh6.M0(2131752278, null), false, !rj1Var.c0);
            }
            rj1Var.S.setOnClickListener(new lj1(rj1Var, b3));
            if (bool == null || bool.booleanValue()) {
                rj1Var.H.addView(rj1Var.S, k1f.o(-1, -2));
            }
            oa9 oa9Var3 = new oa9(context, false);
            rj1Var.T = oa9Var3;
            pg0 M04 = nwb.M0(false);
            hxb M3 = lxb.M(i8);
            oa9Var3.setBackground(M04);
            lxb.j(oa9Var3, M04, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                rj1Var.c0 = false;
            }
            boolean z9 = rj1Var.K;
            oa9 oa9Var4 = rj1Var.T;
            if (z9) {
                oa9Var4.b(kh6.M0(2131748376, null), kh6.M0(2131748375, null), false, rj1Var.c0);
            } else {
                oa9Var4.b(kh6.M0(2131752292, null), kh6.M0(2131752291, null), false, rj1Var.c0);
            }
            rj1Var.T.setOnClickListener(new lj1(rj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                rj1Var.H.addView(rj1Var.T, k1f.o(-1, -2));
            }
            ska skaVar = new ska(context, (op9) null);
            rj1Var.e = skaVar;
            rj1Var.M.addView(skaVar, k1f.o(-1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            rj1Var.O = linearLayout4;
            linearLayout4.setOrientation(i);
            lxb.h(i7, null, rj1Var.O);
            rj1Var.M.addView(rj1Var.O, k1f.o(-1, -2));
            zk5 zk5Var3 = new zk5(context);
            rj1Var.X = zk5Var3;
            rj1Var.O.addView(zk5Var3);
            LinearLayout linearLayout5 = new LinearLayout(context);
            rj1Var.P = linearLayout5;
            linearLayout5.setOrientation(0);
            rj1Var.O.addView(rj1Var.P, k1f.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
            rj1Var.J = editTextBoldCursor3;
            editTextBoldCursor3.setText(xi7.s1(rj1Var.currentAccount).P2 + "/");
            rj1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor4 = rj1Var.J;
            int i9 = nwb.H6;
            lxb.D(editTextBoldCursor4, i9, null);
            EditTextBoldCursor editTextBoldCursor5 = rj1Var.J;
            int i10 = nwb.G6;
            lxb.X(editTextBoldCursor5, i10, null);
            rj1Var.J.setMaxLines(1);
            rj1Var.J.setLines(1);
            rj1Var.J.setEnabled(false);
            rj1Var.J.setBackgroundDrawable(null);
            rj1Var.J.setPadding(0, 0, 0, 0);
            rj1Var.J.setSingleLine(true);
            rj1Var.J.setInputType(163840);
            rj1Var.J.setImeOptions(6);
            rj1Var.P.addView(rj1Var.J, k1f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
            rj1Var.y = editTextBoldCursor6;
            editTextBoldCursor6.setTextSize(1, 18.0f);
            lxb.D(rj1Var.y, i9, null);
            lxb.X(rj1Var.y, i10, null);
            rj1Var.y.setMaxLines(1);
            rj1Var.y.setLines(1);
            rj1Var.y.setBackgroundDrawable(null);
            rj1Var.y.setPadding(0, 0, 0, 0);
            rj1Var.y.setSingleLine(true);
            rj1Var.y.setInputType(163872);
            rj1Var.y.setImeOptions(6);
            rj1Var.y.setHint(kh6.M0(2131752224, null));
            lxb.v(rj1Var.y, i10, null);
            rj1Var.y.setCursorSize(bm.M(20.0f));
            rj1Var.y.setCursorWidth(1.5f);
            rj1Var.P.addView(rj1Var.y, k1f.o(-1, 36));
            rj1Var.y.addTextChangedListener(new d7(rj1Var, (byte) 6));
            LinearLayout linearLayout6 = new LinearLayout(context);
            rj1Var.Q = linearLayout6;
            linearLayout6.setOrientation(1);
            rj1Var.O.addView(rj1Var.Q, k1f.o(-1, -2));
            cb6 cb6Var = new cb6(context, rj1Var, null, true, we2.T(rj1Var.getMessagesController().M0(Long.valueOf(j))));
            rj1Var.R = cb6Var;
            cb6Var.b(true);
            rj1Var.R.d(0, null, false);
            rj1Var.Q.addView(rj1Var.R);
            eg1 eg1Var = new eg1((byte) 1, context, (Object) rj1Var);
            rj1Var.W = eg1Var;
            lxb.G(eg1Var, nwb.J6, null);
            lxb.C(rj1Var.W, nwb.K6, null);
            rj1Var.W.setTextSize(1, 15.0f);
            rj1Var.W.setGravity(kh6.a0 ? 5 : 3);
            rj1Var.W.setVisibility(8);
            rj1Var.W.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
            rj1Var.O.addView(rj1Var.W, k1f.t(-2, -2, kh6.a0 ? 5 : 3, 18, 3, 18, 7));
            wtb wtbVar = new wtb(context);
            rj1Var.U = wtbVar;
            int i11 = nwb.b7;
            lxb.Z(wtbVar, context, R.drawable.greydivider_bottom, i11);
            rj1Var.M.addView(rj1Var.U, k1f.o(-1, -2));
            pg6 pg6Var = new pg6(context);
            rj1Var.i0 = pg6Var;
            rj1Var.M.addView(pg6Var, k1f.o(-1, -2));
            LinearLayout linearLayout7 = new LinearLayout(context);
            rj1Var.N = linearLayout7;
            lxb.h(i7, null, linearLayout7);
            rj1Var.N.setOrientation(1);
            rj1Var.M.addView(rj1Var.N, k1f.o(-1, -2));
            wtb wtbVar2 = new wtb(context);
            rj1Var.g0 = wtbVar2;
            lxb.Z(wtbVar2, context, R.drawable.greydivider_bottom, i11);
            rj1Var.M.addView(rj1Var.g0, k1f.o(-1, -2));
            rj1Var.n0();
        }
        return rj1Var.fragmentView;
    }

    public final void d0() {
        int x0 = nwb.x0(null, nwb.U7, false) + ((nwb.x0(null, nwb.T7, false) + ((nwb.x0(null, nwb.S7, false) + ((nwb.x0(null, nwb.R7, false) + ((nwb.x0(null, nwb.Q7, false) + ((nwb.x0(null, nwb.P7, false) + ((nwb.x0(null, nwb.O7, false) + (nwb.x0(null, nwb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (x0 != this.z0) {
            this.z0 = x0;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.U) {
            de deVar = this.w0;
            if (deVar != null) {
                try {
                    deVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
            m0(false);
            this.t0 = false;
            return;
        }
        if (i == dv7.T) {
            de deVar2 = this.w0;
            if (deVar2 != null) {
                try {
                    deVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.l0);
            Boolean bool = this.m0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.n0 != null || this.o0 != null || this.p0 != null) {
                xi7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            rj1 rj1Var = new rj1(bundle);
            rj1Var.v0 = this.v0;
            presentFragment(rj1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        mt5 mt5Var = this.x;
        if (mt5Var == null || !mt5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        mt5 mt5Var = this.x;
        return (mt5Var == null || dialog != mt5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // lt5
    public final boolean e() {
        return true;
    }

    public final void e0(String str) {
        if (str == null || str.length() <= 0) {
            this.W.setVisibility(8);
        } else {
            this.W.setVisibility(0);
        }
        i41 i41Var = this.a0;
        if (i41Var != null) {
            bm.r(i41Var);
            this.a0 = null;
            this.Z = null;
            if (this.Y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Y, true);
            }
        }
        this.b0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.W.setText(kh6.M0(2131748644, null));
                eg1 eg1Var = this.W;
                int i = nwb.p7;
                eg1Var.setTag(Integer.valueOf(i));
                lxb.X(this.W, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.W.setText(kh6.M0(2131748640, null));
                    eg1 eg1Var2 = this.W;
                    int i3 = nwb.p7;
                    eg1Var2.setTag(Integer.valueOf(i3));
                    lxb.X(this.W, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.W.setText(kh6.M0(2131748644, null));
                    eg1 eg1Var3 = this.W;
                    int i4 = nwb.p7;
                    eg1Var3.setTag(Integer.valueOf(i4));
                    lxb.X(this.W, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.W.setText(kh6.M0(2131748642, null));
            eg1 eg1Var4 = this.W;
            int i5 = nwb.p7;
            eg1Var4.setTag(Integer.valueOf(i5));
            lxb.X(this.W, i5, null);
            return;
        }
        int length = str.length();
        eg1 eg1Var5 = this.W;
        if (length > 32) {
            eg1Var5.setText(kh6.M0(2131748643, null));
            eg1 eg1Var6 = this.W;
            int i6 = nwb.p7;
            eg1Var6.setTag(Integer.valueOf(i6));
            lxb.X(this.W, i6, null);
            return;
        }
        eg1Var5.setText(kh6.M0(2131748657, null));
        eg1 eg1Var7 = this.W;
        int i7 = nwb.F6;
        eg1Var7.setTag(Integer.valueOf(i7));
        lxb.X(this.W, i7, null);
        this.Z = str;
        i41 i41Var2 = new i41(this, str, (byte) 28);
        this.a0 = i41Var2;
        bm.g3(i41Var2, 300L);
    }

    public final /* synthetic */ void f0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = xi7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new no0((Object) this, (Object) str, (Object) tL_channels_checkUsername, (byte) 14), 2);
    }

    public final /* synthetic */ void g0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = xi7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new kj1(this, (byte) 2), 64);
    }

    @Override // lt5
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override // lt5
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xw3 xw3Var = this.d;
        int i = nwb.k6;
        arrayList.add(new nxb(xw3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        xw3 xw3Var2 = this.d;
        int i2 = nwb.l6;
        arrayList.add(new nxb(xw3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = nwb.i6;
        arrayList.add(new nxb(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.i0, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        return arrayList;
    }

    public final void h0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            deVar.U = bm.V2(kh6.a0("RevokeLinkAlert", null, 2131745685, xi7.s1(i).P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
        } else {
            deVar.U = bm.V2(kh6.a0("RevokeLinkAlertChannel", null, 2131745684, xi7.s1(i).P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131745687, null), new q11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(deVar);
    }

    public final /* synthetic */ void i0(de deVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        m0(false);
        deVar.dismiss();
    }

    public final void j0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.r.cancel();
            this.r = null;
        }
        if (!z2) {
            oj1 oj1Var = this.n;
            if (z) {
                oj1Var.setAlpha(1.0f);
                this.n.setVisibility(4);
                this.s.setAlpha(1.0f);
                this.s.setVisibility(0);
                return;
            }
            oj1Var.setAlpha(1.0f);
            this.n.setVisibility(0);
            this.s.setAlpha(0.0f);
            this.s.setVisibility(4);
            return;
        }
        this.r = new AnimatorSet();
        if (z) {
            this.s.setVisibility(0);
            AnimatorSet animatorSet2 = this.r;
            oj1 oj1Var2 = this.n;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var2, (Property<oj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<pj1, Float>) property, 1.0f));
        } else {
            if (this.n.getVisibility() != 0) {
                this.n.setAlpha(0.0f);
            }
            this.n.setVisibility(0);
            AnimatorSet animatorSet3 = this.r;
            oj1 oj1Var3 = this.n;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(oj1Var3, (Property<oj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<pj1, Float>) property2, 0.0f));
        }
        this.r.setDuration(180L);
        this.r.addListener(new a8((byte) 13, (Object) this, z));
        this.r.start();
    }

    public final void k0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131744422, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131744423, null);
        alertDialog$Builder.j(kh6.M0(2131742798, null), null);
        alertDialog$Builder.g(kh6.M0(2131744431, null), new cf1((Object) this, (byte) 2));
        this.w0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        fa6 fa6Var = new fa6(2, this.currentAccount, null, getParentActivity(), this);
        fa6Var.m2 = true;
        fa6Var.y2 = new ij1(this, (byte) 1);
        showDialog(fa6Var);
    }

    public final void m0(boolean z) {
        if (!z) {
            bm.r(this.x0);
        }
        if (this.b != null) {
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b.c, z ? 1.0f : 0.0f);
            this.y0 = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 28));
            this.y0.setDuration((long) (Math.abs(this.b.c - (z ? 1.0f : 0.0f)) * 200.0f));
            this.y0.setInterpolator(t63.f);
            this.y0.start();
        }
    }

    public final void n0() {
        if (this.e == null) {
            return;
        }
        int i = 8;
        if (this.c0 || this.l0) {
            wtb wtbVar = this.U;
            int i2 = nwb.B6;
            wtbVar.setTag(Integer.valueOf(i2));
            lxb.X(this.U.getTextView(), i2, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            wtb wtbVar2 = this.U;
            lxb.Z(wtbVar2, wtbVar2.getContext(), R.drawable.greydivider_bottom, nwb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            wtb wtbVar3 = this.U;
            boolean z2 = this.c0;
            if (z) {
                wtbVar3.setText(kh6.M0(z2 ? 2131748374 : 2131748371, null));
                this.X.setText(this.c0 ? kh6.M0(2131752368, null) : kh6.M0(2131752350, null));
            } else {
                wtbVar3.setText(kh6.M0(z2 ? 2131752290 : 2131752225, null));
                this.X.setText(this.c0 ? kh6.M0(2131752368, null) : kh6.M0(2131752350, null));
            }
            this.P.setVisibility(this.c0 ? 8 : 0);
            this.Q.setVisibility(this.c0 ? 0 : 8);
            this.O.setPadding(0, 0, 0, this.c0 ? 0 : bm.M(7.0f));
            cb6 cb6Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            cb6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            eg1 eg1Var = this.W;
            if (!this.c0 && eg1Var.length() != 0) {
                i = 0;
            }
            eg1Var.setVisibility(i);
        } else {
            this.U.setText(kh6.M0(2131752507, null));
            wtb wtbVar4 = this.U;
            int i3 = nwb.p7;
            wtbVar4.setTag(Integer.valueOf(i3));
            lxb.X(this.U.getTextView(), i3, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                wtb wtbVar5 = this.U;
                lxb.Z(wtbVar5, wtbVar5.getContext(), R.drawable.greydivider_bottom, nwb.b7);
                this.g0.setVisibility(8);
            } else {
                wtb wtbVar6 = this.U;
                lxb.Z(wtbVar6, wtbVar6.getContext(), R.drawable.greydivider, nwb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        bm.w1(this.y);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        xw3 xw3Var = this.d;
        if (xw3Var == null || !xw3Var.e) {
            return true;
        }
        if (!z) {
            return false;
        }
        xw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.T);
        dv7.f(this.currentAccount).b(this, dv7.U);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            xi7 messagesController = getMessagesController();
            long j = this.k0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.e0 = N0.exported_invite;
            }
            if (this.e0 == null) {
                this.d0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new kj1(this, (byte) 3));
            }
        }
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.a = this;
            mt5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        dv7.f(this.currentAccount).n(this, dv7.T);
        dv7.f(this.currentAccount).n(this, dv7.U);
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.c();
        }
        bm.B2(getParentActivity(), this.classGuid);
        xw3 xw3Var = this.d;
        if (xw3Var != null) {
            xw3Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        xw3 xw3Var = this.d;
        if (xw3Var != null) {
            xw3Var.u();
        }
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        xw3 xw3Var = this.d;
        if (xw3Var != null) {
            xw3Var.v();
        }
        bm.Y2(getParentActivity(), this.classGuid);
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            bk2 bk2Var = this.c;
            if (bk2Var != null) {
                bk2Var.b(nwb.x0(null, nwb.v8, false));
            }
            pg6 pg6Var = this.i0;
            if (pg6Var == null || pg6Var.getChildCount() <= 0 || !(this.i0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(nwb.x0(null, nwb.h6, false));
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.j0 == 1) {
            return;
        }
        this.d.requestFocus();
        xw3 xw3Var = this.d;
        rw3 rw3Var = xw3Var.a;
        rw3Var.requestFocus();
        ww3 ww3Var = xw3Var.Q;
        if (ww3Var != null) {
            ((f32) ((oo6) ww3Var).a).w(rw3Var);
        } else {
            bm.H3(rw3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            mt5 mt5Var = this.x;
            if (mt5Var != null) {
                mt5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                xw3 xw3Var = this.d;
                if (xw3Var != null) {
                    xw3Var.setText(string);
                } else {
                    this.G = string;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.j0 == 0) {
            mt5 mt5Var = this.x;
            if (mt5Var != null && (str = mt5Var.f) != null) {
                bundle.putString("path", str);
            }
            xw3 xw3Var = this.d;
            if (xw3Var != null) {
                String obj = xw3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override // lt5
    public final boolean y() {
        return false;
    }

    @Override // lt5
    public final void U() {
    }
}
