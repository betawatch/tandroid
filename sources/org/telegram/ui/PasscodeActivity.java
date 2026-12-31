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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public boolean H;
    public boolean I;
    public String J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public t7 U;
    public boolean V;
    public final o48 W;
    public p48 X;
    public j96 Y;
    public hh4 Z;
    public d79 a;
    private int autoLockRow;
    public st b;
    public rb9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public xte e;
    public m08 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public cj6 n;
    public TextView r;
    public ImageView s;
    public s53 w;
    public ds4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new o48(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e u0() {
        return !oia.q.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0() {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (x0()) {
            for (vk2 vk2Var : this.n.f) {
                vk2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        pm.F3(x0() ? 10.0f : 4.0f, x0() ? this.n : this.f, new o48(this, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0() {
        if (w0() && this.h.getText().length() == 0) {
            A0();
            return;
        }
        String code = x0() ? this.n.getCode() : this.h.getText().toString();
        byte b = this.y;
        Object[] objArr = 0;
        if (b == 1) {
            if (!this.J.equals(code)) {
                pm.W3(this.r, true);
                for (vk2 vk2Var : this.n.f) {
                    vk2Var.setText("");
                }
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                A0();
                this.n.removeCallbacks(this.W);
                this.n.post(new o48(this, (byte) 0));
                return;
            }
            boolean isEmpty = oia.q.isEmpty();
            try {
                oia.u = new byte[16];
                Utilities.b.nextBytes(oia.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(oia.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(oia.u, 0, bArr, bytes.length + 16, 16);
                oia.q = Utilities.f(Utilities.o(length, bArr, 0));
            } catch (Exception e) {
                qe4.g(e, true);
            }
            oia.y = true;
            oia.p = this.H ? 1 : 0;
            oia.z();
            this.h.clearFocus();
            pm.x1(this.h);
            for (vk2 vk2Var2 : this.n.f) {
                vk2Var2.clearFocus();
                pm.x1(vk2Var2);
            }
            this.w.setEditText(null);
            t0(new p48(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = oia.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), rf6.a0("TooManyTries", null, 2131743448, rf6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (vk2 vk2Var3 : this.n.f) {
                    vk2Var3.setText("");
                }
                this.h.setText("");
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                A0();
                return;
            }
            if (!oia.g(code)) {
                oia.r();
                this.h.setText("");
                for (vk2 vk2Var4 : this.n.f) {
                    vk2Var4.setText("");
                }
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                A0();
                return;
            }
            oia.t = 0;
            oia.z();
            this.h.clearFocus();
            pm.x1(this.h);
            for (vk2 vk2Var5 : this.n.f) {
                vk2Var5.clearFocus();
                pm.x1(vk2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                t0(new o48(this, (byte) 1));
            } else {
                t0(new o48(this, (byte) 2));
            }
        }
    }

    public final void C0() {
        if ((this.H && this.h.getText().length() == 0) || (!this.H && this.n.getCode().length() != 4)) {
            A0();
            return;
        }
        t7 t7Var = this.U;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(rf6.M0(2131751738, null));
        this.e.setText(pm.X2(rf6.M0(2131747188, null)));
        this.J = x0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (vk2 vk2Var : this.n.f) {
            vk2Var.setText("");
        }
        E0();
        this.I = true;
    }

    public final void D0(boolean z, boolean z2) {
        if (z) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        } else {
            pm.D2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : pm.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? t43.f : dv3.e);
        duration.addUpdateListener(new c76(this, (byte) 13));
        duration.addListener(new ij4(this, z, (byte) 17));
        duration.start();
    }

    public final void E0() {
        if (x0()) {
            this.n.f[0].requestFocus();
            if (v0()) {
                return;
            }
            pm.J3(this.n.f[0]);
            return;
        }
        if (w0()) {
            this.h.requestFocus();
            pm.J3(this.h);
        }
    }

    public final void F0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = rf6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = rf6.M0(2131742600, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = rf6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(rf6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(rf6.M0(2131742600, null));
        } else if (!this.I) {
            this.e.a(rf6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (x0()) {
            pm.Y3(this.n, true, 1.0f, true, z);
            pm.Y3(this.f, false, 1.0f, true, z);
        } else if (w0()) {
            pm.Y3(this.n, false, 1.0f, true, z);
            pm.Y3(this.f, true, 1.0f, true, z);
        }
        if (w0()) {
            p48 p48Var = new p48(this, z, b2);
            this.X = p48Var;
            pm.i3(p48Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        D0(v0(), z);
        E0();
    }

    public final void H0() {
        this.M = -1;
        this.N = -1;
        this.fingerprintRow = -1;
        this.O = -1;
        this.P = -1;
        this.K = true;
        this.T = 3;
        this.changePasscodeRow = 2;
        try {
            if (new xk0(new wk0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = pm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        int i2 = this.T;
        this.autoLockRow = i2;
        this.T = i2 + 2;
        this.L = i2 + 1;
        if (getMessagesController().r4.D0.f) {
            int i3 = this.T;
            this.M = i3;
            this.T = i3 + 2;
            this.N = i3 + 1;
            if (l85.i(org.telegram.messenger.a.b)) {
                int i4 = this.T;
                this.T = i4 + 1;
                this.O = i4;
            }
            int i5 = this.T;
            this.T = i5 + 1;
            this.P = i5;
        }
        int i6 = this.T;
        this.Q = i6;
        this.R = i6 + 1;
        this.S = i6 + 2;
        this.T = i6 + 4;
        this.disablePasscodeRow = i6 + 3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03dd A[LOOP:0: B:54:0x03db->B:55:0x03dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0167  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        uv5 uv5Var = new uv5(this, (byte) 18);
        poa poaVar = this.simpleActionBar;
        boolean z = false;
        if (poaVar != null) {
            poaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(uv5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(uv5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b = this.y;
        byte b2 = 1;
        if (b == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, g2i.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        l05 l05Var = new l05(this, context, frameLayout, b2);
        byte b3 = 2;
        l05Var.setDelegate(new dx0(this, b3));
        this.fragmentView = l05Var;
        l05Var.addView(frameLayout, g2i.l(1.0f, -1, 0));
        s53 s53Var = new s53(context);
        this.w = s53Var;
        s53Var.setVisibility(v0() ? 0 : 8);
        l05Var.addView(this.w, g2i.o(-1, ws7.G3));
        byte b4 = 10;
        if (b == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(rf6.M0(2131747189, null));
            frameLayout2.setTag(Integer.valueOf(ave.U6));
            rb9 rb9Var = new rb9(context, null);
            this.c = rb9Var;
            rb9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new nt((byte) 10, b2, z));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, g2i.c(-1.0f, -1));
            rb9 rb9Var2 = this.c;
            st stVar = new st((byte) 17, context, (Object) this);
            this.b = stVar;
            rb9Var2.setAdapter(stVar);
            this.c.setOnItemClickListener(new si4(this, (byte) 18));
        } else if (b == 1 || b == 2 || b == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                bwe.h(ave.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                bwe.l(this.actionBar, 1, ave.A6, null);
                bwe.l(this.actionBar, 3, ave.o8, null);
                this.actionBar.setCastShadows(false);
                t6 y = this.actionBar.y();
                if (b == 1) {
                    t7 a = y.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, rf6.M0(2131747185, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new aa2(this, c8Var, b3));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, g2i.c(-1.0f, -1));
            d79 d79Var = new d79(context);
            this.a = d79Var;
            d79Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, ws7.E1, ws7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            d79 d79Var2 = this.a;
            if (!pm.Q1()) {
                Point point = pm.q;
                if (point.x < point.y) {
                    i = 0;
                    d79Var2.setVisibility(i);
                    linearLayout.addView(this.a, g2i.r(ws7.E1, ws7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = ave.A6;
                    bwe.X(textView, i2, null);
                    this.d.setTypeface(pm.o());
                    if (b != 1) {
                        boolean isEmpty = oia.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(rf6.M0(2131751631, null));
                        } else {
                            textView2.setText(rf6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(rf6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, g2i.t(-2, -2, 1, 0, 16, 0, 0));
                    xte xteVar = new xte(context);
                    this.e = xteVar;
                    xteVar.setFactory(new dm3(context, b3));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, g2i.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    bwe.X(textView3, ave.xi, null);
                    textView3.setPadding(pm.M(32.0f), 0, pm.M(32.0f), 0);
                    byte b5 = 16;
                    textView3.setGravity((!w0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new ln6(context, b4));
                    textView3.setVisibility(b != 2 ? 0 : 8);
                    textView3.setText(rf6.M0(2131750511, null));
                    frameLayout2.addView(textView3, g2i.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    c27.r(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    bwe.X(this.r, ave.x6, null);
                    this.r.setText(rf6.M0(2131747184, null));
                    this.r.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                    pm.Y3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    m08 m08Var = new m08(context, null);
                    this.f = m08Var;
                    m08Var.setText(rf6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    bwe.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!rf6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b6 = 6;
                    if (b != 1) {
                        this.I = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.I = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    bwe.v(this.h, ave.f6, null);
                    this.h.setCursorSize(pm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = pm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new au0(this, b5));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, g2i.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    bwe.s(this.s, ave.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = ave.c6;
                    bwe.R(imageView2, ave.d0(getThemedColor(i3), 1, -1), null, bwe.M(i3), getResourceProvider());
                    pm.Y3(this.s, (b == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new m00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new kx5(this, atomicBoolean, (byte) 17));
                    linearLayout2.addView(this.s, g2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, g2i.c(-2.0f, -1));
                    frameLayout3.addView(this.f, g2i.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new u6(this, (byte) 18));
                    this.h.addTextChangedListener(new r48(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new s48((byte) 0));
                    cj6 cj6Var = new cj6((byte) 2, context, this);
                    this.n = cj6Var;
                    cj6Var.b(4, 10);
                    for (vk2 vk2Var : this.n.f) {
                        vk2Var.setShowSoftInputOnFocusCompat(!v0());
                        vk2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        vk2Var.setTextSize(1, 24.0f);
                        vk2Var.addTextChangedListener(new r48(this, (byte) 1));
                        vk2Var.setOnFocusChangeListener(new sz4(this, vk2Var, b2));
                    }
                    frameLayout3.addView(this.n, g2i.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, g2i.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b == 1) {
                        frameLayout2.setTag(Integer.valueOf(ave.X5));
                    }
                    ds4 ds4Var = new ds4(this.resourceProvider, context, false);
                    this.x = ds4Var;
                    c27.r(ds4Var);
                    frameLayout2.addView(this.x, g2i.d(56, 56.0f, (!rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new ln6(this, (byte) 11));
                    m9f m9fVar = new m9f(context);
                    m9fVar.setTransformType(1);
                    m9fVar.setProgress(0.0f);
                    m9fVar.setColor(ave.v0(null, ave.I9, false));
                    m9fVar.setDrawBackground(false);
                    this.x.setContentDescription(rf6.M0(2131747786, null));
                    this.x.addView(m9fVar, g2i.e(56, 56, 17));
                    ds4 ds4Var2 = this.x;
                    ds4Var2.a(ds4Var2);
                    F0();
                }
            }
            i = 8;
            d79Var2.setVisibility(i);
            linearLayout.addView(this.a, g2i.r(ws7.E1, ws7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = ave.A6;
            bwe.X(textView5, i22, null);
            this.d.setTypeface(pm.o());
            if (b != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, g2i.t(-2, -2, 1, 0, 16, 0, 0));
            xte xteVar2 = new xte(context);
            this.e = xteVar2;
            xteVar2.setFactory(new dm3(context, b3));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, g2i.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            bwe.X(textView32, ave.xi, null);
            textView32.setPadding(pm.M(32.0f), 0, pm.M(32.0f), 0);
            byte b52 = 16;
            textView32.setGravity((!w0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new ln6(context, b4));
            textView32.setVisibility(b != 2 ? 0 : 8);
            textView32.setText(rf6.M0(2131750511, null));
            frameLayout2.addView(textView32, g2i.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            c27.r(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            bwe.X(this.r, ave.x6, null);
            this.r.setText(rf6.M0(2131747184, null));
            this.r.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
            pm.Y3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            m08 m08Var2 = new m08(context, null);
            this.f = m08Var2;
            m08Var2.setText(rf6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            bwe.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!rf6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b62 = 6;
            if (b != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            bwe.v(this.h, ave.f6, null);
            this.h.setCursorSize(pm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = pm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new au0(this, b52));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, g2i.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            bwe.s(this.s, ave.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = ave.c6;
            bwe.R(imageView22, ave.d0(getThemedColor(i32), 1, -1), null, bwe.M(i32), getResourceProvider());
            pm.Y3(this.s, (b == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new m00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new kx5(this, atomicBoolean2, (byte) 17));
            linearLayout22.addView(this.s, g2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, g2i.c(-2.0f, -1));
            frameLayout3.addView(this.f, g2i.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new u6(this, (byte) 18));
            this.h.addTextChangedListener(new r48(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new s48((byte) 0));
            cj6 cj6Var2 = new cj6((byte) 2, context, this);
            this.n = cj6Var2;
            cj6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, g2i.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, g2i.t(-1, -2, 1, 0, 32, 0, 72));
            if (b == 1) {
            }
            ds4 ds4Var3 = new ds4(this.resourceProvider, context, false);
            this.x = ds4Var3;
            c27.r(ds4Var3);
            frameLayout2.addView(this.x, g2i.d(56, 56.0f, (!rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new ln6(this, (byte) 11));
            m9f m9fVar2 = new m9f(context);
            m9fVar2.setTransformType(1);
            m9fVar2.setProgress(0.0f);
            m9fVar2.setColor(ave.v0(null, ave.I9, false));
            m9fVar2.setDrawBackground(false);
            this.x.setContentDescription(rf6.M0(2131747786, null));
            this.x.addView(m9fVar2, g2i.e(56, 56, 17));
            ds4 ds4Var22 = this.x;
            ds4Var22.a(ds4Var22);
            F0();
        }
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                st stVar = this.b;
                if (stVar != null) {
                    stVar.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        if (this.y != 0) {
            arrayList.add(new dwe(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        }
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A8));
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.y8));
        arrayList.add(new dwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.z8));
        arrayList.add(new dwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x6));
        arrayList.add(new dwe(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
        arrayList.add(new dwe(this.c, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.c, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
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

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        vk2[] vk2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        D0(v0(), false);
        d79 d79Var = this.a;
        if (d79Var != null) {
            if (!pm.Q1()) {
                Point point = pm.q;
                if (point.x < point.y) {
                    i = 0;
                    d79Var.setVisibility(i);
                }
            }
            i = 8;
            d79Var.setVisibility(i);
        }
        cj6 cj6Var = this.n;
        if (cj6Var == null || (vk2VarArr = cj6Var.f) == null) {
            return;
        }
        for (vk2 vk2Var : vk2VarArr) {
            vk2Var.setShowSoftInputOnFocusCompat(!v0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        ws7.e().b(this, ws7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ws7.e().n(this, ws7.p0);
        }
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pm.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
        if (this.y != 0 && !v0()) {
            pm.i3(new o48(this, (byte) 6), 200L);
        }
        pm.a3(getParentActivity(), this.classGuid);
        if (v0()) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                bwe.l(editTextBoldCursor, 30, ave.f6, null);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.y == 0) {
            return;
        }
        E0();
    }

    public final void t0(Runnable runnable) {
        if (!x0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            cj6 cj6Var = this.n;
            vk2[] vk2VarArr = cj6Var.f;
            if (i >= vk2VarArr.length) {
                cj6Var.postDelayed(new dr7(this, runnable, (byte) 21), (vk2VarArr.length * 75) + 350);
                return;
            } else {
                vk2 vk2Var = vk2VarArr[i];
                vk2Var.postDelayed(new q48(vk2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final boolean v0() {
        if (!x0() || this.y == 0 || pm.S1()) {
            return false;
        }
        Point point = pm.q;
        return point.x < point.y && !pm.E1();
    }

    public final boolean w0() {
        byte b = this.y;
        return (b == 1 && this.H) || ((b == 2 || b == 3) && oia.p == 1);
    }

    public final boolean x0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && oia.p == 0);
    }

    public final /* synthetic */ void y0(vv7 vv7Var, int i) {
        int value = vv7Var.getValue();
        if (value == 0) {
            oia.w = 0;
        } else if (value == 1) {
            oia.w = 60;
        } else if (value == 2) {
            oia.w = ws7.W4;
        } else if (value == 3) {
            oia.w = 3600;
        } else if (value == 4) {
            oia.w = 18000;
        }
        this.b.g(i);
        zhf.h(this.currentAccount).u(false);
    }

    public final void z0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131751356, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131751355, null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131751354, null), new kv7(this, (byte) 8));
                bfVar.show();
                bwe.X((TextView) bfVar.d(-1), ave.k7, null);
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
                    String M02 = rf6.M0(2131753754, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    vv7 vv7Var = new vv7(getParentActivity(), null);
                    vv7Var.setMinValue(0);
                    vv7Var.setMaxValue(4);
                    int i2 = oia.w;
                    if (i2 == 0) {
                        vv7Var.setValue(0);
                    } else if (i2 == 60) {
                        vv7Var.setValue(1);
                    } else if (i2 == 300) {
                        vv7Var.setValue(2);
                    } else if (i2 == 3600) {
                        vv7Var.setValue(3);
                    } else if (i2 == 18000) {
                        vv7Var.setValue(4);
                    }
                    vv7Var.setFormatter(new xi7((byte) 28));
                    alertDialog$Builder2.n(vv7Var);
                    alertDialog$Builder2.g(rf6.M0(2131751277, null), new ug((Object) this, (Object) vv7Var, i, (byte) 12));
                    showDialog(bfVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                oia.B = !oia.B;
                zhf.h(this.currentAccount).u(false);
                ((vre) view).setChecked(oia.B);
                return;
            }
            if (i == this.R) {
                oia.y = !oia.y;
                zhf.h(this.currentAccount).u(false);
                ((vre) view).setChecked(oia.y);
                ws7.e().k(ws7.p0, Boolean.FALSE);
                if (oia.y) {
                    return;
                }
                sk.r0(this, null, rf6.M0(2131745373, null), null);
                return;
            }
            if (i == this.N) {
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
                zhf.h(this.currentAccount).u(false);
                ((vre) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(view, X, b);
                l85 l85Var = F2.c;
                if (l85Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    l85.i.execute(new q71((Object) l85Var, l85Var.l(), z2, (Object) new ol3(vaVar, (byte) 14), (byte) 1));
                }
            }
        }
    }
}
