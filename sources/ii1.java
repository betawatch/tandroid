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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ii1 extends e implements hq7, bq5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public oh5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public p59 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public p76 R;
    public v59 S;
    public v59 T;
    public fpb U;
    public TextView V;
    public ve1 W;
    public oh5 X;
    public int Y;
    public String Z;
    public r7 a;
    public a31 a0;
    public p43 b;
    public boolean b0;
    public mi2 c;
    public boolean c0;
    public vu3 d;
    public boolean d0;
    public kga e;
    public TLRPC.TL_chatInviteExported e0;
    public mb0 f;
    public boolean f0;
    public fpb g0;
    public b81 h;
    public final ArrayList h0;
    public cd6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public fi1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public gi1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public ggc v0;
    public final rb0 w;
    public id w0;
    public final cq5 x;
    public final zh1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public ii1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        byte b = 1;
        this.l0 = true;
        byte b2 = 0;
        this.x0 = new zh1(this, b2);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new rb0((trb) null);
            this.x = new cq5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new bi1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                m0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new bi1(this, b2));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override // bq5
    public final void G(float f) {
        gi1 gi1Var = this.s;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(f);
    }

    @Override // bq5
    public final void N(boolean z, boolean z2) {
        gi1 gi1Var = this.s;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(0.0f);
    }

    @Override // bq5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hl.d3(new ai1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.h7));
        hashSet.add(Integer.valueOf(xrb.g7));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void c0() {
        int w0 = xrb.w0(null, xrb.U7, false) + ((xrb.w0(null, xrb.T7, false) + ((xrb.w0(null, xrb.S7, false) + ((xrb.w0(null, xrb.R7, false) + ((xrb.w0(null, xrb.Q7, false) + ((xrb.w0(null, xrb.P7, false) + ((xrb.w0(null, xrb.O7, false) + (xrb.w0(null, xrb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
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

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final ii1 ii1Var = this;
        vu3 vu3Var = ii1Var.d;
        if (vu3Var != null) {
            vu3Var.o();
        }
        ii1Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        ii1Var.actionBar.setAllowOverlayTitle(true);
        ii1Var.actionBar.setActionBarMenuOnItemClick(new r8(ii1Var, (byte) 22));
        r6 t = ii1Var.actionBar.t();
        Drawable e = b00.e(context, R.drawable.ic_ab_done);
        int i2 = xrb.v8;
        final byte b2 = 0;
        int w0 = xrb.w0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(w0, mode));
        mi2 mi2Var = new mi2(xrb.w0(null, i2, false));
        ii1Var.c = mi2Var;
        p43 p43Var = new p43(e, mi2Var);
        ii1Var.b = p43Var;
        int M = hl.M(56.0f);
        String M0 = xd6.M0(2131751311, null);
        boolean z = t.c;
        a aVar = t.b;
        r7 c = t.c(1, 0, null, z ? aVar.r0 : aVar.q0, p43Var, M, M0, null);
        ii1Var.a = c;
        vsb.x(c, e, i2, null, mode);
        byte b3 = 2;
        int i3 = ii1Var.j0;
        if (i3 == 0) {
            ii1Var.actionBar.setTitle(xd6.M0(2131748032, null));
            jy0 jy0Var = new jy0(ii1Var, context, b);
            jy0Var.setOnTouchListener(new p8((byte) 26));
            ii1Var.fragmentView = jy0Var;
            int i4 = xrb.d6;
            jy0Var.setTag(Integer.valueOf(i4));
            vsb.h(i4, null, ii1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            ii1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            jy0Var.addView(ii1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            ii1Var.M.addView(frameLayout, rwe.o(-1, -2));
            mb0 mb0Var = new mb0(b3, context, ii1Var);
            ii1Var.f = mb0Var;
            mb0Var.setRoundRadius(hl.M(32.0f));
            rb0 rb0Var = ii1Var.w;
            rb0Var.j(5L, null, null, null);
            ii1Var.f.setImageDrawable(rb0Var);
            mb0 mb0Var2 = ii1Var.f;
            boolean z2 = xd6.a0;
            frameLayout.addView(mb0Var2, rwe.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            b81 b81Var = new b81(ii1Var, context, paint, b);
            ii1Var.h = b81Var;
            b81Var.setContentDescription(xd6.M0(2131752169, null));
            b81 b81Var2 = ii1Var.h;
            boolean z3 = xd6.a0;
            frameLayout.addView(b81Var2, rwe.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 12.0f));
            ii1Var.h.setOnClickListener(new ci1(ii1Var, b));
            ii1Var.L = new p59(R.raw.camera, hl.M(60.0f), hl.M(60.0f), false, null);
            fi1 fi1Var = new fi1(b2, context, ii1Var);
            ii1Var.n = fi1Var;
            fi1Var.setScaleType(ImageView.ScaleType.CENTER);
            ii1Var.n.setAnimation(ii1Var.L);
            ii1Var.n.setEnabled(false);
            ii1Var.n.setClickable(false);
            ii1Var.n.setPadding(hl.M(0.0f), 0, 0, hl.M(1.0f));
            fi1 fi1Var2 = ii1Var.n;
            boolean z4 = xd6.a0;
            frameLayout.addView(fi1Var2, rwe.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 15.0f, 12.0f, z4 ? 15.0f : 0.0f, 12.0f));
            gi1 gi1Var = new gi1(ii1Var, context, b2);
            ii1Var.s = gi1Var;
            gi1Var.setSize(hl.M(30.0f));
            ii1Var.s.setProgressColor(-1);
            ii1Var.s.setNoProgress(false);
            gi1 gi1Var2 = ii1Var.s;
            boolean z5 = xd6.a0;
            frameLayout.addView(gi1Var2, rwe.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 12.0f));
            ii1Var.i0(false, false);
            vu3 vu3Var2 = new vu3(context, jy0Var, ii1Var, 0, false, null);
            ii1Var = ii1Var;
            ii1Var.d = vu3Var2;
            vu3Var2.setHint(xd6.M0(2131751081, null));
            String str = ii1Var.G;
            if (str != null) {
                ii1Var.d.setText(str);
                ii1Var.G = null;
            }
            ii1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ii1Var.d.getEditText().setSingleLine(true);
            ii1Var.d.getEditText().setImeOptions(5);
            ii1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ii1Var) { // from class: di1
                public final /* synthetic */ ii1 b;

                {
                    this.b = ii1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b4 = b2;
                    ii1 ii1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i5 == 5 && !TextUtils.isEmpty(ii1Var2.d.getEditText().getText())) {
                                ii1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i5 == 6 && (r7Var = ii1Var2.a) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            vu3 vu3Var3 = ii1Var.d;
            boolean z6 = xd6.a0;
            frameLayout.addView(vu3Var3, rwe.d(-1, -2.0f, 16, z6 ? 5.0f : 96.0f, 0.0f, z6 ? 96.0f : 5.0f, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ii1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            vsb.D(ii1Var.y, xrb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = ii1Var.y;
            int i5 = xrb.G6;
            vsb.X(editTextBoldCursor2, i5, null);
            ii1Var.y.setBackgroundDrawable(null);
            vsb.F(ii1Var.y, xrb.k6, xrb.l6, xrb.p7, ii1Var.getResourceProvider());
            ii1Var.y.setPadding(0, 0, 0, hl.M(6.0f));
            ii1Var.y.setGravity(xd6.a0 ? 5 : 3);
            ii1Var.y.setInputType(180225);
            ii1Var.y.setImeOptions(6);
            ii1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(lq7.E1)});
            ii1Var.y.setHint(xd6.M0(2131751416, null));
            vsb.v(ii1Var.y, i5, null);
            ii1Var.y.setCursorSize(hl.M(20.0f));
            ii1Var.y.setCursorWidth(1.5f);
            ii1Var.M.addView(ii1Var.y, rwe.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            ii1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(ii1Var) { // from class: di1
                public final /* synthetic */ ii1 b;

                {
                    this.b = ii1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i52, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b4 = b;
                    ii1 ii1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i52 == 5 && !TextUtils.isEmpty(ii1Var2.d.getEditText().getText())) {
                                ii1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i52 == 6 && (r7Var = ii1Var2.a) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            ii1Var.y.addTextChangedListener(new hi1(b2));
            TextView textView = new TextView(context);
            ii1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            vsb.X(ii1Var.V, xrb.F6, null);
            ii1Var.V.setGravity(xd6.a0 ? 5 : 3);
            ii1Var.V.setText(xd6.M0(2131751419, null));
            ii1Var.M.addView(ii1Var.V, rwe.t(-2, -2, xd6.a0 ? 5 : 3, 24, 10, 24, 20));
        } else if (i3 == 1) {
            ScrollView scrollView = new ScrollView(context);
            ii1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout2 = new LinearLayout(context);
            ii1Var.M = linearLayout2;
            linearLayout2.setOrientation(1);
            scrollView.addView(ii1Var.M, new FrameLayout.LayoutParams(-1, -2));
            ef7 messagesController = ii1Var.getMessagesController();
            long j = ii1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            boolean z7 = M02 != null && (!gd2.T(M02) || gd2.n0(M02));
            ii1Var.K = z7;
            ii1Var.actionBar.setTitle(xd6.M0(z7 ? 2131749146 : 2131752255, null));
            View view = ii1Var.fragmentView;
            int i6 = xrb.a7;
            view.setTag(Integer.valueOf(i6));
            vsb.h(i6, null, ii1Var.fragmentView);
            oh5 oh5Var = new oh5(context, 23);
            ii1Var.I = oh5Var;
            oh5Var.setHeight(46);
            oh5 oh5Var2 = ii1Var.I;
            int i7 = xrb.d6;
            vsb.h(i7, null, oh5Var2);
            ii1Var.I.setText(xd6.M0(ii1Var.K ? 2131749137 : 2131752233, null));
            ii1Var.M.addView(ii1Var.I);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ii1Var.H = linearLayout3;
            linearLayout3.setOrientation(1);
            vsb.h(i7, null, ii1Var.H);
            ii1Var.M.addView(ii1Var.H, rwe.o(-1, -2));
            v59 v59Var = new v59(context, false);
            ii1Var.S = v59Var;
            hf0 L0 = xrb.L0(false);
            int i8 = xrb.i6;
            rsb M2 = vsb.M(i8);
            v59Var.setBackground(L0);
            vsb.j(v59Var, L0, null, M2, null);
            Boolean bool = ii1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                ii1Var.c0 = true;
            }
            boolean z8 = ii1Var.K;
            v59 v59Var2 = ii1Var.S;
            if (z8) {
                i = 1;
                v59Var2.b(xd6.M0(2131748384, null), xd6.M0(2131748383, null), false, !ii1Var.c0);
            } else {
                i = 1;
                v59Var2.b(xd6.M0(2131752280, null), xd6.M0(2131752277, null), false, !ii1Var.c0);
            }
            ii1Var.S.setOnClickListener(new ci1(ii1Var, b3));
            if (bool == null || bool.booleanValue()) {
                ii1Var.H.addView(ii1Var.S, rwe.o(-1, -2));
            }
            v59 v59Var3 = new v59(context, false);
            ii1Var.T = v59Var3;
            hf0 L02 = xrb.L0(false);
            rsb M3 = vsb.M(i8);
            v59Var3.setBackground(L02);
            vsb.j(v59Var3, L02, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                ii1Var.c0 = false;
            }
            boolean z9 = ii1Var.K;
            v59 v59Var4 = ii1Var.T;
            if (z9) {
                v59Var4.b(xd6.M0(2131748387, null), xd6.M0(2131748386, null), false, ii1Var.c0);
            } else {
                v59Var4.b(xd6.M0(2131752291, null), xd6.M0(2131752290, null), false, ii1Var.c0);
            }
            ii1Var.T.setOnClickListener(new ci1(ii1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ii1Var.H.addView(ii1Var.T, rwe.o(-1, -2));
            }
            kga kgaVar = new kga(context, (jl9) null);
            ii1Var.e = kgaVar;
            ii1Var.M.addView(kgaVar, rwe.o(-1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            ii1Var.O = linearLayout4;
            linearLayout4.setOrientation(i);
            vsb.h(i7, null, ii1Var.O);
            ii1Var.M.addView(ii1Var.O, rwe.o(-1, -2));
            oh5 oh5Var3 = new oh5(context);
            ii1Var.X = oh5Var3;
            ii1Var.O.addView(oh5Var3);
            LinearLayout linearLayout5 = new LinearLayout(context);
            ii1Var.P = linearLayout5;
            linearLayout5.setOrientation(0);
            ii1Var.O.addView(ii1Var.P, rwe.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
            ii1Var.J = editTextBoldCursor3;
            editTextBoldCursor3.setText(ef7.s1(ii1Var.currentAccount).N2 + "/");
            ii1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor4 = ii1Var.J;
            int i9 = xrb.H6;
            vsb.D(editTextBoldCursor4, i9, null);
            EditTextBoldCursor editTextBoldCursor5 = ii1Var.J;
            int i10 = xrb.G6;
            vsb.X(editTextBoldCursor5, i10, null);
            ii1Var.J.setMaxLines(1);
            ii1Var.J.setLines(1);
            ii1Var.J.setEnabled(false);
            ii1Var.J.setBackgroundDrawable(null);
            ii1Var.J.setPadding(0, 0, 0, 0);
            ii1Var.J.setSingleLine(true);
            ii1Var.J.setInputType(163840);
            ii1Var.J.setImeOptions(6);
            ii1Var.P.addView(ii1Var.J, rwe.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
            ii1Var.y = editTextBoldCursor6;
            editTextBoldCursor6.setTextSize(1, 18.0f);
            vsb.D(ii1Var.y, i9, null);
            vsb.X(ii1Var.y, i10, null);
            ii1Var.y.setMaxLines(1);
            ii1Var.y.setLines(1);
            ii1Var.y.setBackgroundDrawable(null);
            ii1Var.y.setPadding(0, 0, 0, 0);
            ii1Var.y.setSingleLine(true);
            ii1Var.y.setInputType(163872);
            ii1Var.y.setImeOptions(6);
            ii1Var.y.setHint(xd6.M0(2131752223, null));
            vsb.v(ii1Var.y, i10, null);
            ii1Var.y.setCursorSize(hl.M(20.0f));
            ii1Var.y.setCursorWidth(1.5f);
            ii1Var.P.addView(ii1Var.y, rwe.o(-1, 36));
            ii1Var.y.addTextChangedListener(new b7(ii1Var, (byte) 6));
            LinearLayout linearLayout6 = new LinearLayout(context);
            ii1Var.Q = linearLayout6;
            linearLayout6.setOrientation(1);
            ii1Var.O.addView(ii1Var.Q, rwe.o(-1, -2));
            p76 p76Var = new p76(context, ii1Var, null, true, gd2.T(ii1Var.getMessagesController().M0(Long.valueOf(j))));
            ii1Var.R = p76Var;
            p76Var.b(true);
            ii1Var.R.d(0, null, false);
            ii1Var.Q.addView(ii1Var.R);
            ve1 ve1Var = new ve1((byte) 1, context, (Object) ii1Var);
            ii1Var.W = ve1Var;
            vsb.G(ve1Var, xrb.J6, null);
            vsb.C(ii1Var.W, xrb.K6, null);
            ii1Var.W.setTextSize(1, 15.0f);
            ii1Var.W.setGravity(xd6.a0 ? 5 : 3);
            ii1Var.W.setVisibility(8);
            ii1Var.W.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
            ii1Var.O.addView(ii1Var.W, rwe.t(-2, -2, xd6.a0 ? 5 : 3, 18, 3, 18, 7));
            fpb fpbVar = new fpb(context);
            ii1Var.U = fpbVar;
            int i11 = xrb.b7;
            vsb.Z(fpbVar, context, R.drawable.greydivider_bottom, i11);
            ii1Var.M.addView(ii1Var.U, rwe.o(-1, -2));
            cd6 cd6Var = new cd6(context);
            ii1Var.i0 = cd6Var;
            ii1Var.M.addView(cd6Var, rwe.o(-1, -2));
            LinearLayout linearLayout7 = new LinearLayout(context);
            ii1Var.N = linearLayout7;
            vsb.h(i7, null, linearLayout7);
            ii1Var.N.setOrientation(1);
            ii1Var.M.addView(ii1Var.N, rwe.o(-1, -2));
            fpb fpbVar2 = new fpb(context);
            ii1Var.g0 = fpbVar2;
            vsb.Z(fpbVar2, context, R.drawable.greydivider_bottom, i11);
            ii1Var.M.addView(ii1Var.g0, rwe.o(-1, -2));
            ii1Var.m0();
        }
        return ii1Var.fragmentView;
    }

    public final void d0(String str) {
        if (str == null || str.length() <= 0) {
            this.W.setVisibility(8);
        } else {
            this.W.setVisibility(0);
        }
        a31 a31Var = this.a0;
        if (a31Var != null) {
            hl.r(a31Var);
            this.a0 = null;
            this.Z = null;
            if (this.Y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Y, true);
            }
        }
        this.b0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.W.setText(xd6.M0(2131748655, null));
                ve1 ve1Var = this.W;
                int i = xrb.p7;
                ve1Var.setTag(Integer.valueOf(i));
                vsb.X(this.W, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.W.setText(xd6.M0(2131748651, null));
                    ve1 ve1Var2 = this.W;
                    int i3 = xrb.p7;
                    ve1Var2.setTag(Integer.valueOf(i3));
                    vsb.X(this.W, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.W.setText(xd6.M0(2131748655, null));
                    ve1 ve1Var3 = this.W;
                    int i4 = xrb.p7;
                    ve1Var3.setTag(Integer.valueOf(i4));
                    vsb.X(this.W, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.W.setText(xd6.M0(2131748653, null));
            ve1 ve1Var4 = this.W;
            int i5 = xrb.p7;
            ve1Var4.setTag(Integer.valueOf(i5));
            vsb.X(this.W, i5, null);
            return;
        }
        int length = str.length();
        ve1 ve1Var5 = this.W;
        if (length > 32) {
            ve1Var5.setText(xd6.M0(2131748654, null));
            ve1 ve1Var6 = this.W;
            int i6 = xrb.p7;
            ve1Var6.setTag(Integer.valueOf(i6));
            vsb.X(this.W, i6, null);
            return;
        }
        ve1Var5.setText(xd6.M0(2131748668, null));
        ve1 ve1Var7 = this.W;
        int i7 = xrb.F6;
        ve1Var7.setTag(Integer.valueOf(i7));
        vsb.X(this.W, i7, null);
        this.Z = str;
        a31 a31Var2 = new a31(this, str, (byte) 27);
        this.a0 = a31Var2;
        hl.e3(a31Var2, 300L);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.S) {
            id idVar = this.w0;
            if (idVar != null) {
                try {
                    idVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
            l0(false);
            this.t0 = false;
            return;
        }
        if (i == lq7.R) {
            id idVar2 = this.w0;
            if (idVar2 != null) {
                try {
                    idVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    ed4.g(e2, true);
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
                ef7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            ii1 ii1Var = new ii1(bundle);
            ii1Var.v0 = this.v0;
            presentFragment(ii1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        cq5 cq5Var = this.x;
        if (cq5Var == null || !cq5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        cq5 cq5Var = this.x;
        return (cq5Var == null || dialog != cq5Var.c) && super.dismissDialogOnPause(dialog);
    }

    public final /* synthetic */ void e0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = ef7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new fn0((Object) this, (Object) str, (Object) tL_channels_checkUsername, (byte) 14), 2);
    }

    @Override // bq5
    public final boolean f() {
        return true;
    }

    public final /* synthetic */ void f0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = ef7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new bi1(this, (byte) 2), 64);
    }

    public final void g0(View view) {
        TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(R.string.AppName, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            idVar.U = hl.T2(xd6.a0("RevokeLinkAlert", null, 2131745741, ef7.s1(i).N2 + "/" + gd2.K(currentChannel, false), currentChannel.title));
        } else {
            idVar.U = hl.T2(xd6.a0("RevokeLinkAlertChannel", null, 2131745740, ef7.s1(i).N2 + "/" + gd2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131745743, null), new i01((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(idVar);
    }

    @Override // bq5
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override // bq5
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        vu3 vu3Var = this.d;
        int i = xrb.k6;
        arrayList.add(new xsb(vu3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        vu3 vu3Var2 = this.d;
        int i2 = xrb.l6;
        arrayList.add(new xsb(vu3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = xrb.i6;
        arrayList.add(new xsb(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.i0, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        return arrayList;
    }

    public final /* synthetic */ void h0(id idVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        l0(false);
        idVar.dismiss();
    }

    public final void i0(boolean z, boolean z2) {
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
            fi1 fi1Var = this.n;
            if (z) {
                fi1Var.setAlpha(1.0f);
                this.n.setVisibility(4);
                this.s.setAlpha(1.0f);
                this.s.setVisibility(0);
                return;
            }
            fi1Var.setAlpha(1.0f);
            this.n.setVisibility(0);
            this.s.setAlpha(0.0f);
            this.s.setVisibility(4);
            return;
        }
        this.r = new AnimatorSet();
        if (z) {
            this.s.setVisibility(0);
            AnimatorSet animatorSet2 = this.r;
            fi1 fi1Var2 = this.n;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fi1Var2, (Property<fi1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<gi1, Float>) property, 1.0f));
        } else {
            if (this.n.getVisibility() != 0) {
                this.n.setAlpha(0.0f);
            }
            this.n.setVisibility(0);
            AnimatorSet animatorSet3 = this.r;
            fi1 fi1Var3 = this.n;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(fi1Var3, (Property<fi1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<gi1, Float>) property2, 0.0f));
        }
        this.r.setDuration(180L);
        this.r.addListener(new y7((byte) 13, (Object) this, z));
        this.r.start();
    }

    public final void j0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(2131744481, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131744482, null);
        alertDialog$Builder.j(xd6.M0(2131742857, null), null);
        alertDialog$Builder.g(xd6.M0(2131744490, null), new ce1((Object) this, (byte) 1));
        this.w0 = alertDialog$Builder.o();
    }

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        s66 s66Var = new s66(2, this.currentAccount, null, getParentActivity(), this);
        s66Var.q2 = true;
        s66Var.C2 = new zh1(this, (byte) 1);
        showDialog(s66Var);
    }

    public final void l0(boolean z) {
        if (!z) {
            hl.r(this.x0);
        }
        if (this.b != null) {
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b.c, z ? 1.0f : 0.0f);
            this.y0 = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 26));
            this.y0.setDuration((long) (Math.abs(this.b.c - (z ? 1.0f : 0.0f)) * 200.0f));
            this.y0.setInterpolator(v43.f);
            this.y0.start();
        }
    }

    public final void m0() {
        if (this.e == null) {
            return;
        }
        int i = 8;
        if (this.c0 || this.l0) {
            fpb fpbVar = this.U;
            int i2 = xrb.B6;
            fpbVar.setTag(Integer.valueOf(i2));
            vsb.X(this.U.getTextView(), i2, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            fpb fpbVar2 = this.U;
            vsb.Z(fpbVar2, fpbVar2.getContext(), R.drawable.greydivider_bottom, xrb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            fpb fpbVar3 = this.U;
            boolean z2 = this.c0;
            if (z) {
                fpbVar3.setText(xd6.M0(z2 ? 2131748385 : 2131748382, null));
                this.X.setText(this.c0 ? xd6.M0(2131752367, null) : xd6.M0(2131752349, null));
            } else {
                fpbVar3.setText(xd6.M0(z2 ? 2131752289 : 2131752224, null));
                this.X.setText(this.c0 ? xd6.M0(2131752367, null) : xd6.M0(2131752349, null));
            }
            this.P.setVisibility(this.c0 ? 8 : 0);
            this.Q.setVisibility(this.c0 ? 0 : 8);
            this.O.setPadding(0, 0, 0, this.c0 ? 0 : hl.M(7.0f));
            p76 p76Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            p76Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            ve1 ve1Var = this.W;
            if (!this.c0 && ve1Var.length() != 0) {
                i = 0;
            }
            ve1Var.setVisibility(i);
        } else {
            this.U.setText(xd6.M0(2131752506, null));
            fpb fpbVar4 = this.U;
            int i3 = xrb.p7;
            fpbVar4.setTag(Integer.valueOf(i3));
            vsb.X(this.U.getTextView(), i3, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                fpb fpbVar5 = this.U;
                vsb.Z(fpbVar5, fpbVar5.getContext(), R.drawable.greydivider_bottom, xrb.b7);
                this.g0.setVisibility(8);
            } else {
                fpb fpbVar6 = this.U;
                vsb.Z(fpbVar6, fpbVar6.getContext(), R.drawable.greydivider, xrb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        hl.u1(this.y);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        cq5 cq5Var = this.x;
        if (cq5Var != null) {
            cq5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vu3 vu3Var = this.d;
        if (vu3Var == null || !vu3Var.e) {
            return true;
        }
        if (!z) {
            return false;
        }
        vu3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.R);
        lq7.f(this.currentAccount).b(this, lq7.S);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            ef7 messagesController = getMessagesController();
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new bi1(this, (byte) 3));
            }
        }
        cq5 cq5Var = this.x;
        if (cq5Var != null) {
            cq5Var.a = this;
            cq5Var.b = this;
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
        lq7.f(this.currentAccount).n(this, lq7.R);
        lq7.f(this.currentAccount).n(this, lq7.S);
        cq5 cq5Var = this.x;
        if (cq5Var != null) {
            cq5Var.c();
        }
        hl.z2(getParentActivity(), this.classGuid);
        vu3 vu3Var = this.d;
        if (vu3Var != null) {
            vu3Var.o();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vu3 vu3Var = this.d;
        if (vu3Var != null) {
            vu3Var.r();
        }
        cq5 cq5Var = this.x;
        if (cq5Var != null) {
            cq5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        cq5 cq5Var = this.x;
        if (cq5Var != null) {
            cq5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vu3 vu3Var = this.d;
        if (vu3Var != null) {
            vu3Var.s();
        }
        hl.W2(getParentActivity(), this.classGuid);
        cq5 cq5Var = this.x;
        if (cq5Var != null) {
            cq5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            mi2 mi2Var = this.c;
            if (mi2Var != null) {
                mi2Var.b(xrb.w0(null, xrb.v8, false));
            }
            cd6 cd6Var = this.i0;
            if (cd6Var == null || cd6Var.getChildCount() <= 0 || !(this.i0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(xrb.w0(null, xrb.h6, false));
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.j0 == 1) {
            return;
        }
        this.d.requestFocus();
        qu3 qu3Var = this.d.a;
        qu3Var.requestFocus();
        hl.F3(qu3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            cq5 cq5Var = this.x;
            if (cq5Var != null) {
                cq5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                vu3 vu3Var = this.d;
                if (vu3Var != null) {
                    vu3Var.setText(string);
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
            cq5 cq5Var = this.x;
            if (cq5Var != null && (str = cq5Var.f) != null) {
                bundle.putString("path", str);
            }
            vu3 vu3Var = this.d;
            if (vu3Var != null) {
                String obj = vu3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override // bq5
    public final boolean w() {
        return false;
    }

    @Override // bq5
    public final void S() {
    }
}
