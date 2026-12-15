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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements kv7 {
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
    public final w68 T;
    public x68 U;
    public lc6 V;
    public pi4 W;
    public db9 a;
    private int autoLockRow;
    public t82 b;
    public ag9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public twb e;
    public t28 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public tl6 n;
    public TextView r;
    public ImageView s;
    public f83 w;
    public tt4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new w68(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e o0() {
        return !doa.r.isEmpty() ? new PasscodeActivity(2) : new x8(6);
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
            if (new pk0(new ok0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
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
        if (getMessagesController().n4.w0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (n95.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03db A[LOOP:0: B:54:0x03d9->B:55:0x03db, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0165  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        byte b = 16;
        ly5 ly5Var = new ly5(this, b);
        yua yuaVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        if (yuaVar != null) {
            yuaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(ly5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(ly5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        byte b4 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, x2f.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        z68 z68Var = new z68(this, context, frameLayout);
        byte b5 = 2;
        z68Var.setDelegate(new gx0(this, b5));
        this.fragmentView = z68Var;
        z68Var.addView(frameLayout, x2f.l(1.0f, -1, 0));
        f83 f83Var = new f83(context);
        this.w = f83Var;
        f83Var.setVisibility(p0() ? 0 : 8);
        z68Var.addView(this.w, x2f.o(-1, ov7.G3));
        if (b3 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(fi6.M0(2131747299, null));
            frameLayout2.setTag(Integer.valueOf(vxb.U6));
            ag9 ag9Var = new ag9(context, null);
            this.c = ag9Var;
            ag9Var.y1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new ys((byte) 10, b4, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, x2f.c(-1.0f, -1));
            ag9 ag9Var2 = this.c;
            t82 t82Var = new t82(this, context, (byte) 8);
            this.b = t82Var;
            ag9Var2.setAdapter(t82Var);
            this.c.setOnItemClickListener(new xk4(this, (byte) 17));
        } else if (b3 == 1 || b3 == 2 || b3 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                xyb.h(vxb.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                xyb.l(this.actionBar, 1, vxb.A6, null);
                xyb.l(this.actionBar, 3, vxb.o8, null);
                this.actionBar.setCastShadows(false);
                s6 x = this.actionBar.x();
                if (b3 == 1) {
                    t7 a = x.a(0, R.drawable.ic_ab_other);
                    this.R = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, fi6.M0(2131747295, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new a78(this, c8Var, b2));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, x2f.c(-1.0f, -1));
            db9 db9Var = new db9(context);
            this.a = db9Var;
            db9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, ov7.E1, ov7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            db9 db9Var2 = this.a;
            if (!bm.P1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    db9Var2.setVisibility(i);
                    linearLayout.addView(this.a, x2f.r(ov7.E1, ov7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = vxb.A6;
                    xyb.X(textView, i2, null);
                    this.d.setTypeface(bm.o());
                    if (b3 != 1) {
                        boolean isEmpty = doa.r.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(fi6.M0(2131751667, null));
                        } else {
                            textView2.setText(fi6.M0(2131751078, null));
                        }
                    } else {
                        this.d.setText(fi6.M0(2131751071, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, x2f.t(-2, -2, 1, 0, 16, 0, 0));
                    twb twbVar = new twb(context);
                    this.e = twbVar;
                    twbVar.setFactory(new in3(context, b5));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, x2f.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    xyb.X(textView3, vxb.xi, null);
                    textView3.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
                    textView3.setGravity((!q0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new zb7(context, (byte) 7));
                    textView3.setVisibility(b3 != 2 ? 0 : 8);
                    textView3.setText(fi6.M0(2131750547, null));
                    frameLayout2.addView(textView3, x2f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    ym9.e(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    xyb.X(this.r, vxb.x6, null);
                    this.r.setText(fi6.M0(2131747294, null));
                    this.r.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                    bm.W3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, x2f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    t28 t28Var = new t28(context, null);
                    this.f = t28Var;
                    t28Var.setText(fi6.M0(2131751075, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    xyb.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!fi6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b6 = 6;
                    if (b3 != 1) {
                        this.F = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.F = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    xyb.v(this.h, vxb.f6, null);
                    this.h.setCursorSize(bm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = bm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new cu0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, x2f.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    xyb.s(this.s, vxb.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = vxb.c6;
                    xyb.R(imageView2, vxb.c0(getThemedColor(i3), 1, -1), null, xyb.M(i3), getResourceProvider());
                    bm.W3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new b00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new cy5(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, x2f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, x2f.c(-2.0f, -1));
                    frameLayout3.addView(this.f, x2f.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 17));
                    this.h.addTextChangedListener(new b78(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new c78((byte) 0));
                    tl6 tl6Var = new tl6((byte) 2, context, this);
                    this.n = tl6Var;
                    tl6Var.b(4, 10);
                    for (zm2 zm2Var : this.n.f) {
                        zm2Var.setShowSoftInputOnFocusCompat(!p0());
                        zm2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        zm2Var.setTextSize(1, 24.0f);
                        zm2Var.addTextChangedListener(new b78(this, (byte) 1));
                        zm2Var.setOnFocusChangeListener(new b15(this, zm2Var, b4));
                    }
                    frameLayout3.addView(this.n, x2f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, x2f.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b3 == 1) {
                        frameLayout2.setTag(Integer.valueOf(vxb.X5));
                    }
                    tt4 tt4Var = new tt4(this.resourceProvider, context, false);
                    this.x = tt4Var;
                    ym9.e(tt4Var);
                    frameLayout2.addView(this.x, x2f.d(56, 56.0f, (!fi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new zb7(this, (byte) 8));
                    vcc vccVar = new vcc(context);
                    vccVar.setTransformType(1);
                    vccVar.setProgress(0.0f);
                    vccVar.setColor(vxb.v0(null, vxb.I9, false));
                    vccVar.setDrawBackground(false);
                    this.x.setContentDescription(fi6.M0(2131747896, null));
                    this.x.addView(vccVar, x2f.e(56, 56, 17));
                    tt4 tt4Var2 = this.x;
                    tt4Var2.a(tt4Var2);
                    z0();
                }
            }
            i = 8;
            db9Var2.setVisibility(i);
            linearLayout.addView(this.a, x2f.r(ov7.E1, ov7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = vxb.A6;
            xyb.X(textView5, i22, null);
            this.d.setTypeface(bm.o());
            if (b3 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, x2f.t(-2, -2, 1, 0, 16, 0, 0));
            twb twbVar2 = new twb(context);
            this.e = twbVar2;
            twbVar2.setFactory(new in3(context, b5));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, x2f.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            xyb.X(textView32, vxb.xi, null);
            textView32.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
            textView32.setGravity((!q0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new zb7(context, (byte) 7));
            textView32.setVisibility(b3 != 2 ? 0 : 8);
            textView32.setText(fi6.M0(2131750547, null));
            frameLayout2.addView(textView32, x2f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            ym9.e(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            xyb.X(this.r, vxb.x6, null);
            this.r.setText(fi6.M0(2131747294, null));
            this.r.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
            bm.W3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, x2f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            t28 t28Var2 = new t28(context, null);
            this.f = t28Var2;
            t28Var2.setText(fi6.M0(2131751075, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            xyb.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!fi6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b62 = 6;
            if (b3 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            xyb.v(this.h, vxb.f6, null);
            this.h.setCursorSize(bm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = bm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new cu0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, x2f.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            xyb.s(this.s, vxb.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = vxb.c6;
            xyb.R(imageView22, vxb.c0(getThemedColor(i32), 1, -1), null, xyb.M(i32), getResourceProvider());
            bm.W3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new b00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new cy5(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, x2f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, x2f.c(-2.0f, -1));
            frameLayout3.addView(this.f, x2f.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 17));
            this.h.addTextChangedListener(new b78(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new c78((byte) 0));
            tl6 tl6Var2 = new tl6((byte) 2, context, this);
            this.n = tl6Var2;
            tl6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, x2f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, x2f.t(-1, -2, 1, 0, 32, 0, 72));
            if (b3 == 1) {
            }
            tt4 tt4Var3 = new tt4(this.resourceProvider, context, false);
            this.x = tt4Var3;
            ym9.e(tt4Var3);
            frameLayout2.addView(this.x, x2f.d(56, 56.0f, (!fi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new zb7(this, (byte) 8));
            vcc vccVar2 = new vcc(context);
            vccVar2.setTransformType(1);
            vccVar2.setProgress(0.0f);
            vccVar2.setColor(vxb.v0(null, vxb.I9, false));
            vccVar2.setDrawBackground(false);
            this.x.setContentDescription(fi6.M0(2131747896, null));
            this.x.addView(vccVar2, x2f.e(56, 56, 17));
            tt4 tt4Var22 = this.x;
            tt4Var22.a(tt4Var22);
            z0();
        }
        return this.fragmentView;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                A0();
                t82 t82Var = this.b;
                if (t82Var != null) {
                    t82Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.U6));
        if (this.y != 0) {
            arrayList.add(new zyb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m8));
        }
        arrayList.add(new zyb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A8));
        arrayList.add(new zyb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.y8));
        arrayList.add(new zyb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.z8));
        arrayList.add(new zyb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.x6));
        arrayList.add(new zyb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.e6));
        arrayList.add(new zyb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f6));
        arrayList.add(new zyb(this.c, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.c, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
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

    public final void n0(Runnable runnable) {
        if (!r0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            tl6 tl6Var = this.n;
            zm2[] zm2VarArr = tl6Var.f;
            if (i >= zm2VarArr.length) {
                tl6Var.postDelayed(new p48(this, runnable, (byte) 3), (zm2VarArr.length * 75) + 350);
                return;
            } else {
                zm2 zm2Var = zm2VarArr[i];
                zm2Var.postDelayed(new y68(zm2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        zm2[] zm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        x0(p0(), false);
        db9 db9Var = this.a;
        if (db9Var != null) {
            if (!bm.P1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    db9Var.setVisibility(i);
                }
            }
            i = 8;
            db9Var.setVisibility(i);
        }
        tl6 tl6Var = this.n;
        if (tl6Var == null || (zm2VarArr = tl6Var.f) == null) {
            return;
        }
        for (zm2 zm2Var : zm2VarArr) {
            zm2Var.setShowSoftInputOnFocusCompat(!p0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        A0();
        if (this.y != 0) {
            return true;
        }
        ov7.e().b(this, ov7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ov7.e().n(this, ov7.p0);
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.b;
        if (t82Var != null) {
            t82Var.f();
        }
        if (this.y != 0 && !p0()) {
            bm.g3(new w68(this, (byte) 6), 200L);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        if (p0()) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                xyb.l(editTextBoldCursor, 30, vxb.f6, null);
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
        if (!r0() || this.y == 0 || bm.R1()) {
            return false;
        }
        Point point = bm.q;
        return point.x < point.y && !bm.D1();
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && this.E) || ((b == 2 || b == 3) && doa.q == 1);
    }

    public final boolean r0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && doa.q == 0);
    }

    public final /* synthetic */ void s0(ly7 ly7Var, int i) {
        int value = ly7Var.getValue();
        if (value == 0) {
            doa.x = 0;
        } else if (value == 1) {
            doa.x = 60;
        } else if (value == 2) {
            doa.x = ov7.W4;
        } else if (value == 3) {
            doa.x = 3600;
        } else if (value == 4) {
            doa.x = 18000;
        }
        this.b.g(i);
        wkc.h(this.currentAccount).u(false);
    }

    public final void t0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fi6.M0(2131751392, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131751391, null);
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.j(fi6.M0(2131751390, null), new rs6(this, (byte) 28));
                deVar.show();
                xyb.X((TextView) deVar.d(-1), vxb.k7, null);
                return;
            }
            if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
                return;
            }
            byte b = 3;
            if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = fi6.M0(2131753786, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    ly7 ly7Var = new ly7(getParentActivity(), null);
                    ly7Var.setMinValue(0);
                    ly7Var.setMaxValue(4);
                    int i2 = doa.x;
                    if (i2 == 0) {
                        ly7Var.setValue(0);
                    } else if (i2 == 60) {
                        ly7Var.setValue(1);
                    } else if (i2 == 300) {
                        ly7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ly7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ly7Var.setValue(4);
                    }
                    ly7Var.setFormatter(new ms7((byte) 24));
                    alertDialog$Builder2.n(ly7Var);
                    alertDialog$Builder2.g(fi6.M0(2131751313, null), new wf((Object) this, (Object) ly7Var, i, (byte) 12));
                    showDialog(deVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                doa.C = !doa.C;
                wkc.h(this.currentAccount).u(false);
                ((tub) view).setChecked(doa.C);
                return;
            }
            if (i == this.O) {
                doa.z = !doa.z;
                wkc.h(this.currentAccount).u(false);
                ((tub) view).setChecked(doa.z);
                ov7.e().k(ov7.p0, Boolean.FALSE);
                if (doa.z) {
                    return;
                }
                dk.r0(this, null, fi6.M0(2131745484, null), null);
                return;
            }
            if (i == this.K) {
                org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean z = !D.V();
                if (D.m != z) {
                    D.m = z;
                    try {
                        org.telegram.ui.Wallet.c.C().getSharedPreferences("gram_wallet", 0).edit().putBoolean("passcode", D.m).apply();
                    } catch (Exception e) {
                        org.telegram.ui.Wallet.c.n("failed to save prefs", e);
                    }
                }
                wkc.h(this.currentAccount).u(false);
                ((tub) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                va vaVar = new va(b, view, U);
                n95 n95Var = D2.c;
                if (n95Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    n95.i.execute(new v71((Object) n95Var, n95Var.l(), z2, (Object) new sm3(vaVar, (byte) 14), (byte) 1));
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
            for (zm2 zm2Var : this.n.f) {
                zm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        bm.D3(r0() ? 10.0f : 4.0f, r0() ? this.n : this.f, new w68(this, (byte) 3));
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
                bm.U3(this.r, true);
                for (zm2 zm2Var : this.n.f) {
                    zm2Var.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                u0();
                this.n.removeCallbacks(this.T);
                this.n.post(new w68(this, (byte) 0));
                return;
            }
            boolean isEmpty = doa.r.isEmpty();
            try {
                doa.v = new byte[16];
                Utilities.b.nextBytes(doa.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(doa.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(doa.v, 0, bArr, bytes.length + 16, 16);
                doa.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                zf4.g(e, true);
            }
            doa.z = true;
            doa.q = this.E ? 1 : 0;
            doa.x();
            this.h.clearFocus();
            bm.w1(this.h);
            for (zm2 zm2Var2 : this.n.f) {
                zm2Var2.clearFocus();
                bm.w1(zm2Var2);
            }
            this.w.setEditText(null);
            n0(new x68(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = doa.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), fi6.a0("TooManyTries", null, 2131743593, fi6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (zm2 zm2Var3 : this.n.f) {
                    zm2Var3.setText("");
                }
                this.h.setText("");
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
                return;
            }
            if (!doa.g(code)) {
                doa.r();
                this.h.setText("");
                for (zm2 zm2Var4 : this.n.f) {
                    zm2Var4.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
                return;
            }
            doa.u = 0;
            doa.x();
            this.h.clearFocus();
            bm.w1(this.h);
            for (zm2 zm2Var5 : this.n.f) {
                zm2Var5.clearFocus();
                bm.w1(zm2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                n0(new w68(this, (byte) 1));
            } else {
                n0(new w68(this, (byte) 2));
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
        this.d.setText(fi6.M0(2131751774, null));
        this.e.setText(bm.V2(fi6.M0(2131747298, null)));
        this.G = r0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (zm2 zm2Var : this.n.f) {
            zm2Var.setText("");
        }
        y0();
        this.F = true;
    }

    public final void x0(boolean z, boolean z2) {
        if (z) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        } else {
            bm.C2(getParentActivity(), this.classGuid);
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
        duration.setInterpolator(z ? f73.f : bw3.e);
        duration.addUpdateListener(new qf6(this, (byte) 10));
        duration.addListener(new dj4((byte) 18, this, z));
        duration.start();
    }

    public final void y0() {
        if (r0()) {
            this.n.f[0].requestFocus();
            if (p0()) {
                return;
            }
            bm.H3(this.n.f[0]);
            return;
        }
        if (q0()) {
            this.h.requestFocus();
            bm.H3(this.h);
        }
    }

    public final void z0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = fi6.M0(2131751070, null);
        } else if (b == 3) {
            charSequence = fi6.M0(2131742746, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = fi6.M0(!this.E ? 2131751666 : 2131751665, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(fi6.M0(2131751070, null), z, false);
        } else if (b == 3) {
            this.e.setText(fi6.M0(2131742746, null));
        } else if (!this.F) {
            this.e.a(fi6.M0(this.E ? 2131751665 : 2131751666, null), z, false);
        }
        if (r0()) {
            bm.W3(this.n, true, 1.0f, true, z);
            bm.W3(this.f, false, 1.0f, true, z);
        } else if (q0()) {
            bm.W3(this.n, false, 1.0f, true, z);
            bm.W3(this.f, true, 1.0f, true, z);
        }
        if (q0()) {
            x68 x68Var = new x68(this, z, b2);
            this.U = x68Var;
            bm.g3(x68Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        x0(p0(), z);
        y0();
    }
}
