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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nj1 extends e implements ut7, hs5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public vj5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public d99 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public w96 R;
    public j99 S;
    public j99 T;
    public atb U;
    public TextView V;
    public ag1 W;
    public vj5 X;
    public int Y;
    public String Z;
    public t7 a;
    public d41 a0;
    public h63 b;
    public boolean b0;
    public xj2 c;
    public boolean c0;
    public tw3 d;
    public boolean d0;
    public xja e;
    public TLRPC.TL_chatInviteExported e0;
    public pc0 f;
    public boolean f0;
    public atb g0;
    public e91 h;
    public final ArrayList h0;
    public kf6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public kj1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public lj1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public fkc v0;
    public final uc0 w;
    public wd w0;
    public final is5 x;
    public final ej1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public nj1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        byte b = 1;
        this.l0 = true;
        byte b2 = 0;
        this.x0 = new ej1(this, b2);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new uc0((nvb) null);
            this.x = new is5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new gj1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new gj1(this, b2));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override // hs5
    public final void I(float f) {
        lj1 lj1Var = this.s;
        if (lj1Var == null) {
            return;
        }
        lj1Var.setProgress(f);
    }

    @Override // hs5
    public final void P(boolean z, boolean z2) {
        lj1 lj1Var = this.s;
        if (lj1Var == null) {
            return;
        }
        lj1Var.setProgress(0.0f);
    }

    @Override // hs5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.h7));
        hashSet.add(Integer.valueOf(svb.g7));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final nj1 nj1Var = this;
        tw3 tw3Var = nj1Var.d;
        if (tw3Var != null) {
            tw3Var.q();
        }
        nj1Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        nj1Var.actionBar.setAllowOverlayTitle(true);
        nj1Var.actionBar.setActionBarMenuOnItemClick(new t8(nj1Var, (byte) 22));
        s6 x = nj1Var.actionBar.x();
        Drawable e = f10.e(context, R.drawable.ic_ab_done);
        int i2 = svb.v8;
        final byte b2 = 0;
        int x0 = svb.x0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(x0, mode));
        xj2 xj2Var = new xj2(svb.x0(null, i2, false));
        nj1Var.c = xj2Var;
        h63 h63Var = new h63(e, xj2Var);
        nj1Var.b = h63Var;
        int M = ul.M(56.0f);
        String M0 = fg6.M0(2131751312, null);
        boolean z = x.c;
        a aVar = x.b;
        t7 c = x.c(1, 0, null, z ? aVar.r0 : aVar.q0, h63Var, M, M0, null);
        nj1Var.a = c;
        qwb.x(c, e, i2, null, mode);
        byte b3 = 2;
        int i3 = nj1Var.j0;
        if (i3 == 0) {
            nj1Var.actionBar.setTitle(fg6.M0(2131748030, null));
            mz0 mz0Var = new mz0(nj1Var, context, b);
            mz0Var.setOnTouchListener(new r8((byte) 26));
            nj1Var.fragmentView = mz0Var;
            int i4 = svb.d6;
            mz0Var.setTag(Integer.valueOf(i4));
            qwb.h(i4, null, nj1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            nj1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            mz0Var.addView(nj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            nj1Var.M.addView(frameLayout, n0f.o(-1, -2));
            pc0 pc0Var = new pc0(b3, context, nj1Var);
            nj1Var.f = pc0Var;
            pc0Var.setRoundRadius(ul.M(32.0f));
            uc0 uc0Var = nj1Var.w;
            uc0Var.j(5L, null, null, null);
            nj1Var.f.setImageDrawable(uc0Var);
            pc0 pc0Var2 = nj1Var.f;
            boolean z2 = fg6.a0;
            frameLayout.addView(pc0Var2, n0f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            e91 e91Var = new e91(nj1Var, context, paint, b);
            nj1Var.h = e91Var;
            e91Var.setContentDescription(fg6.M0(2131752170, null));
            e91 e91Var2 = nj1Var.h;
            boolean z3 = fg6.a0;
            frameLayout.addView(e91Var2, n0f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 12.0f));
            nj1Var.h.setOnClickListener(new hj1(nj1Var, b));
            nj1Var.L = new d99(R.raw.camera, ul.M(60.0f), ul.M(60.0f), false, null);
            kj1 kj1Var = new kj1(b2, context, nj1Var);
            nj1Var.n = kj1Var;
            kj1Var.setScaleType(ImageView.ScaleType.CENTER);
            nj1Var.n.setAnimation(nj1Var.L);
            nj1Var.n.setEnabled(false);
            nj1Var.n.setClickable(false);
            nj1Var.n.setPadding(ul.M(0.0f), 0, 0, ul.M(1.0f));
            kj1 kj1Var2 = nj1Var.n;
            boolean z4 = fg6.a0;
            frameLayout.addView(kj1Var2, n0f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 15.0f, 12.0f, z4 ? 15.0f : 0.0f, 12.0f));
            lj1 lj1Var = new lj1(nj1Var, context, b2);
            nj1Var.s = lj1Var;
            lj1Var.setSize(ul.M(30.0f));
            nj1Var.s.setProgressColor(-1);
            nj1Var.s.setNoProgress(false);
            lj1 lj1Var2 = nj1Var.s;
            boolean z5 = fg6.a0;
            frameLayout.addView(lj1Var2, n0f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 12.0f));
            nj1Var.j0(false, false);
            tw3 tw3Var2 = new tw3(context, mz0Var, nj1Var, 0, false, null);
            nj1Var = nj1Var;
            nj1Var.d = tw3Var2;
            tw3Var2.setHint(fg6.M0(2131751082, null));
            String str = nj1Var.G;
            if (str != null) {
                nj1Var.d.setText(str);
                nj1Var.G = null;
            }
            nj1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            nj1Var.d.getEditText().setSingleLine(true);
            nj1Var.d.getEditText().setImeOptions(5);
            nj1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(nj1Var) { // from class: ij1
                public final /* synthetic */ nj1 b;

                {
                    this.b = nj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                    t7 t7Var;
                    byte b4 = b2;
                    nj1 nj1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i5 == 5 && !TextUtils.isEmpty(nj1Var2.d.getEditText().getText())) {
                                nj1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i5 == 6 && (t7Var = nj1Var2.a) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            tw3 tw3Var3 = nj1Var.d;
            boolean z6 = fg6.a0;
            frameLayout.addView(tw3Var3, n0f.d(-1, -2.0f, 16, z6 ? 5.0f : 96.0f, 0.0f, z6 ? 96.0f : 5.0f, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            nj1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            qwb.D(nj1Var.y, svb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = nj1Var.y;
            int i5 = svb.G6;
            qwb.X(editTextBoldCursor2, i5, null);
            nj1Var.y.setBackgroundDrawable(null);
            qwb.F(nj1Var.y, svb.k6, svb.l6, svb.p7, nj1Var.getResourceProvider());
            nj1Var.y.setPadding(0, 0, 0, ul.M(6.0f));
            nj1Var.y.setGravity(fg6.a0 ? 5 : 3);
            nj1Var.y.setInputType(180225);
            nj1Var.y.setImeOptions(6);
            nj1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(yt7.E1)});
            nj1Var.y.setHint(fg6.M0(2131751417, null));
            qwb.v(nj1Var.y, i5, null);
            nj1Var.y.setCursorSize(ul.M(20.0f));
            nj1Var.y.setCursorWidth(1.5f);
            nj1Var.M.addView(nj1Var.y, n0f.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            nj1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(nj1Var) { // from class: ij1
                public final /* synthetic */ nj1 b;

                {
                    this.b = nj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i52, KeyEvent keyEvent) {
                    t7 t7Var;
                    byte b4 = b;
                    nj1 nj1Var2 = this.b;
                    switch (b4) {
                        case 0:
                            if (i52 == 5 && !TextUtils.isEmpty(nj1Var2.d.getEditText().getText())) {
                                nj1Var2.y.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i52 == 6 && (t7Var = nj1Var2.a) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            nj1Var.y.addTextChangedListener(new mj1(b2));
            TextView textView = new TextView(context);
            nj1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            qwb.X(nj1Var.V, svb.F6, null);
            nj1Var.V.setGravity(fg6.a0 ? 5 : 3);
            nj1Var.V.setText(fg6.M0(2131751420, null));
            nj1Var.M.addView(nj1Var.V, n0f.t(-2, -2, fg6.a0 ? 5 : 3, 24, 10, 24, 20));
        } else if (i3 == 1) {
            ScrollView scrollView = new ScrollView(context);
            nj1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout2 = new LinearLayout(context);
            nj1Var.M = linearLayout2;
            linearLayout2.setOrientation(1);
            scrollView.addView(nj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            qh7 messagesController = nj1Var.getMessagesController();
            long j = nj1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            boolean z7 = M02 != null && (!se2.T(M02) || se2.n0(M02));
            nj1Var.K = z7;
            nj1Var.actionBar.setTitle(fg6.M0(z7 ? 2131749147 : 2131752256, null));
            View view = nj1Var.fragmentView;
            int i6 = svb.a7;
            view.setTag(Integer.valueOf(i6));
            qwb.h(i6, null, nj1Var.fragmentView);
            vj5 vj5Var = new vj5(context, 23);
            nj1Var.I = vj5Var;
            vj5Var.setHeight(46);
            vj5 vj5Var2 = nj1Var.I;
            int i7 = svb.d6;
            qwb.h(i7, null, vj5Var2);
            nj1Var.I.setText(fg6.M0(nj1Var.K ? 2131749138 : 2131752234, null));
            nj1Var.M.addView(nj1Var.I);
            LinearLayout linearLayout3 = new LinearLayout(context);
            nj1Var.H = linearLayout3;
            linearLayout3.setOrientation(1);
            qwb.h(i7, null, nj1Var.H);
            nj1Var.M.addView(nj1Var.H, n0f.o(-1, -2));
            j99 j99Var = new j99(context, false);
            nj1Var.S = j99Var;
            kg0 M03 = svb.M0(false);
            int i8 = svb.i6;
            mwb M2 = qwb.M(i8);
            j99Var.setBackground(M03);
            qwb.j(j99Var, M03, null, M2, null);
            Boolean bool = nj1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                nj1Var.c0 = true;
            }
            boolean z8 = nj1Var.K;
            j99 j99Var2 = nj1Var.S;
            if (z8) {
                i = 1;
                j99Var2.b(fg6.M0(2131748382, null), fg6.M0(2131748381, null), false, !nj1Var.c0);
            } else {
                i = 1;
                j99Var2.b(fg6.M0(2131752281, null), fg6.M0(2131752278, null), false, !nj1Var.c0);
            }
            nj1Var.S.setOnClickListener(new hj1(nj1Var, b3));
            if (bool == null || bool.booleanValue()) {
                nj1Var.H.addView(nj1Var.S, n0f.o(-1, -2));
            }
            j99 j99Var3 = new j99(context, false);
            nj1Var.T = j99Var3;
            kg0 M04 = svb.M0(false);
            mwb M3 = qwb.M(i8);
            j99Var3.setBackground(M04);
            qwb.j(j99Var3, M04, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                nj1Var.c0 = false;
            }
            boolean z9 = nj1Var.K;
            j99 j99Var4 = nj1Var.T;
            if (z9) {
                j99Var4.b(fg6.M0(2131748385, null), fg6.M0(2131748384, null), false, nj1Var.c0);
            } else {
                j99Var4.b(fg6.M0(2131752292, null), fg6.M0(2131752291, null), false, nj1Var.c0);
            }
            nj1Var.T.setOnClickListener(new hj1(nj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                nj1Var.H.addView(nj1Var.T, n0f.o(-1, -2));
            }
            xja xjaVar = new xja(context, (to9) null);
            nj1Var.e = xjaVar;
            nj1Var.M.addView(xjaVar, n0f.o(-1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            nj1Var.O = linearLayout4;
            linearLayout4.setOrientation(i);
            qwb.h(i7, null, nj1Var.O);
            nj1Var.M.addView(nj1Var.O, n0f.o(-1, -2));
            vj5 vj5Var3 = new vj5(context);
            nj1Var.X = vj5Var3;
            nj1Var.O.addView(vj5Var3);
            LinearLayout linearLayout5 = new LinearLayout(context);
            nj1Var.P = linearLayout5;
            linearLayout5.setOrientation(0);
            nj1Var.O.addView(nj1Var.P, n0f.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
            nj1Var.J = editTextBoldCursor3;
            editTextBoldCursor3.setText(qh7.s1(nj1Var.currentAccount).P2 + "/");
            nj1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor4 = nj1Var.J;
            int i9 = svb.H6;
            qwb.D(editTextBoldCursor4, i9, null);
            EditTextBoldCursor editTextBoldCursor5 = nj1Var.J;
            int i10 = svb.G6;
            qwb.X(editTextBoldCursor5, i10, null);
            nj1Var.J.setMaxLines(1);
            nj1Var.J.setLines(1);
            nj1Var.J.setEnabled(false);
            nj1Var.J.setBackgroundDrawable(null);
            nj1Var.J.setPadding(0, 0, 0, 0);
            nj1Var.J.setSingleLine(true);
            nj1Var.J.setInputType(163840);
            nj1Var.J.setImeOptions(6);
            nj1Var.P.addView(nj1Var.J, n0f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
            nj1Var.y = editTextBoldCursor6;
            editTextBoldCursor6.setTextSize(1, 18.0f);
            qwb.D(nj1Var.y, i9, null);
            qwb.X(nj1Var.y, i10, null);
            nj1Var.y.setMaxLines(1);
            nj1Var.y.setLines(1);
            nj1Var.y.setBackgroundDrawable(null);
            nj1Var.y.setPadding(0, 0, 0, 0);
            nj1Var.y.setSingleLine(true);
            nj1Var.y.setInputType(163872);
            nj1Var.y.setImeOptions(6);
            nj1Var.y.setHint(fg6.M0(2131752224, null));
            qwb.v(nj1Var.y, i10, null);
            nj1Var.y.setCursorSize(ul.M(20.0f));
            nj1Var.y.setCursorWidth(1.5f);
            nj1Var.P.addView(nj1Var.y, n0f.o(-1, 36));
            nj1Var.y.addTextChangedListener(new d7(nj1Var, (byte) 6));
            LinearLayout linearLayout6 = new LinearLayout(context);
            nj1Var.Q = linearLayout6;
            linearLayout6.setOrientation(1);
            nj1Var.O.addView(nj1Var.Q, n0f.o(-1, -2));
            w96 w96Var = new w96(context, nj1Var, null, true, se2.T(nj1Var.getMessagesController().M0(Long.valueOf(j))));
            nj1Var.R = w96Var;
            w96Var.b(true);
            nj1Var.R.d(0, null, false);
            nj1Var.Q.addView(nj1Var.R);
            ag1 ag1Var = new ag1((byte) 1, context, (Object) nj1Var);
            nj1Var.W = ag1Var;
            qwb.G(ag1Var, svb.J6, null);
            qwb.C(nj1Var.W, svb.K6, null);
            nj1Var.W.setTextSize(1, 15.0f);
            nj1Var.W.setGravity(fg6.a0 ? 5 : 3);
            nj1Var.W.setVisibility(8);
            nj1Var.W.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
            nj1Var.O.addView(nj1Var.W, n0f.t(-2, -2, fg6.a0 ? 5 : 3, 18, 3, 18, 7));
            atb atbVar = new atb(context);
            nj1Var.U = atbVar;
            int i11 = svb.b7;
            qwb.Z(atbVar, context, R.drawable.greydivider_bottom, i11);
            nj1Var.M.addView(nj1Var.U, n0f.o(-1, -2));
            kf6 kf6Var = new kf6(context);
            nj1Var.i0 = kf6Var;
            nj1Var.M.addView(kf6Var, n0f.o(-1, -2));
            LinearLayout linearLayout7 = new LinearLayout(context);
            nj1Var.N = linearLayout7;
            qwb.h(i7, null, linearLayout7);
            nj1Var.N.setOrientation(1);
            nj1Var.M.addView(nj1Var.N, n0f.o(-1, -2));
            atb atbVar2 = new atb(context);
            nj1Var.g0 = atbVar2;
            qwb.Z(atbVar2, context, R.drawable.greydivider_bottom, i11);
            nj1Var.M.addView(nj1Var.g0, n0f.o(-1, -2));
            nj1Var.n0();
        }
        return nj1Var.fragmentView;
    }

    public final void d0() {
        int x0 = svb.x0(null, svb.U7, false) + ((svb.x0(null, svb.T7, false) + ((svb.x0(null, svb.S7, false) + ((svb.x0(null, svb.R7, false) + ((svb.x0(null, svb.Q7, false) + ((svb.x0(null, svb.P7, false) + ((svb.x0(null, svb.O7, false) + (svb.x0(null, svb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (x0 != this.z0) {
            this.z0 = x0;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof mb) {
                        mb mbVar = (mb) childAt;
                        mbVar.d.p(mbVar.f);
                        mbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.U) {
            wd wdVar = this.w0;
            if (wdVar != null) {
                try {
                    wdVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
            m0(false);
            this.t0 = false;
            return;
        }
        if (i == yt7.T) {
            wd wdVar2 = this.w0;
            if (wdVar2 != null) {
                try {
                    wdVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    if4.g(e2, true);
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
                qh7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            nj1 nj1Var = new nj1(bundle);
            nj1Var.v0 = this.v0;
            presentFragment(nj1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        is5 is5Var = this.x;
        if (is5Var == null || !is5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        is5 is5Var = this.x;
        return (is5Var == null || dialog != is5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // hs5
    public final boolean e() {
        return true;
    }

    public final void e0(String str) {
        if (str == null || str.length() <= 0) {
            this.W.setVisibility(8);
        } else {
            this.W.setVisibility(0);
        }
        d41 d41Var = this.a0;
        if (d41Var != null) {
            ul.r(d41Var);
            this.a0 = null;
            this.Z = null;
            if (this.Y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Y, true);
            }
        }
        this.b0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.W.setText(fg6.M0(2131748653, null));
                ag1 ag1Var = this.W;
                int i = svb.p7;
                ag1Var.setTag(Integer.valueOf(i));
                qwb.X(this.W, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.W.setText(fg6.M0(2131748649, null));
                    ag1 ag1Var2 = this.W;
                    int i3 = svb.p7;
                    ag1Var2.setTag(Integer.valueOf(i3));
                    qwb.X(this.W, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.W.setText(fg6.M0(2131748653, null));
                    ag1 ag1Var3 = this.W;
                    int i4 = svb.p7;
                    ag1Var3.setTag(Integer.valueOf(i4));
                    qwb.X(this.W, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.W.setText(fg6.M0(2131748651, null));
            ag1 ag1Var4 = this.W;
            int i5 = svb.p7;
            ag1Var4.setTag(Integer.valueOf(i5));
            qwb.X(this.W, i5, null);
            return;
        }
        int length = str.length();
        ag1 ag1Var5 = this.W;
        if (length > 32) {
            ag1Var5.setText(fg6.M0(2131748652, null));
            ag1 ag1Var6 = this.W;
            int i6 = svb.p7;
            ag1Var6.setTag(Integer.valueOf(i6));
            qwb.X(this.W, i6, null);
            return;
        }
        ag1Var5.setText(fg6.M0(2131748666, null));
        ag1 ag1Var7 = this.W;
        int i7 = svb.F6;
        ag1Var7.setTag(Integer.valueOf(i7));
        qwb.X(this.W, i7, null);
        this.Z = str;
        d41 d41Var2 = new d41(this, str, (byte) 27);
        this.a0 = d41Var2;
        ul.f3(d41Var2, 300L);
    }

    public final /* synthetic */ void f0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = qh7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new io0((Object) this, (Object) str, (Object) tL_channels_checkUsername, (byte) 14), 2);
    }

    public final /* synthetic */ void g0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = qh7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new gj1(this, (byte) 2), 64);
    }

    @Override // hs5
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override // hs5
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        tw3 tw3Var = this.d;
        int i = svb.k6;
        arrayList.add(new swb(tw3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        tw3 tw3Var2 = this.d;
        int i2 = svb.l6;
        arrayList.add(new swb(tw3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = svb.i6;
        arrayList.add(new swb(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.i0, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        return arrayList;
    }

    public final void h0(View view) {
        TLRPC.Chat currentChannel = ((mb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(R.string.AppName, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            wdVar.U = ul.U2(fg6.a0("RevokeLinkAlert", null, 2131745694, qh7.s1(i).P2 + "/" + se2.K(currentChannel, false), currentChannel.title));
        } else {
            wdVar.U = ul.U2(fg6.a0("RevokeLinkAlertChannel", null, 2131745693, qh7.s1(i).P2 + "/" + se2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131745696, null), new l11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(wdVar);
    }

    public final /* synthetic */ void i0(wd wdVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        m0(false);
        wdVar.dismiss();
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
            kj1 kj1Var = this.n;
            if (z) {
                kj1Var.setAlpha(1.0f);
                this.n.setVisibility(4);
                this.s.setAlpha(1.0f);
                this.s.setVisibility(0);
                return;
            }
            kj1Var.setAlpha(1.0f);
            this.n.setVisibility(0);
            this.s.setAlpha(0.0f);
            this.s.setVisibility(4);
            return;
        }
        this.r = new AnimatorSet();
        if (z) {
            this.s.setVisibility(0);
            AnimatorSet animatorSet2 = this.r;
            kj1 kj1Var2 = this.n;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(kj1Var2, (Property<kj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<lj1, Float>) property, 1.0f));
        } else {
            if (this.n.getVisibility() != 0) {
                this.n.setAlpha(0.0f);
            }
            this.n.setVisibility(0);
            AnimatorSet animatorSet3 = this.r;
            kj1 kj1Var3 = this.n;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(kj1Var3, (Property<kj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<lj1, Float>) property2, 0.0f));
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
        String M0 = fg6.M0(2131744431, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131744432, null);
        alertDialog$Builder.j(fg6.M0(2131742807, null), null);
        alertDialog$Builder.g(fg6.M0(2131744440, null), new gf1((Object) this, (byte) 1));
        this.w0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        z86 z86Var = new z86(2, this.currentAccount, null, getParentActivity(), this);
        z86Var.m2 = true;
        z86Var.y2 = new ej1(this, (byte) 1);
        showDialog(z86Var);
    }

    public final void m0(boolean z) {
        if (!z) {
            ul.r(this.x0);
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
            this.y0.setInterpolator(n63.f);
            this.y0.start();
        }
    }

    public final void n0() {
        if (this.e == null) {
            return;
        }
        int i = 8;
        if (this.c0 || this.l0) {
            atb atbVar = this.U;
            int i2 = svb.B6;
            atbVar.setTag(Integer.valueOf(i2));
            qwb.X(this.U.getTextView(), i2, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            atb atbVar2 = this.U;
            qwb.Z(atbVar2, atbVar2.getContext(), R.drawable.greydivider_bottom, svb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            atb atbVar3 = this.U;
            boolean z2 = this.c0;
            if (z) {
                atbVar3.setText(fg6.M0(z2 ? 2131748383 : 2131748380, null));
                this.X.setText(this.c0 ? fg6.M0(2131752368, null) : fg6.M0(2131752350, null));
            } else {
                atbVar3.setText(fg6.M0(z2 ? 2131752290 : 2131752225, null));
                this.X.setText(this.c0 ? fg6.M0(2131752368, null) : fg6.M0(2131752350, null));
            }
            this.P.setVisibility(this.c0 ? 8 : 0);
            this.Q.setVisibility(this.c0 ? 0 : 8);
            this.O.setPadding(0, 0, 0, this.c0 ? 0 : ul.M(7.0f));
            w96 w96Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            w96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            ag1 ag1Var = this.W;
            if (!this.c0 && ag1Var.length() != 0) {
                i = 0;
            }
            ag1Var.setVisibility(i);
        } else {
            this.U.setText(fg6.M0(2131752507, null));
            atb atbVar4 = this.U;
            int i3 = svb.p7;
            atbVar4.setTag(Integer.valueOf(i3));
            qwb.X(this.U.getTextView(), i3, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                atb atbVar5 = this.U;
                qwb.Z(atbVar5, atbVar5.getContext(), R.drawable.greydivider_bottom, svb.b7);
                this.g0.setVisibility(8);
            } else {
                atb atbVar6 = this.U;
                qwb.Z(atbVar6, atbVar6.getContext(), R.drawable.greydivider, svb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        ul.v1(this.y);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        is5 is5Var = this.x;
        if (is5Var != null) {
            is5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        tw3 tw3Var = this.d;
        if (tw3Var == null || !tw3Var.e) {
            return true;
        }
        if (!z) {
            return false;
        }
        tw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.T);
        yt7.f(this.currentAccount).b(this, yt7.U);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            qh7 messagesController = getMessagesController();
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new gj1(this, (byte) 3));
            }
        }
        is5 is5Var = this.x;
        if (is5Var != null) {
            is5Var.a = this;
            is5Var.b = this;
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
        yt7.f(this.currentAccount).n(this, yt7.T);
        yt7.f(this.currentAccount).n(this, yt7.U);
        is5 is5Var = this.x;
        if (is5Var != null) {
            is5Var.c();
        }
        ul.A2(getParentActivity(), this.classGuid);
        tw3 tw3Var = this.d;
        if (tw3Var != null) {
            tw3Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tw3 tw3Var = this.d;
        if (tw3Var != null) {
            tw3Var.u();
        }
        is5 is5Var = this.x;
        if (is5Var != null) {
            is5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        is5 is5Var = this.x;
        if (is5Var != null) {
            is5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        tw3 tw3Var = this.d;
        if (tw3Var != null) {
            tw3Var.v();
        }
        ul.X2(getParentActivity(), this.classGuid);
        is5 is5Var = this.x;
        if (is5Var != null) {
            is5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            xj2 xj2Var = this.c;
            if (xj2Var != null) {
                xj2Var.b(svb.x0(null, svb.v8, false));
            }
            kf6 kf6Var = this.i0;
            if (kf6Var == null || kf6Var.getChildCount() <= 0 || !(this.i0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(svb.x0(null, svb.h6, false));
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.j0 == 1) {
            return;
        }
        this.d.requestFocus();
        tw3 tw3Var = this.d;
        mw3 mw3Var = tw3Var.a;
        mw3Var.requestFocus();
        sw3 sw3Var = tw3Var.Q;
        if (sw3Var != null) {
            ((b32) ((in6) sw3Var).a).w(mw3Var);
        } else {
            ul.G3(mw3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            is5 is5Var = this.x;
            if (is5Var != null) {
                is5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                tw3 tw3Var = this.d;
                if (tw3Var != null) {
                    tw3Var.setText(string);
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
            is5 is5Var = this.x;
            if (is5Var != null && (str = is5Var.f) != null) {
                bundle.putString("path", str);
            }
            tw3 tw3Var = this.d;
            if (tw3Var != null) {
                String obj = tw3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override // hs5
    public final boolean y() {
        return false;
    }

    @Override // hs5
    public final void U() {
    }
}
