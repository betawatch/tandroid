package org.telegram.ui;

import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public boolean E;
    public boolean F;
    public String G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public t7 R;
    public boolean S;
    public final t88 T;
    public u88 U;
    public cd6 V;
    public pi4 W;
    public fd9 a;
    private int autoLockRow;
    public o82 b;
    public bi9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public lzb e;
    public n48 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public lm6 n;
    public TextView r;
    public ImageView s;
    public a83 w;
    public wt4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new t88(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        return !hqa.q.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0() {
        this.J = -1;
        this.K = -1;
        this.fingerprintRow = -1;
        this.L = -1;
        this.M = -1;
        this.H = true;
        this.Q = 3;
        this.changePasscodeRow = 2;
        try {
            if (new ok0(new nk0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = bm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().n4.B0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (y95.i(org.telegram.messenger.a.b)) {
                int i4 = this.Q;
                this.Q = i4 + 1;
                this.L = i4;
            }
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.M = i5;
        }
        int i6 = this.Q;
        this.N = i6;
        this.O = i6 + 1;
        this.P = i6 + 2;
        this.Q = i6 + 4;
        this.disablePasscodeRow = i6 + 3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03d8 A[LOOP:0: B:54:0x03d6->B:55:0x03d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        bz5 bz5Var = new bz5(this, (byte) 17);
        dxa dxaVar = this.simpleActionBar;
        byte b = 0;
        boolean z = false;
        if (dxaVar != null) {
            dxaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(bz5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(bz5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b2 = this.y;
        byte b3 = 1;
        if (b2 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, o6f.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        w88 w88Var = new w88(this, context, frameLayout);
        byte b4 = 2;
        w88Var.setDelegate(new cx0(this, b4));
        this.fragmentView = w88Var;
        w88Var.addView(frameLayout, o6f.l(1.0f, -1, 0));
        a83 a83Var = new a83(context);
        this.w = a83Var;
        a83Var.setVisibility(p0() ? 0 : 8);
        w88Var.addView(this.w, o6f.o(-1, xw7.G3));
        if (b2 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(wi6.M0(2131747250, null));
            frameLayout2.setTag(Integer.valueOf(p0c.U6));
            bi9 bi9Var = new bi9(context, null);
            this.c = bi9Var;
            bi9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new ys((byte) 10, b3, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, o6f.c(-1.0f, -1));
            bi9 bi9Var2 = this.c;
            o82 o82Var = new o82(this, context, r15);
            this.b = o82Var;
            bi9Var2.setAdapter(o82Var);
            this.c.setOnItemClickListener(new wk4(this, (byte) 17));
        } else if (b2 == 1 || b2 == 2 || b2 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                r1c.h(p0c.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                r1c.l(this.actionBar, 1, p0c.A6, null);
                r1c.l(this.actionBar, 3, p0c.o8, null);
                this.actionBar.setCastShadows(false);
                s6 w = this.actionBar.w();
                if (b2 == 1) {
                    t7 a = w.a(0, R.drawable.ic_ab_other);
                    this.R = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, wi6.M0(2131747246, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new x88(this, c8Var, b));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, o6f.c(-1.0f, -1));
            fd9 fd9Var = new fd9(context);
            this.a = fd9Var;
            fd9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, xw7.E1, xw7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            fd9 fd9Var2 = this.a;
            if (!bm.Q1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    fd9Var2.setVisibility(i);
                    linearLayout.addView(this.a, o6f.r(xw7.E1, xw7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = p0c.A6;
                    r1c.X(textView, i2, null);
                    this.d.setTypeface(bm.o());
                    if (b2 != 1) {
                        boolean isEmpty = hqa.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(wi6.M0(2131751664, null));
                        } else {
                            textView2.setText(wi6.M0(2131751075, null));
                        }
                    } else {
                        this.d.setText(wi6.M0(2131751068, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, o6f.t(-2, -2, 1, 0, 16, 0, 0));
                    lzb lzbVar = new lzb(context);
                    this.e = lzbVar;
                    lzbVar.setFactory(new in3(context, b4));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, o6f.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    r1c.X(textView3, p0c.xi, null);
                    textView3.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
                    byte b5 = 16;
                    textView3.setGravity((!q0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new v17(context, r15));
                    textView3.setVisibility(b2 == 2 ? (byte) 0 : (byte) 8);
                    textView3.setText(wi6.M0(2131750544, null));
                    frameLayout2.addView(textView3, o6f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    on9.b(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    r1c.X(this.r, p0c.x6, null);
                    this.r.setText(wi6.M0(2131747245, null));
                    this.r.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                    bm.X3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, o6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    n48 n48Var = new n48(context, null);
                    this.f = n48Var;
                    n48Var.setText(wi6.M0(2131751072, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    r1c.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!wi6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b6 = 6;
                    if (b2 != 1) {
                        this.F = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.F = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    r1c.v(this.h, p0c.f6, null);
                    this.h.setCursorSize(bm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = bm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new yt0(this, b5));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, o6f.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    r1c.s(this.s, p0c.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = p0c.c6;
                    r1c.R(imageView2, p0c.d0(getThemedColor(i3), 1, -1), null, r1c.M(i3), getResourceProvider());
                    bm.X3(this.s, (b2 == 1 || this.F) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new c00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new sy5(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, o6f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, o6f.c(-2.0f, -1));
                    frameLayout3.addView(this.f, o6f.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 17));
                    this.h.addTextChangedListener(new y88(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new z88((byte) 0));
                    lm6 lm6Var = new lm6((byte) 2, context, this);
                    this.n = lm6Var;
                    lm6Var.b(4, 10);
                    for (ym2 ym2Var : this.n.f) {
                        ym2Var.setShowSoftInputOnFocusCompat(!p0());
                        ym2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        ym2Var.setTextSize(1, 24.0f);
                        ym2Var.addTextChangedListener(new y88(this, (byte) 1));
                        ym2Var.setOnFocusChangeListener(new n15(this, ym2Var, b3));
                    }
                    frameLayout3.addView(this.n, o6f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, o6f.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b2 == 1) {
                        frameLayout2.setTag(Integer.valueOf(p0c.X5));
                    }
                    wt4 wt4Var = new wt4(this.resourceProvider, context, false);
                    this.x = wt4Var;
                    on9.b(wt4Var);
                    frameLayout2.addView(this.x, o6f.d(56, 56.0f, (!wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new v17(this, (byte) 9));
                    vfc vfcVar = new vfc(context);
                    vfcVar.setTransformType(1);
                    vfcVar.setProgress(0.0f);
                    vfcVar.setColor(p0c.v0(null, p0c.I9, false));
                    vfcVar.setDrawBackground(false);
                    this.x.setContentDescription(wi6.M0(2131747847, null));
                    this.x.addView(vfcVar, o6f.e(56, 56, 17));
                    wt4 wt4Var2 = this.x;
                    wt4Var2.a(wt4Var2);
                    z0();
                }
            }
            i = 8;
            fd9Var2.setVisibility(i);
            linearLayout.addView(this.a, o6f.r(xw7.E1, xw7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = p0c.A6;
            r1c.X(textView5, i22, null);
            this.d.setTypeface(bm.o());
            if (b2 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, o6f.t(-2, -2, 1, 0, 16, 0, 0));
            lzb lzbVar2 = new lzb(context);
            this.e = lzbVar2;
            lzbVar2.setFactory(new in3(context, b4));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, o6f.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            r1c.X(textView32, p0c.xi, null);
            textView32.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
            byte b52 = 16;
            textView32.setGravity((!q0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new v17(context, r15));
            textView32.setVisibility(b2 == 2 ? (byte) 0 : (byte) 8);
            textView32.setText(wi6.M0(2131750544, null));
            frameLayout2.addView(textView32, o6f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            on9.b(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            r1c.X(this.r, p0c.x6, null);
            this.r.setText(wi6.M0(2131747245, null));
            this.r.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
            bm.X3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, o6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            n48 n48Var2 = new n48(context, null);
            this.f = n48Var2;
            n48Var2.setText(wi6.M0(2131751072, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            r1c.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!wi6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b62 = 6;
            if (b2 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            r1c.v(this.h, p0c.f6, null);
            this.h.setCursorSize(bm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = bm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new yt0(this, b52));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, o6f.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            r1c.s(this.s, p0c.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = p0c.c6;
            r1c.R(imageView22, p0c.d0(getThemedColor(i32), 1, -1), null, r1c.M(i32), getResourceProvider());
            bm.X3(this.s, (b2 == 1 || this.F) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new c00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new sy5(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, o6f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, o6f.c(-2.0f, -1));
            frameLayout3.addView(this.f, o6f.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 17));
            this.h.addTextChangedListener(new y88(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new z88((byte) 0));
            lm6 lm6Var2 = new lm6((byte) 2, context, this);
            this.n = lm6Var2;
            lm6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, o6f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, o6f.t(-1, -2, 1, 0, 32, 0, 72));
            if (b2 == 1) {
            }
            wt4 wt4Var3 = new wt4(this.resourceProvider, context, false);
            this.x = wt4Var3;
            on9.b(wt4Var3);
            frameLayout2.addView(this.x, o6f.d(56, 56.0f, (!wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new v17(this, (byte) 9));
            vfc vfcVar2 = new vfc(context);
            vfcVar2.setTransformType(1);
            vfcVar2.setProgress(0.0f);
            vfcVar2.setColor(p0c.v0(null, p0c.I9, false));
            vfcVar2.setDrawBackground(false);
            this.x.setContentDescription(wi6.M0(2131747847, null));
            this.x.addView(vfcVar2, o6f.e(56, 56, 17));
            wt4 wt4Var22 = this.x;
            wt4Var22.a(wt4Var22);
            z0();
        }
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                A0();
                o82 o82Var = this.b;
                if (o82Var != null) {
                    o82Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        if (this.y != 0) {
            arrayList.add(new t1c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        }
        arrayList.add(new t1c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A8));
        arrayList.add(new t1c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.y8));
        arrayList.add(new t1c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.z8));
        arrayList.add(new t1c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.x6));
        arrayList.add(new t1c(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
        arrayList.add(new t1c(this.c, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.c, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return this.y != 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return this.y == 0;
    }

    public final void m0(Runnable runnable) {
        if (!r0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lm6 lm6Var = this.n;
            ym2[] ym2VarArr = lm6Var.f;
            if (i >= ym2VarArr.length) {
                lm6Var.postDelayed(new b08(this, runnable, (byte) 9), (ym2VarArr.length * 75) + 350);
                return;
            } else {
                ym2 ym2Var = ym2VarArr[i];
                ym2Var.postDelayed(new v88(ym2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        ym2[] ym2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        x0(p0(), false);
        fd9 fd9Var = this.a;
        if (fd9Var != null) {
            if (!bm.Q1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    fd9Var.setVisibility(i);
                }
            }
            i = 8;
            fd9Var.setVisibility(i);
        }
        lm6 lm6Var = this.n;
        if (lm6Var == null || (ym2VarArr = lm6Var.f) == null) {
            return;
        }
        for (ym2 ym2Var : ym2VarArr) {
            ym2Var.setShowSoftInputOnFocusCompat(!p0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        A0();
        if (this.y != 0) {
            return true;
        }
        xw7.e().b(this, xw7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            xw7.e().n(this, xw7.p0);
        }
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bm.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.b;
        if (o82Var != null) {
            o82Var.f();
        }
        if (this.y != 0 && !p0()) {
            bm.h3(new t88(this, (byte) 6), 200L);
        }
        bm.Z2(getParentActivity(), this.classGuid);
        if (p0()) {
            bm.x1(this.fragmentView);
            bm.a3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                r1c.l(editTextBoldCursor, 30, p0c.f6, null);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.y == 0) {
            return;
        }
        y0();
    }

    public final boolean p0() {
        if (!r0() || this.y == 0 || bm.S1()) {
            return false;
        }
        Point point = bm.q;
        return point.x < point.y && !bm.E1();
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && this.E) || ((b == 2 || b == 3) && hqa.p == 1);
    }

    public final boolean r0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && hqa.p == 0);
    }

    public final /* synthetic */ void s0(uz7 uz7Var, int i) {
        int value = uz7Var.getValue();
        if (value == 0) {
            hqa.w = 0;
        } else if (value == 1) {
            hqa.w = 60;
        } else if (value == 2) {
            hqa.w = xw7.W4;
        } else if (value == 3) {
            hqa.w = 3600;
        } else if (value == 4) {
            hqa.w = 18000;
        }
        this.b.g(i);
        znc.h(this.currentAccount).u(false);
    }

    public final void t0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 1;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = wi6.M0(2131751389, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131751388, null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131751387, null), new e78(this, b));
                deVar.show();
                r1c.X((TextView) deVar.d(-1), p0c.k7, null);
                return;
            }
            if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
                return;
            }
            byte b2 = 3;
            if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = wi6.M0(2131753786, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    uz7 uz7Var = new uz7(getParentActivity(), null);
                    uz7Var.setMinValue(0);
                    uz7Var.setMaxValue(4);
                    int i2 = hqa.w;
                    if (i2 == 0) {
                        uz7Var.setValue(0);
                    } else if (i2 == 60) {
                        uz7Var.setValue(1);
                    } else if (i2 == 300) {
                        uz7Var.setValue(2);
                    } else if (i2 == 3600) {
                        uz7Var.setValue(3);
                    } else if (i2 == 18000) {
                        uz7Var.setValue(4);
                    }
                    uz7Var.setFormatter(new ut7((byte) 24));
                    alertDialog$Builder2.n(uz7Var);
                    alertDialog$Builder2.g(wi6.M0(2131751310, null), new wf((Object) this, (Object) uz7Var, i, (byte) 12));
                    showDialog(deVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                hqa.B = !hqa.B;
                znc.h(this.currentAccount).u(false);
                ((kxb) view).setChecked(hqa.B);
                return;
            }
            if (i == this.O) {
                hqa.y = !hqa.y;
                znc.h(this.currentAccount).u(false);
                ((kxb) view).setChecked(hqa.y);
                xw7.e().k(xw7.p0, Boolean.FALSE);
                if (hqa.y) {
                    return;
                }
                dk.r0(this, null, wi6.M0(2131745434, null), null);
                return;
            }
            if (i == this.K) {
                org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean z = !F.Y();
                if (F.m != z) {
                    F.m = z;
                    try {
                        org.telegram.ui.Wallet.c.E().getSharedPreferences("gram_wallet", 0).edit().putBoolean("passcode", F.m).apply();
                    } catch (Exception e) {
                        org.telegram.ui.Wallet.c.p("failed to save prefs", e);
                    }
                }
                znc.h(this.currentAccount).u(false);
                ((kxb) view).setChecked(F.Y());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(b2, view, X);
                y95 y95Var = F2.c;
                if (y95Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    y95.i.execute(new s71((Object) y95Var, y95Var.l(), z2, (Object) new zh3(vaVar, (byte) 15), (byte) 1));
                }
            }
        }
    }

    public final void u0() {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (r0()) {
            for (ym2 ym2Var : this.n.f) {
                ym2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        bm.E3(r0() ? 10.0f : 4.0f, r0() ? this.n : this.f, new t88(this, (byte) 3));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0() {
        if (q0() && this.h.getText().length() == 0) {
            u0();
            return;
        }
        String code = r0() ? this.n.getCode() : this.h.getText().toString();
        byte b = this.y;
        Object[] objArr = 0;
        if (b == 1) {
            if (!this.G.equals(code)) {
                bm.V3(this.r, true);
                for (ym2 ym2Var : this.n.f) {
                    ym2Var.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                u0();
                this.n.removeCallbacks(this.T);
                this.n.post(new t88(this, (byte) 0));
                return;
            }
            boolean isEmpty = hqa.q.isEmpty();
            try {
                hqa.u = new byte[16];
                Utilities.b.nextBytes(hqa.u);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(hqa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(hqa.u, 0, bArr, bytes.length + 16, 16);
                hqa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                zf4.g(e, true);
            }
            hqa.y = true;
            hqa.p = this.E ? 1 : 0;
            hqa.z();
            this.h.clearFocus();
            bm.x1(this.h);
            for (ym2 ym2Var2 : this.n.f) {
                ym2Var2.clearFocus();
                bm.x1(ym2Var2);
            }
            this.w.setEditText(null);
            m0(new u88(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = hqa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), wi6.a0("TooManyTries", null, 2131743512, wi6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (ym2 ym2Var3 : this.n.f) {
                    ym2Var3.setText("");
                }
                this.h.setText("");
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
                return;
            }
            if (!hqa.g(code)) {
                hqa.r();
                this.h.setText("");
                for (ym2 ym2Var4 : this.n.f) {
                    ym2Var4.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
                return;
            }
            hqa.t = 0;
            hqa.z();
            this.h.clearFocus();
            bm.x1(this.h);
            for (ym2 ym2Var5 : this.n.f) {
                ym2Var5.clearFocus();
                bm.x1(ym2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                m0(new t88(this, (byte) 1));
            } else {
                m0(new t88(this, (byte) 2));
            }
        }
    }

    public final void w0() {
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            u0();
            return;
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(wi6.M0(2131751771, null));
        this.e.setText(bm.W2(wi6.M0(2131747249, null)));
        this.G = r0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (ym2 ym2Var : this.n.f) {
            ym2Var.setText("");
        }
        y0();
        this.F = true;
    }

    public final void x0(boolean z, boolean z2) {
        if (z) {
            bm.x1(this.fragmentView);
            bm.a3(getParentActivity(), this.classGuid);
        } else {
            bm.D2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : bm.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? a73.f : fw3.e);
        duration.addUpdateListener(new hg6(this, (byte) 10));
        duration.addListener(new xk4((byte) 17, this, z));
        duration.start();
    }

    public final void y0() {
        if (r0()) {
            this.n.f[0].requestFocus();
            if (p0()) {
                return;
            }
            bm.I3(this.n.f[0]);
            return;
        }
        if (q0()) {
            this.h.requestFocus();
            bm.I3(this.h);
        }
    }

    public final void z0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = wi6.M0(2131751067, null);
        } else if (b == 3) {
            charSequence = wi6.M0(2131742665, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = wi6.M0(!this.E ? 2131751663 : 2131751662, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(wi6.M0(2131751067, null), z, false);
        } else if (b == 3) {
            this.e.setText(wi6.M0(2131742665, null));
        } else if (!this.F) {
            this.e.a(wi6.M0(this.E ? 2131751662 : 2131751663, null), z, false);
        }
        if (r0()) {
            bm.X3(this.n, true, 1.0f, true, z);
            bm.X3(this.f, false, 1.0f, true, z);
        } else if (q0()) {
            bm.X3(this.n, false, 1.0f, true, z);
            bm.X3(this.f, true, 1.0f, true, z);
        }
        if (q0()) {
            u88 u88Var = new u88(this, z, b2);
            this.U = u88Var;
            bm.h3(u88Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        x0(p0(), z);
        y0();
    }
}
