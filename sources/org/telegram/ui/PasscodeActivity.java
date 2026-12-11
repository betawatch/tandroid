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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements nu7 {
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
    public final v58 T;
    public w58 U;
    public pb6 V;
    public ci4 W;
    public ca9 a;
    private int autoLockRow;
    public t82 b;
    public ye9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public gvb e;
    public r18 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public xk6 n;
    public TextView r;
    public ImageView s;
    public r73 w;
    public gt4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new v58(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e o0() {
        return !uma.r.isEmpty() ? new PasscodeActivity(2) : new w8(6);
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
                Typeface typeface = am.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            lf4.g(th, true);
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
            if (w85.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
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
        px5 px5Var = new px5(this, b);
        qta qtaVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        if (qtaVar != null) {
            qtaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(px5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(px5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        byte b4 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, b1f.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        y58 y58Var = new y58(this, context, frameLayout);
        byte b5 = 2;
        y58Var.setDelegate(new gx0(this, b5));
        this.fragmentView = y58Var;
        y58Var.addView(frameLayout, b1f.l(1.0f, -1, 0));
        r73 r73Var = new r73(context);
        this.w = r73Var;
        r73Var.setVisibility(p0() ? 0 : 8);
        y58Var.addView(this.w, b1f.o(-1, ru7.G3));
        if (b3 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(jh6.M0(2131747315, null));
            frameLayout2.setTag(Integer.valueOf(jwb.a7));
            ye9 ye9Var = new ye9(context, null);
            this.c = ye9Var;
            ye9Var.y1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new xs((byte) 10, b4, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, b1f.c(-1.0f, -1));
            ye9 ye9Var2 = this.c;
            t82 t82Var = new t82(this, context, (byte) 8);
            this.b = t82Var;
            ye9Var2.setAdapter(t82Var);
            this.c.setOnItemClickListener(new lk4(this, (byte) 17));
        } else if (b3 == 1 || b3 == 2 || b3 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                hxb.h(jwb.d6, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                hxb.l(this.actionBar, 1, jwb.G6, null);
                hxb.l(this.actionBar, 3, jwb.u8, null);
                this.actionBar.setCastShadows(false);
                s6 x = this.actionBar.x();
                if (b3 == 1) {
                    t7 a = x.a(0, R.drawable.ic_ab_other);
                    this.R = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, jh6.M0(2131747311, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new z58(this, c8Var, b2));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, b1f.c(-1.0f, -1));
            ca9 ca9Var = new ca9(context);
            this.a = ca9Var;
            ca9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, ru7.E1, ru7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            ca9 ca9Var2 = this.a;
            if (!am.P1()) {
                Point point = am.q;
                if (point.x < point.y) {
                    i = 0;
                    ca9Var2.setVisibility(i);
                    linearLayout.addView(this.a, b1f.r(ru7.E1, ru7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = jwb.G6;
                    hxb.X(textView, i2, null);
                    this.d.setTypeface(am.o());
                    if (b3 != 1) {
                        boolean isEmpty = uma.r.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(jh6.M0(2131751667, null));
                        } else {
                            textView2.setText(jh6.M0(2131751078, null));
                        }
                    } else {
                        this.d.setText(jh6.M0(2131751071, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, b1f.t(-2, -2, 1, 0, 16, 0, 0));
                    gvb gvbVar = new gvb(context);
                    this.e = gvbVar;
                    gvbVar.setFactory(new vm3(context, b5));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, b1f.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    hxb.X(textView3, jwb.Di, null);
                    textView3.setPadding(am.M(32.0f), 0, am.M(32.0f), 0);
                    textView3.setGravity((!q0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new fb7(context, (byte) 7));
                    textView3.setVisibility(b3 != 2 ? 0 : 8);
                    textView3.setText(jh6.M0(2131750547, null));
                    frameLayout2.addView(textView3, b1f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    op9.d(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    hxb.X(this.r, jwb.D6, null);
                    this.r.setText(jh6.M0(2131747310, null));
                    this.r.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
                    am.W3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    r18 r18Var = new r18(context, null);
                    this.f = r18Var;
                    r18Var.setText(jh6.M0(2131751075, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    hxb.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!jh6.a0 ? 5 : 3);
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
                    hxb.v(this.h, jwb.l6, null);
                    this.h.setCursorSize(am.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = am.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new cu0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, b1f.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    hxb.s(this.s, jwb.H6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = jwb.i6;
                    hxb.R(imageView2, jwb.f0(getThemedColor(i3), 1, -1), null, hxb.M(i3), getResourceProvider());
                    am.W3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new a00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new gx5(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, b1f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, b1f.c(-2.0f, -1));
                    frameLayout3.addView(this.f, b1f.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 17));
                    this.h.addTextChangedListener(new a68(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new b68((byte) 0));
                    xk6 xk6Var = new xk6((byte) 2, context, this);
                    this.n = xk6Var;
                    xk6Var.b(4, 10);
                    for (nm2 nm2Var : this.n.f) {
                        nm2Var.setShowSoftInputOnFocusCompat(!p0());
                        nm2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        nm2Var.setTextSize(1, 24.0f);
                        nm2Var.addTextChangedListener(new a68(this, (byte) 1));
                        nm2Var.setOnFocusChangeListener(new l05(this, nm2Var, b4));
                    }
                    frameLayout3.addView(this.n, b1f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, b1f.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b3 == 1) {
                        frameLayout2.setTag(Integer.valueOf(jwb.d6));
                    }
                    gt4 gt4Var = new gt4(this.resourceProvider, context, false);
                    this.x = gt4Var;
                    op9.d(gt4Var);
                    frameLayout2.addView(this.x, b1f.d(56, 56.0f, (!jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new fb7(this, (byte) 8));
                    cbc cbcVar = new cbc(context);
                    cbcVar.setTransformType(1);
                    cbcVar.setProgress(0.0f);
                    cbcVar.setColor(jwb.x0(null, jwb.O9, false));
                    cbcVar.setDrawBackground(false);
                    this.x.setContentDescription(jh6.M0(2131747912, null));
                    this.x.addView(cbcVar, b1f.e(56, 56, 17));
                    gt4 gt4Var2 = this.x;
                    gt4Var2.a(gt4Var2);
                    z0();
                }
            }
            i = 8;
            ca9Var2.setVisibility(i);
            linearLayout.addView(this.a, b1f.r(ru7.E1, ru7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = jwb.G6;
            hxb.X(textView5, i22, null);
            this.d.setTypeface(am.o());
            if (b3 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, b1f.t(-2, -2, 1, 0, 16, 0, 0));
            gvb gvbVar2 = new gvb(context);
            this.e = gvbVar2;
            gvbVar2.setFactory(new vm3(context, b5));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, b1f.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            hxb.X(textView32, jwb.Di, null);
            textView32.setPadding(am.M(32.0f), 0, am.M(32.0f), 0);
            textView32.setGravity((!q0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new fb7(context, (byte) 7));
            textView32.setVisibility(b3 != 2 ? 0 : 8);
            textView32.setText(jh6.M0(2131750547, null));
            frameLayout2.addView(textView32, b1f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            op9.d(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            hxb.X(this.r, jwb.D6, null);
            this.r.setText(jh6.M0(2131747310, null));
            this.r.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
            am.W3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            r18 r18Var2 = new r18(context, null);
            this.f = r18Var2;
            r18Var2.setText(jh6.M0(2131751075, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            hxb.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!jh6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b62 = 6;
            if (b3 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            hxb.v(this.h, jwb.l6, null);
            this.h.setCursorSize(am.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = am.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new cu0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, b1f.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            hxb.s(this.s, jwb.H6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = jwb.i6;
            hxb.R(imageView22, jwb.f0(getThemedColor(i32), 1, -1), null, hxb.M(i32), getResourceProvider());
            am.W3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new a00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new gx5(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, b1f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, b1f.c(-2.0f, -1));
            frameLayout3.addView(this.f, b1f.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 17));
            this.h.addTextChangedListener(new a68(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new b68((byte) 0));
            xk6 xk6Var2 = new xk6((byte) 2, context, this);
            this.n = xk6Var2;
            xk6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, b1f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, b1f.t(-1, -2, 1, 0, 32, 0, 72));
            if (b3 == 1) {
            }
            gt4 gt4Var3 = new gt4(this.resourceProvider, context, false);
            this.x = gt4Var3;
            op9.d(gt4Var3);
            frameLayout2.addView(this.x, b1f.d(56, 56.0f, (!jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new fb7(this, (byte) 8));
            cbc cbcVar2 = new cbc(context);
            cbcVar2.setTransformType(1);
            cbcVar2.setProgress(0.0f);
            cbcVar2.setColor(jwb.x0(null, jwb.O9, false));
            cbcVar2.setDrawBackground(false);
            this.x.setContentDescription(jh6.M0(2131747912, null));
            this.x.addView(cbcVar2, b1f.e(56, 56, 17));
            gt4 gt4Var22 = this.x;
            gt4Var22.a(gt4Var22);
            z0();
        }
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.p0) {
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
    public final ye9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        if (this.y != 0) {
            arrayList.add(new jxb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
        }
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G8));
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F8));
        arrayList.add(new jxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D6));
        arrayList.add(new jxb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
        arrayList.add(new jxb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l6));
        arrayList.add(new jxb(this.c, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.c, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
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
            xk6 xk6Var = this.n;
            nm2[] nm2VarArr = xk6Var.f;
            if (i >= nm2VarArr.length) {
                xk6Var.postDelayed(new m38(this, runnable, (byte) 3), (nm2VarArr.length * 75) + 350);
                return;
            } else {
                nm2 nm2Var = nm2VarArr[i];
                nm2Var.postDelayed(new x58(nm2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        nm2[] nm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        x0(p0(), false);
        ca9 ca9Var = this.a;
        if (ca9Var != null) {
            if (!am.P1()) {
                Point point = am.q;
                if (point.x < point.y) {
                    i = 0;
                    ca9Var.setVisibility(i);
                }
            }
            i = 8;
            ca9Var.setVisibility(i);
        }
        xk6 xk6Var = this.n;
        if (xk6Var == null || (nm2VarArr = xk6Var.f) == null) {
            return;
        }
        for (nm2 nm2Var : nm2VarArr) {
            nm2Var.setShowSoftInputOnFocusCompat(!p0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        A0();
        if (this.y != 0) {
            return true;
        }
        ru7.e().b(this, ru7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ru7.e().n(this, ru7.p0);
        }
        am.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        am.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.b;
        if (t82Var != null) {
            t82Var.f();
        }
        if (this.y != 0 && !p0()) {
            am.g3(new v58(this, (byte) 6), 200L);
        }
        am.Y2(getParentActivity(), this.classGuid);
        if (p0()) {
            am.w1(this.fragmentView);
            am.Z2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                hxb.l(editTextBoldCursor, 30, jwb.l6, null);
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
        if (!r0() || this.y == 0 || am.R1()) {
            return false;
        }
        Point point = am.q;
        return point.x < point.y && !am.D1();
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && this.E) || ((b == 2 || b == 3) && uma.q == 1);
    }

    public final boolean r0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && uma.q == 0);
    }

    public final /* synthetic */ void s0(ox7 ox7Var, int i) {
        int value = ox7Var.getValue();
        if (value == 0) {
            uma.x = 0;
        } else if (value == 1) {
            uma.x = 60;
        } else if (value == 2) {
            uma.x = ru7.W4;
        } else if (value == 3) {
            uma.x = 3600;
        } else if (value == 4) {
            uma.x = 18000;
        }
        this.b.g(i);
        djc.h(this.currentAccount).u(false);
    }

    public final void t0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = jh6.M0(2131751392, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131751391, null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131751390, null), new cp6(this, (byte) 29));
                ceVar.show();
                hxb.X((TextView) ceVar.d(-1), jwb.q7, null);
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
                    String M02 = jh6.M0(2131753786, null);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.S = M02;
                    ox7 ox7Var = new ox7(getParentActivity(), null);
                    ox7Var.setMinValue(0);
                    ox7Var.setMaxValue(4);
                    int i2 = uma.x;
                    if (i2 == 0) {
                        ox7Var.setValue(0);
                    } else if (i2 == 60) {
                        ox7Var.setValue(1);
                    } else if (i2 == 300) {
                        ox7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ox7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ox7Var.setValue(4);
                    }
                    ox7Var.setFormatter(new mt7((byte) 23));
                    alertDialog$Builder2.n(ox7Var);
                    alertDialog$Builder2.g(jh6.M0(2131751313, null), new vf((Object) this, (Object) ox7Var, i, (byte) 12));
                    showDialog(ceVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                uma.C = !uma.C;
                djc.h(this.currentAccount).u(false);
                ((ftb) view).setChecked(uma.C);
                return;
            }
            if (i == this.O) {
                uma.z = !uma.z;
                djc.h(this.currentAccount).u(false);
                ((ftb) view).setChecked(uma.z);
                ru7.e().k(ru7.p0, Boolean.FALSE);
                if (uma.z) {
                    return;
                }
                ck.r0(this, null, jh6.M0(2131745500, null), null);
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
                djc.h(this.currentAccount).u(false);
                ((ftb) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                ua uaVar = new ua(b, view, U);
                w85 w85Var = D2.c;
                if (w85Var == null) {
                    uaVar.a(Boolean.FALSE);
                } else {
                    w85.i.execute(new s71((Object) w85Var, w85Var.l(), z2, (Object) new fm3(uaVar, (byte) 13), (byte) 1));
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
            for (nm2 nm2Var : this.n.f) {
                nm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        am.D3(r0() ? 10.0f : 4.0f, r0() ? this.n : this.f, new v58(this, (byte) 3));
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
                am.U3(this.r, true);
                for (nm2 nm2Var : this.n.f) {
                    nm2Var.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                u0();
                this.n.removeCallbacks(this.T);
                this.n.post(new v58(this, (byte) 0));
                return;
            }
            boolean isEmpty = uma.r.isEmpty();
            try {
                uma.v = new byte[16];
                Utilities.b.nextBytes(uma.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(uma.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(uma.v, 0, bArr, bytes.length + 16, 16);
                uma.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                lf4.g(e, true);
            }
            uma.z = true;
            uma.q = this.E ? 1 : 0;
            uma.x();
            this.h.clearFocus();
            am.w1(this.h);
            for (nm2 nm2Var2 : this.n.f) {
                nm2Var2.clearFocus();
                am.w1(nm2Var2);
            }
            this.w.setEditText(null);
            n0(new w58(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = uma.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), jh6.a0("TooManyTries", null, 2131743609, jh6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (nm2 nm2Var3 : this.n.f) {
                    nm2Var3.setText("");
                }
                this.h.setText("");
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
                return;
            }
            if (!uma.g(code)) {
                uma.r();
                this.h.setText("");
                for (nm2 nm2Var4 : this.n.f) {
                    nm2Var4.setText("");
                }
                if (r0()) {
                    this.n.f[0].requestFocus();
                }
                u0();
                return;
            }
            uma.u = 0;
            uma.x();
            this.h.clearFocus();
            am.w1(this.h);
            for (nm2 nm2Var5 : this.n.f) {
                nm2Var5.clearFocus();
                am.w1(nm2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                n0(new v58(this, (byte) 1));
            } else {
                n0(new v58(this, (byte) 2));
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
        this.d.setText(jh6.M0(2131751774, null));
        this.e.setText(am.V2(jh6.M0(2131747314, null)));
        this.G = r0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (nm2 nm2Var : this.n.f) {
            nm2Var.setText("");
        }
        y0();
        this.F = true;
    }

    public final void x0(boolean z, boolean z2) {
        if (z) {
            am.w1(this.fragmentView);
            am.Z2(getParentActivity(), this.classGuid);
        } else {
            am.C2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : am.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? r63.f : nv3.e);
        duration.addUpdateListener(new ue6(this, (byte) 9));
        duration.addListener(new ri4((byte) 18, this, z));
        duration.start();
    }

    public final void y0() {
        if (r0()) {
            this.n.f[0].requestFocus();
            if (p0()) {
                return;
            }
            am.H3(this.n.f[0]);
            return;
        }
        if (q0()) {
            this.h.requestFocus();
            am.H3(this.h);
        }
    }

    public final void z0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = jh6.M0(2131751070, null);
        } else if (b == 3) {
            charSequence = jh6.M0(2131742763, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = jh6.M0(!this.E ? 2131751666 : 2131751665, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(jh6.M0(2131751070, null), z, false);
        } else if (b == 3) {
            this.e.setText(jh6.M0(2131742763, null));
        } else if (!this.F) {
            this.e.a(jh6.M0(this.E ? 2131751665 : 2131751666, null), z, false);
        }
        if (r0()) {
            am.W3(this.n, true, 1.0f, true, z);
            am.W3(this.f, false, 1.0f, true, z);
        } else if (q0()) {
            am.W3(this.n, false, 1.0f, true, z);
            am.W3(this.f, true, 1.0f, true, z);
        }
        if (q0()) {
            w58 w58Var = new w58(this, z, b2);
            this.U = w58Var;
            am.g3(w58Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        x0(p0(), z);
        y0();
    }
}
