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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hj1 extends e implements as7, sr5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public gj5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public l79 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public g96 R;
    public r79 S;
    public r79 T;
    public grb U;
    public TextView V;
    public uf1 W;
    public gj5 X;
    public int Y;
    public String Z;
    public r7 a;
    public x31 a0;
    public d63 b;
    public boolean b0;
    public sj2 c;
    public boolean c0;
    public nw3 d;
    public boolean d0;
    public fia e;
    public TLRPC.TL_chatInviteExported e0;
    public jc0 f;
    public boolean f0;
    public grb g0;
    public y81 h;
    public final ArrayList h0;
    public ue6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public ej1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public fj1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public jic v0;
    public final oc0 w;
    public pd w0;
    public final tr5 x;
    public final yi1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public hj1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        byte b = 1;
        this.l0 = true;
        byte b2 = 0;
        this.x0 = new yi1(this, b2);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new oc0((stb) null);
            this.x = new tr5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new aj1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new aj1(this, b2));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override // sr5
    public final void J(float f) {
        fj1 fj1Var = this.s;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(f);
    }

    @Override // sr5
    public final void P(boolean z, boolean z2) {
        fj1 fj1Var = this.s;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(0.0f);
    }

    @Override // sr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.h7));
        hashSet.add(Integer.valueOf(xtb.g7));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final hj1 hj1Var = this;
        nw3 nw3Var = hj1Var.d;
        if (nw3Var != null) {
            nw3Var.q();
        }
        hj1Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        hj1Var.actionBar.setAllowOverlayTitle(true);
        hj1Var.actionBar.setActionBarMenuOnItemClick(new r8(hj1Var, (byte) 22));
        r6 w = hj1Var.actionBar.w();
        Drawable e = z00.e(context, R.drawable.ic_ab_done);
        int i2 = xtb.v8;
        final byte b2 = 0;
        int w0 = xtb.w0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(w0, mode));
        sj2 sj2Var = new sj2(xtb.w0(null, i2, false));
        hj1Var.c = sj2Var;
        d63 d63Var = new d63(e, sj2Var);
        hj1Var.b = d63Var;
        int M = ol.M(56.0f);
        String M0 = pf6.M0(2131751311, null);
        boolean z = w.c;
        a aVar = w.b;
        r7 c = w.c(1, 0, null, z ? aVar.r0 : aVar.q0, d63Var, M, M0, null);
        hj1Var.a = c;
        vub.x(c, e, i2, null, mode);
        byte b3 = 2;
        int i3 = hj1Var.j0;
        if (i3 == 0) {
            hj1Var.actionBar.setTitle(pf6.M0(2131748029, null));
            gz0 gz0Var = new gz0(hj1Var, context, b);
            gz0Var.setOnTouchListener(new p8((byte) 26));
            hj1Var.fragmentView = gz0Var;
            int i4 = xtb.d6;
            gz0Var.setTag(Integer.valueOf(i4));
            vub.h(i4, null, hj1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            hj1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            gz0Var.addView(hj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            hj1Var.M.addView(frameLayout, tye.o(-1, -2));
            jc0 jc0Var = new jc0(b3, context, hj1Var);
            hj1Var.f = jc0Var;
            jc0Var.setRoundRadius(ol.M(32.0f));
            oc0 oc0Var = hj1Var.w;
            oc0Var.j(5L, null, null, null);
            hj1Var.f.setImageDrawable(oc0Var);
            jc0 jc0Var2 = hj1Var.f;
            boolean z2 = pf6.a0;
            frameLayout.addView(jc0Var2, tye.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            y81 y81Var = new y81(hj1Var, context, paint, b);
            hj1Var.h = y81Var;
            y81Var.setContentDescription(pf6.M0(2131752169, null));
            y81 y81Var2 = hj1Var.h;
            boolean z3 = pf6.a0;
            frameLayout.addView(y81Var2, tye.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 12.0f));
            hj1Var.h.setOnClickListener(new bj1(hj1Var, b));
            hj1Var.L = new l79(R.raw.camera, ol.M(60.0f), ol.M(60.0f), false, null);
            ej1 ej1Var = new ej1(b2, context, hj1Var);
            hj1Var.n = ej1Var;
            ej1Var.setScaleType(ImageView.ScaleType.CENTER);
            hj1Var.n.setAnimation(hj1Var.L);
            hj1Var.n.setEnabled(false);
            hj1Var.n.setClickable(false);
            hj1Var.n.setPadding(ol.M(0.0f), 0, 0, ol.M(1.0f));
            ej1 ej1Var2 = hj1Var.n;
            boolean z4 = pf6.a0;
            frameLayout.addView(ej1Var2, tye.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 15.0f, 12.0f, z4 ? 15.0f : 0.0f, 12.0f));
            fj1 fj1Var = new fj1(hj1Var, context, b2);
            hj1Var.s = fj1Var;
            fj1Var.setSize(ol.M(30.0f));
            hj1Var.s.setProgressColor(-1);
            hj1Var.s.setNoProgress(false);
            fj1 fj1Var2 = hj1Var.s;
            boolean z5 = pf6.a0;
            frameLayout.addView(fj1Var2, tye.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 12.0f));
            hj1Var.j0(false, false);
            nw3 nw3Var2 = new nw3(context, gz0Var, hj1Var, 0, false, null);
            hj1Var = hj1Var;
            hj1Var.d = nw3Var2;
            nw3Var2.setHint(pf6.M0(2131751081, null));
            String str = hj1Var.G;
            if (str != null) {
                hj1Var.d.setText(str);
                hj1Var.G = null;
            }
            hj1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            hj1Var.d.getEditText().setSingleLine(true);
            hj1Var.d.getEditText().setImeOptions(5);
            hj1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(hj1Var) { // from class: cj1
                public final /* synthetic */ hj1 b;

                {
                    this.b = hj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b4 = b2;
                    hj1 hj1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i5 == 5 && !TextUtils.isEmpty(hj1Var2.d.getEditText().getText())) {
                                hj1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i5 == 6 && (r7Var = hj1Var2.a) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            nw3 nw3Var3 = hj1Var.d;
            boolean z6 = pf6.a0;
            frameLayout.addView(nw3Var3, tye.d(-1, -2.0f, 16, z6 ? 5.0f : 96.0f, 0.0f, z6 ? 96.0f : 5.0f, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            hj1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            vub.D(hj1Var.y, xtb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = hj1Var.y;
            int i5 = xtb.G6;
            vub.X(editTextBoldCursor2, i5, null);
            hj1Var.y.setBackgroundDrawable(null);
            vub.F(hj1Var.y, xtb.k6, xtb.l6, xtb.p7, hj1Var.getResourceProvider());
            hj1Var.y.setPadding(0, 0, 0, ol.M(6.0f));
            hj1Var.y.setGravity(pf6.a0 ? 5 : 3);
            hj1Var.y.setInputType(180225);
            hj1Var.y.setImeOptions(6);
            hj1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(es7.E1)});
            hj1Var.y.setHint(pf6.M0(2131751416, null));
            vub.v(hj1Var.y, i5, null);
            hj1Var.y.setCursorSize(ol.M(20.0f));
            hj1Var.y.setCursorWidth(1.5f);
            hj1Var.M.addView(hj1Var.y, tye.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            hj1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(hj1Var) { // from class: cj1
                public final /* synthetic */ hj1 b;

                {
                    this.b = hj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i52, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b4 = b;
                    hj1 hj1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i52 == 5 && !TextUtils.isEmpty(hj1Var2.d.getEditText().getText())) {
                                hj1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i52 == 6 && (r7Var = hj1Var2.a) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            hj1Var.y.addTextChangedListener(new gj1(b2));
            TextView textView = new TextView(context);
            hj1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            vub.X(hj1Var.V, xtb.F6, null);
            hj1Var.V.setGravity(pf6.a0 ? 5 : 3);
            hj1Var.V.setText(pf6.M0(2131751419, null));
            hj1Var.M.addView(hj1Var.V, tye.t(-2, -2, pf6.a0 ? 5 : 3, 24, 10, 24, 20));
        } else if (i3 == 1) {
            ScrollView scrollView = new ScrollView(context);
            hj1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout2 = new LinearLayout(context);
            hj1Var.M = linearLayout2;
            linearLayout2.setOrientation(1);
            scrollView.addView(hj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            zg7 messagesController = hj1Var.getMessagesController();
            long j = hj1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            boolean z7 = M02 != null && (!ne2.T(M02) || ne2.n0(M02));
            hj1Var.K = z7;
            hj1Var.actionBar.setTitle(pf6.M0(z7 ? 2131749146 : 2131752255, null));
            View view = hj1Var.fragmentView;
            int i6 = xtb.a7;
            view.setTag(Integer.valueOf(i6));
            vub.h(i6, null, hj1Var.fragmentView);
            gj5 gj5Var = new gj5(context, 23);
            hj1Var.I = gj5Var;
            gj5Var.setHeight(46);
            gj5 gj5Var2 = hj1Var.I;
            int i7 = xtb.d6;
            vub.h(i7, null, gj5Var2);
            hj1Var.I.setText(pf6.M0(hj1Var.K ? 2131749137 : 2131752233, null));
            hj1Var.M.addView(hj1Var.I);
            LinearLayout linearLayout3 = new LinearLayout(context);
            hj1Var.H = linearLayout3;
            linearLayout3.setOrientation(1);
            vub.h(i7, null, hj1Var.H);
            hj1Var.M.addView(hj1Var.H, tye.o(-1, -2));
            r79 r79Var = new r79(context, false);
            hj1Var.S = r79Var;
            eg0 L0 = xtb.L0(false);
            int i8 = xtb.i6;
            rub M2 = vub.M(i8);
            r79Var.setBackground(L0);
            vub.j(r79Var, L0, null, M2, null);
            Boolean bool = hj1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                hj1Var.c0 = true;
            }
            boolean z8 = hj1Var.K;
            r79 r79Var2 = hj1Var.S;
            if (z8) {
                i = 1;
                r79Var2.b(pf6.M0(2131748381, null), pf6.M0(2131748380, null), false, !hj1Var.c0);
            } else {
                i = 1;
                r79Var2.b(pf6.M0(2131752280, null), pf6.M0(2131752277, null), false, !hj1Var.c0);
            }
            hj1Var.S.setOnClickListener(new bj1(hj1Var, b3));
            if (bool == null || bool.booleanValue()) {
                hj1Var.H.addView(hj1Var.S, tye.o(-1, -2));
            }
            r79 r79Var3 = new r79(context, false);
            hj1Var.T = r79Var3;
            eg0 L02 = xtb.L0(false);
            rub M3 = vub.M(i8);
            r79Var3.setBackground(L02);
            vub.j(r79Var3, L02, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                hj1Var.c0 = false;
            }
            boolean z9 = hj1Var.K;
            r79 r79Var4 = hj1Var.T;
            if (z9) {
                r79Var4.b(pf6.M0(2131748384, null), pf6.M0(2131748383, null), false, hj1Var.c0);
            } else {
                r79Var4.b(pf6.M0(2131752291, null), pf6.M0(2131752290, null), false, hj1Var.c0);
            }
            hj1Var.T.setOnClickListener(new bj1(hj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                hj1Var.H.addView(hj1Var.T, tye.o(-1, -2));
            }
            fia fiaVar = new fia(context, (dn9) null);
            hj1Var.e = fiaVar;
            hj1Var.M.addView(fiaVar, tye.o(-1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            hj1Var.O = linearLayout4;
            linearLayout4.setOrientation(i);
            vub.h(i7, null, hj1Var.O);
            hj1Var.M.addView(hj1Var.O, tye.o(-1, -2));
            gj5 gj5Var3 = new gj5(context);
            hj1Var.X = gj5Var3;
            hj1Var.O.addView(gj5Var3);
            LinearLayout linearLayout5 = new LinearLayout(context);
            hj1Var.P = linearLayout5;
            linearLayout5.setOrientation(0);
            hj1Var.O.addView(hj1Var.P, tye.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
            hj1Var.J = editTextBoldCursor3;
            editTextBoldCursor3.setText(zg7.s1(hj1Var.currentAccount).N2 + "/");
            hj1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor4 = hj1Var.J;
            int i9 = xtb.H6;
            vub.D(editTextBoldCursor4, i9, null);
            EditTextBoldCursor editTextBoldCursor5 = hj1Var.J;
            int i10 = xtb.G6;
            vub.X(editTextBoldCursor5, i10, null);
            hj1Var.J.setMaxLines(1);
            hj1Var.J.setLines(1);
            hj1Var.J.setEnabled(false);
            hj1Var.J.setBackgroundDrawable(null);
            hj1Var.J.setPadding(0, 0, 0, 0);
            hj1Var.J.setSingleLine(true);
            hj1Var.J.setInputType(163840);
            hj1Var.J.setImeOptions(6);
            hj1Var.P.addView(hj1Var.J, tye.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
            hj1Var.y = editTextBoldCursor6;
            editTextBoldCursor6.setTextSize(1, 18.0f);
            vub.D(hj1Var.y, i9, null);
            vub.X(hj1Var.y, i10, null);
            hj1Var.y.setMaxLines(1);
            hj1Var.y.setLines(1);
            hj1Var.y.setBackgroundDrawable(null);
            hj1Var.y.setPadding(0, 0, 0, 0);
            hj1Var.y.setSingleLine(true);
            hj1Var.y.setInputType(163872);
            hj1Var.y.setImeOptions(6);
            hj1Var.y.setHint(pf6.M0(2131752223, null));
            vub.v(hj1Var.y, i10, null);
            hj1Var.y.setCursorSize(ol.M(20.0f));
            hj1Var.y.setCursorWidth(1.5f);
            hj1Var.P.addView(hj1Var.y, tye.o(-1, 36));
            hj1Var.y.addTextChangedListener(new b7(hj1Var, (byte) 6));
            LinearLayout linearLayout6 = new LinearLayout(context);
            hj1Var.Q = linearLayout6;
            linearLayout6.setOrientation(1);
            hj1Var.O.addView(hj1Var.Q, tye.o(-1, -2));
            g96 g96Var = new g96(context, hj1Var, null, true, ne2.T(hj1Var.getMessagesController().M0(Long.valueOf(j))));
            hj1Var.R = g96Var;
            g96Var.b(true);
            hj1Var.R.d(0, null, false);
            hj1Var.Q.addView(hj1Var.R);
            uf1 uf1Var = new uf1((byte) 1, context, (Object) hj1Var);
            hj1Var.W = uf1Var;
            vub.G(uf1Var, xtb.J6, null);
            vub.C(hj1Var.W, xtb.K6, null);
            hj1Var.W.setTextSize(1, 15.0f);
            hj1Var.W.setGravity(pf6.a0 ? 5 : 3);
            hj1Var.W.setVisibility(8);
            hj1Var.W.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
            hj1Var.O.addView(hj1Var.W, tye.t(-2, -2, pf6.a0 ? 5 : 3, 18, 3, 18, 7));
            grb grbVar = new grb(context);
            hj1Var.U = grbVar;
            int i11 = xtb.b7;
            vub.Z(grbVar, context, R.drawable.greydivider_bottom, i11);
            hj1Var.M.addView(hj1Var.U, tye.o(-1, -2));
            ue6 ue6Var = new ue6(context);
            hj1Var.i0 = ue6Var;
            hj1Var.M.addView(ue6Var, tye.o(-1, -2));
            LinearLayout linearLayout7 = new LinearLayout(context);
            hj1Var.N = linearLayout7;
            vub.h(i7, null, linearLayout7);
            hj1Var.N.setOrientation(1);
            hj1Var.M.addView(hj1Var.N, tye.o(-1, -2));
            grb grbVar2 = new grb(context);
            hj1Var.g0 = grbVar2;
            vub.Z(grbVar2, context, R.drawable.greydivider_bottom, i11);
            hj1Var.M.addView(hj1Var.g0, tye.o(-1, -2));
            hj1Var.n0();
        }
        return hj1Var.fragmentView;
    }

    @Override // sr5
    public final boolean d() {
        return true;
    }

    public final void d0() {
        int w0 = xtb.w0(null, xtb.U7, false) + ((xtb.w0(null, xtb.T7, false) + ((xtb.w0(null, xtb.S7, false) + ((xtb.w0(null, xtb.R7, false) + ((xtb.w0(null, xtb.Q7, false) + ((xtb.w0(null, xtb.P7, false) + ((xtb.w0(null, xtb.O7, false) + (xtb.w0(null, xtb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (w0 != this.z0) {
            this.z0 = w0;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof kb) {
                        kb kbVar = (kb) childAt;
                        kbVar.d.p(kbVar.f);
                        kbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.S) {
            pd pdVar = this.w0;
            if (pdVar != null) {
                try {
                    pdVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            m0(false);
            this.t0 = false;
            return;
        }
        if (i == es7.R) {
            pd pdVar2 = this.w0;
            if (pdVar2 != null) {
                try {
                    pdVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    ve4.g(e2, true);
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
                zg7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            hj1 hj1Var = new hj1(bundle);
            hj1Var.v0 = this.v0;
            presentFragment(hj1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        tr5 tr5Var = this.x;
        if (tr5Var == null || !tr5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        tr5 tr5Var = this.x;
        return (tr5Var == null || dialog != tr5Var.c) && super.dismissDialogOnPause(dialog);
    }

    public final void e0(String str) {
        if (str == null || str.length() <= 0) {
            this.W.setVisibility(8);
        } else {
            this.W.setVisibility(0);
        }
        x31 x31Var = this.a0;
        if (x31Var != null) {
            ol.r(x31Var);
            this.a0 = null;
            this.Z = null;
            if (this.Y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Y, true);
            }
        }
        this.b0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.W.setText(pf6.M0(2131748652, null));
                uf1 uf1Var = this.W;
                int i = xtb.p7;
                uf1Var.setTag(Integer.valueOf(i));
                vub.X(this.W, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.W.setText(pf6.M0(2131748648, null));
                    uf1 uf1Var2 = this.W;
                    int i3 = xtb.p7;
                    uf1Var2.setTag(Integer.valueOf(i3));
                    vub.X(this.W, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.W.setText(pf6.M0(2131748652, null));
                    uf1 uf1Var3 = this.W;
                    int i4 = xtb.p7;
                    uf1Var3.setTag(Integer.valueOf(i4));
                    vub.X(this.W, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.W.setText(pf6.M0(2131748650, null));
            uf1 uf1Var4 = this.W;
            int i5 = xtb.p7;
            uf1Var4.setTag(Integer.valueOf(i5));
            vub.X(this.W, i5, null);
            return;
        }
        int length = str.length();
        uf1 uf1Var5 = this.W;
        if (length > 32) {
            uf1Var5.setText(pf6.M0(2131748651, null));
            uf1 uf1Var6 = this.W;
            int i6 = xtb.p7;
            uf1Var6.setTag(Integer.valueOf(i6));
            vub.X(this.W, i6, null);
            return;
        }
        uf1Var5.setText(pf6.M0(2131748665, null));
        uf1 uf1Var7 = this.W;
        int i7 = xtb.F6;
        uf1Var7.setTag(Integer.valueOf(i7));
        vub.X(this.W, i7, null);
        this.Z = str;
        x31 x31Var2 = new x31(this, str, (byte) 27);
        this.a0 = x31Var2;
        ol.e3(x31Var2, 300L);
    }

    public final /* synthetic */ void f0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = zg7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new co0((Object) this, (Object) str, (Object) tL_channels_checkUsername, (byte) 14), 2);
    }

    public final /* synthetic */ void g0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = zg7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new aj1(this, (byte) 2), 64);
    }

    @Override // sr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // sr5
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        nw3 nw3Var = this.d;
        int i = xtb.k6;
        arrayList.add(new xub(nw3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        nw3 nw3Var2 = this.d;
        int i2 = xtb.l6;
        arrayList.add(new xub(nw3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = xtb.i6;
        arrayList.add(new xub(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.i0, 0, new Class[]{ue6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wub) null, xtb.h6));
        arrayList.add(new xub(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i3));
        return arrayList;
    }

    public final void h0(View view) {
        TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = pf6.M0(R.string.AppName, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            pdVar.U = ol.T2(pf6.a0("RevokeLinkAlert", null, 2131745736, zg7.s1(i).N2 + "/" + ne2.K(currentChannel, false), currentChannel.title));
        } else {
            pdVar.U = ol.T2(pf6.a0("RevokeLinkAlertChannel", null, 2131745735, zg7.s1(i).N2 + "/" + ne2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.j(pf6.M0(2131745738, null), new f11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(pdVar);
    }

    public final /* synthetic */ void i0(pd pdVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        m0(false);
        pdVar.dismiss();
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
            ej1 ej1Var = this.n;
            if (z) {
                ej1Var.setAlpha(1.0f);
                this.n.setVisibility(4);
                this.s.setAlpha(1.0f);
                this.s.setVisibility(0);
                return;
            }
            ej1Var.setAlpha(1.0f);
            this.n.setVisibility(0);
            this.s.setAlpha(0.0f);
            this.s.setVisibility(4);
            return;
        }
        this.r = new AnimatorSet();
        if (z) {
            this.s.setVisibility(0);
            AnimatorSet animatorSet2 = this.r;
            ej1 ej1Var2 = this.n;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ej1Var2, (Property<ej1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<fj1, Float>) property, 1.0f));
        } else {
            if (this.n.getVisibility() != 0) {
                this.n.setAlpha(0.0f);
            }
            this.n.setVisibility(0);
            AnimatorSet animatorSet3 = this.r;
            ej1 ej1Var3 = this.n;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ej1Var3, (Property<ej1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<fj1, Float>) property2, 0.0f));
        }
        this.r.setDuration(180L);
        this.r.addListener(new y7((byte) 13, (Object) this, z));
        this.r.start();
    }

    public final void k0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = pf6.M0(2131744475, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131744476, null);
        alertDialog$Builder.j(pf6.M0(2131742851, null), null);
        alertDialog$Builder.g(pf6.M0(2131744484, null), new re1((Object) this, (byte) 2));
        this.w0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        j86 j86Var = new j86(2, this.currentAccount, null, getParentActivity(), this);
        j86Var.m2 = true;
        j86Var.y2 = new yi1(this, (byte) 1);
        showDialog(j86Var);
    }

    public final void m0(boolean z) {
        if (!z) {
            ol.r(this.x0);
        }
        if (this.b != null) {
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b.c, z ? 1.0f : 0.0f);
            this.y0 = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 27));
            this.y0.setDuration((long) (Math.abs(this.b.c - (z ? 1.0f : 0.0f)) * 200.0f));
            this.y0.setInterpolator(j63.f);
            this.y0.start();
        }
    }

    public final void n0() {
        if (this.e == null) {
            return;
        }
        int i = 8;
        if (this.c0 || this.l0) {
            grb grbVar = this.U;
            int i2 = xtb.B6;
            grbVar.setTag(Integer.valueOf(i2));
            vub.X(this.U.getTextView(), i2, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            grb grbVar2 = this.U;
            vub.Z(grbVar2, grbVar2.getContext(), R.drawable.greydivider_bottom, xtb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            grb grbVar3 = this.U;
            boolean z2 = this.c0;
            if (z) {
                grbVar3.setText(pf6.M0(z2 ? 2131748382 : 2131748379, null));
                this.X.setText(this.c0 ? pf6.M0(2131752367, null) : pf6.M0(2131752349, null));
            } else {
                grbVar3.setText(pf6.M0(z2 ? 2131752289 : 2131752224, null));
                this.X.setText(this.c0 ? pf6.M0(2131752367, null) : pf6.M0(2131752349, null));
            }
            this.P.setVisibility(this.c0 ? 8 : 0);
            this.Q.setVisibility(this.c0 ? 0 : 8);
            this.O.setPadding(0, 0, 0, this.c0 ? 0 : ol.M(7.0f));
            g96 g96Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            g96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            uf1 uf1Var = this.W;
            if (!this.c0 && uf1Var.length() != 0) {
                i = 0;
            }
            uf1Var.setVisibility(i);
        } else {
            this.U.setText(pf6.M0(2131752506, null));
            grb grbVar4 = this.U;
            int i3 = xtb.p7;
            grbVar4.setTag(Integer.valueOf(i3));
            vub.X(this.U.getTextView(), i3, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                grb grbVar5 = this.U;
                vub.Z(grbVar5, grbVar5.getContext(), R.drawable.greydivider_bottom, xtb.b7);
                this.g0.setVisibility(8);
            } else {
                grb grbVar6 = this.U;
                vub.Z(grbVar6, grbVar6.getContext(), R.drawable.greydivider, xtb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        ol.u1(this.y);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        tr5 tr5Var = this.x;
        if (tr5Var != null) {
            tr5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nw3 nw3Var = this.d;
        if (nw3Var == null || !nw3Var.e) {
            return true;
        }
        if (!z) {
            return false;
        }
        nw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.R);
        es7.f(this.currentAccount).b(this, es7.S);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            zg7 messagesController = getMessagesController();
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new aj1(this, (byte) 3));
            }
        }
        tr5 tr5Var = this.x;
        if (tr5Var != null) {
            tr5Var.a = this;
            tr5Var.b = this;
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
        es7.f(this.currentAccount).n(this, es7.R);
        es7.f(this.currentAccount).n(this, es7.S);
        tr5 tr5Var = this.x;
        if (tr5Var != null) {
            tr5Var.c();
        }
        ol.z2(getParentActivity(), this.classGuid);
        nw3 nw3Var = this.d;
        if (nw3Var != null) {
            nw3Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nw3 nw3Var = this.d;
        if (nw3Var != null) {
            nw3Var.u();
        }
        tr5 tr5Var = this.x;
        if (tr5Var != null) {
            tr5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        tr5 tr5Var = this.x;
        if (tr5Var != null) {
            tr5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nw3 nw3Var = this.d;
        if (nw3Var != null) {
            nw3Var.v();
        }
        ol.W2(getParentActivity(), this.classGuid);
        tr5 tr5Var = this.x;
        if (tr5Var != null) {
            tr5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            sj2 sj2Var = this.c;
            if (sj2Var != null) {
                sj2Var.b(xtb.w0(null, xtb.v8, false));
            }
            ue6 ue6Var = this.i0;
            if (ue6Var == null || ue6Var.getChildCount() <= 0 || !(this.i0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(xtb.w0(null, xtb.h6, false));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.j0 == 1) {
            return;
        }
        this.d.requestFocus();
        nw3 nw3Var = this.d;
        gw3 gw3Var = nw3Var.a;
        gw3Var.requestFocus();
        mw3 mw3Var = nw3Var.Q;
        if (mw3Var != null) {
            ((w22) ((sfd) mw3Var).a).v(gw3Var);
        } else {
            ol.F3(gw3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            tr5 tr5Var = this.x;
            if (tr5Var != null) {
                tr5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                nw3 nw3Var = this.d;
                if (nw3Var != null) {
                    nw3Var.setText(string);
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
            tr5 tr5Var = this.x;
            if (tr5Var != null && (str = tr5Var.f) != null) {
                bundle.putString("path", str);
            }
            nw3 nw3Var = this.d;
            if (nw3Var != null) {
                String obj = nw3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override // sr5
    public final boolean x() {
        return false;
    }

    @Override // sr5
    public final void U() {
    }
}
