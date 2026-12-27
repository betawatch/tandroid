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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements a38 {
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
    public final af8 W;
    public bf8 X;
    public xi6 Y;
    public en4 Z;
    public tj9 a;
    private int autoLockRow;
    public ma2 b;
    public oo9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public lqd e;
    public wa8 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public gs6 n;
    public TextView r;
    public ImageView s;
    public da3 w;
    public qy4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new af8(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        return !pxa.q.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 4;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131751356, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131751355, null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131751354, null), new ha8(this, b));
                dfVar.show();
                qsd.X((TextView) dfVar.d(-1), ord.k7, null);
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
                    String M02 = qo6.M0(2131753754, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    c68 c68Var = new c68(getParentActivity(), null);
                    c68Var.setMinValue(0);
                    c68Var.setMaxValue(4);
                    int i2 = pxa.w;
                    if (i2 == 0) {
                        c68Var.setValue(0);
                    } else if (i2 == 60) {
                        c68Var.setValue(1);
                    } else if (i2 == 300) {
                        c68Var.setValue(2);
                    } else if (i2 == 3600) {
                        c68Var.setValue(3);
                    } else if (i2 == 18000) {
                        c68Var.setValue(4);
                    }
                    c68Var.setFormatter(new bt7((byte) 29));
                    alertDialog$Builder2.n(c68Var);
                    alertDialog$Builder2.g(qo6.M0(2131751277, null), new wg((Object) this, (Object) c68Var, i, (byte) 12));
                    showDialog(dfVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                pxa.B = !pxa.B;
                mfe.h(this.currentAccount).u(false);
                ((lod) view).setChecked(pxa.B);
                return;
            }
            if (i == this.R) {
                pxa.y = !pxa.y;
                mfe.h(this.currentAccount).u(false);
                ((lod) view).setChecked(pxa.y);
                e38.e().k(e38.p0, Boolean.FALSE);
                if (pxa.y) {
                    return;
                }
                dl.r0(this, null, qo6.M0(2131745406, null), null);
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
                mfe.h(this.currentAccount).u(false);
                ((lod) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(b2, view, X);
                hf5 hf5Var = F2.c;
                if (hf5Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    hf5.i.execute(new g91((Object) hf5Var, hf5Var.l(), z2, (Object) new eq3(vaVar, (byte) 14), (byte) 1));
                }
            }
        }
    }

    public final void B0() {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (y0()) {
            for (wo2 wo2Var : this.n.f) {
                wo2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        an.F3(y0() ? 10.0f : 4.0f, y0() ? this.n : this.f, new af8(this, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0() {
        if (x0() && this.h.getText().length() == 0) {
            B0();
            return;
        }
        String code = y0() ? this.n.getCode() : this.h.getText().toString();
        byte b = this.y;
        Object[] objArr = 0;
        if (b == 1) {
            if (!this.J.equals(code)) {
                an.W3(this.r, true);
                for (wo2 wo2Var : this.n.f) {
                    wo2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new af8(this, (byte) 0));
                return;
            }
            boolean isEmpty = pxa.q.isEmpty();
            try {
                pxa.u = new byte[16];
                Utilities.b.nextBytes(pxa.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(pxa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(pxa.u, 0, bArr, bytes.length + 16, 16);
                pxa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                mk4.g(e, true);
            }
            pxa.y = true;
            pxa.p = this.H ? 1 : 0;
            pxa.z();
            this.h.clearFocus();
            an.x1(this.h);
            for (wo2 wo2Var2 : this.n.f) {
                wo2Var2.clearFocus();
                an.x1(wo2Var2);
            }
            this.w.setEditText(null);
            u0(new bf8(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = pxa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), qo6.a0("TooManyTries", null, 2131743484, qo6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (wo2 wo2Var3 : this.n.f) {
                    wo2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!pxa.g(code)) {
                pxa.r();
                this.h.setText("");
                for (wo2 wo2Var4 : this.n.f) {
                    wo2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            pxa.t = 0;
            pxa.z();
            this.h.clearFocus();
            an.x1(this.h);
            for (wo2 wo2Var5 : this.n.f) {
                wo2Var5.clearFocus();
                an.x1(wo2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                u0(new af8(this, (byte) 1));
            } else {
                u0(new af8(this, (byte) 2));
            }
        }
    }

    public final void D0() {
        if ((this.H && this.h.getText().length() == 0) || (!this.H && this.n.getCode().length() != 4)) {
            B0();
            return;
        }
        t7 t7Var = this.U;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(qo6.M0(2131751738, null));
        this.e.setText(an.X2(qo6.M0(2131747221, null)));
        this.J = y0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (wo2 wo2Var : this.n.f) {
            wo2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
        if (z) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
        } else {
            an.D2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : an.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? d93.f : tz3.e);
        duration.addUpdateListener(new lg6(this, (byte) 13));
        duration.addListener(new pp4((byte) 17, this, z));
        duration.start();
    }

    public final void F0() {
        if (y0()) {
            this.n.f[0].requestFocus();
            if (w0()) {
                return;
            }
            an.J3(this.n.f[0]);
            return;
        }
        if (x0()) {
            this.h.requestFocus();
            an.J3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = qo6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = qo6.M0(2131742637, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = qo6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(qo6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(qo6.M0(2131742637, null));
        } else if (!this.I) {
            this.e.a(qo6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (y0()) {
            an.Y3(this.n, true, 1.0f, true, z);
            an.Y3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            an.Y3(this.n, false, 1.0f, true, z);
            an.Y3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            bf8 bf8Var = new bf8(this, z, b2);
            this.X = bf8Var;
            an.i3(bf8Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        E0(w0(), z);
        F0();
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
            if (new xl0(new wl0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = an.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            mk4.g(th, true);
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
            if (hf5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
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
        t46 t46Var = new t46(this, (byte) 17);
        n4b n4bVar = this.simpleActionBar;
        byte b = 0;
        boolean z = false;
        if (n4bVar != null) {
            n4bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(t46Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(t46Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b2 = this.y;
        byte b3 = 1;
        if (b2 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, tzg.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        df8 df8Var = new df8(this, context, frameLayout);
        byte b4 = 2;
        df8Var.setDelegate(new oy0(this, b4));
        this.fragmentView = df8Var;
        df8Var.addView(frameLayout, tzg.l(1.0f, -1, 0));
        da3 da3Var = new da3(context);
        this.w = da3Var;
        da3Var.setVisibility(w0() ? 0 : 8);
        df8Var.addView(this.w, tzg.o(-1, e38.G3));
        byte b5 = 10;
        if (b2 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(qo6.M0(2131747222, null));
            frameLayout2.setTag(Integer.valueOf(ord.U6));
            oo9 oo9Var = new oo9(context, null);
            this.c = oo9Var;
            oo9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new yt((byte) 10, b3, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, tzg.c(-1.0f, -1));
            oo9 oo9Var2 = this.c;
            ma2 ma2Var = new ma2(this, context, (byte) 8);
            this.b = ma2Var;
            oo9Var2.setAdapter(ma2Var);
            this.c.setOnItemClickListener(new uo4(this, (byte) 18));
        } else if (b2 == 1 || b2 == 2 || b2 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                qsd.h(ord.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                qsd.l(this.actionBar, 1, ord.A6, null);
                qsd.l(this.actionBar, 3, ord.o8, null);
                this.actionBar.setCastShadows(false);
                s6 y = this.actionBar.y();
                if (b2 == 1) {
                    t7 a = y.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, qo6.M0(2131747218, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new ef8(this, c8Var, b));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, tzg.c(-1.0f, -1));
            tj9 tj9Var = new tj9(context);
            this.a = tj9Var;
            tj9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, e38.E1, e38.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            tj9 tj9Var2 = this.a;
            if (!an.Q1()) {
                Point point = an.q;
                if (point.x < point.y) {
                    i = 0;
                    tj9Var2.setVisibility(i);
                    linearLayout.addView(this.a, tzg.r(e38.E1, e38.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = ord.A6;
                    qsd.X(textView, i2, null);
                    this.d.setTypeface(an.o());
                    if (b2 != 1) {
                        boolean isEmpty = pxa.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(qo6.M0(2131751631, null));
                        } else {
                            textView2.setText(qo6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(qo6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, tzg.t(-2, -2, 1, 0, 16, 0, 0));
                    lqd lqdVar = new lqd(context);
                    this.e = lqdVar;
                    lqdVar.setFactory(new uq3(context, b4));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, tzg.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    qsd.X(textView3, ord.xi, null);
                    textView3.setPadding(an.M(32.0f), 0, an.M(32.0f), 0);
                    byte b6 = 16;
                    textView3.setGravity((!x0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new pw6(context, b5));
                    textView3.setVisibility(b2 != 2 ? 0 : 8);
                    textView3.setText(qo6.M0(2131750511, null));
                    frameLayout2.addView(textView3, tzg.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    sh8.o(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    qsd.X(this.r, ord.x6, null);
                    this.r.setText(qo6.M0(2131747217, null));
                    this.r.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
                    an.Y3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    wa8 wa8Var = new wa8(context, null);
                    this.f = wa8Var;
                    wa8Var.setText(qo6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    qsd.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!qo6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b7 = 6;
                    if (b2 != 1) {
                        this.I = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.I = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    qsd.v(this.h, ord.f6, null);
                    this.h.setCursorSize(an.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = an.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new lv0(this, b6));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, tzg.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    qsd.s(this.s, ord.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = ord.c6;
                    qsd.R(imageView2, ord.d0(getThemedColor(i3), 1, -1), null, qsd.M(i3), getResourceProvider());
                    an.Y3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new f10(this, atomicBoolean, b7));
                    this.s.setOnClickListener(new j46(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, tzg.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, tzg.c(-2.0f, -1));
                    frameLayout3.addView(this.f, tzg.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 18));
                    this.h.addTextChangedListener(new ff8(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new gf8((byte) 0));
                    gs6 gs6Var = new gs6((byte) 2, context, this);
                    this.n = gs6Var;
                    gs6Var.b(4, 10);
                    for (wo2 wo2Var : this.n.f) {
                        wo2Var.setShowSoftInputOnFocusCompat(!w0());
                        wo2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        wo2Var.setTextSize(1, 24.0f);
                        wo2Var.addTextChangedListener(new ff8(this, (byte) 1));
                        wo2Var.setOnFocusChangeListener(new i65(this, wo2Var, b3));
                    }
                    frameLayout3.addView(this.n, tzg.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, tzg.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b2 == 1) {
                        frameLayout2.setTag(Integer.valueOf(ord.X5));
                    }
                    qy4 qy4Var = new qy4(this.resourceProvider, context, false);
                    this.x = qy4Var;
                    sh8.o(qy4Var);
                    frameLayout2.addView(this.x, tzg.d(56, 56.0f, (!qo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new pw6(this, (byte) 11));
                    x6e x6eVar = new x6e(context);
                    x6eVar.setTransformType(1);
                    x6eVar.setProgress(0.0f);
                    x6eVar.setColor(ord.v0(null, ord.I9, false));
                    x6eVar.setDrawBackground(false);
                    this.x.setContentDescription(qo6.M0(2131747819, null));
                    this.x.addView(x6eVar, tzg.e(56, 56, 17));
                    qy4 qy4Var2 = this.x;
                    qy4Var2.a(qy4Var2);
                    G0();
                }
            }
            i = 8;
            tj9Var2.setVisibility(i);
            linearLayout.addView(this.a, tzg.r(e38.E1, e38.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = ord.A6;
            qsd.X(textView5, i22, null);
            this.d.setTypeface(an.o());
            if (b2 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, tzg.t(-2, -2, 1, 0, 16, 0, 0));
            lqd lqdVar2 = new lqd(context);
            this.e = lqdVar2;
            lqdVar2.setFactory(new uq3(context, b4));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, tzg.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            qsd.X(textView32, ord.xi, null);
            textView32.setPadding(an.M(32.0f), 0, an.M(32.0f), 0);
            byte b62 = 16;
            textView32.setGravity((!x0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new pw6(context, b5));
            textView32.setVisibility(b2 != 2 ? 0 : 8);
            textView32.setText(qo6.M0(2131750511, null));
            frameLayout2.addView(textView32, tzg.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            sh8.o(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            qsd.X(this.r, ord.x6, null);
            this.r.setText(qo6.M0(2131747217, null));
            this.r.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
            an.Y3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            wa8 wa8Var2 = new wa8(context, null);
            this.f = wa8Var2;
            wa8Var2.setText(qo6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            qsd.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!qo6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b72 = 6;
            if (b2 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            qsd.v(this.h, ord.f6, null);
            this.h.setCursorSize(an.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = an.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new lv0(this, b62));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, tzg.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            qsd.s(this.s, ord.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = ord.c6;
            qsd.R(imageView22, ord.d0(getThemedColor(i32), 1, -1), null, qsd.M(i32), getResourceProvider());
            an.Y3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new f10(this, atomicBoolean2, b72));
            this.s.setOnClickListener(new j46(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, tzg.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, tzg.c(-2.0f, -1));
            frameLayout3.addView(this.f, tzg.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 18));
            this.h.addTextChangedListener(new ff8(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new gf8((byte) 0));
            gs6 gs6Var2 = new gs6((byte) 2, context, this);
            this.n = gs6Var2;
            gs6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, tzg.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, tzg.t(-1, -2, 1, 0, 32, 0, 72));
            if (b2 == 1) {
            }
            qy4 qy4Var3 = new qy4(this.resourceProvider, context, false);
            this.x = qy4Var3;
            sh8.o(qy4Var3);
            frameLayout2.addView(this.x, tzg.d(56, 56.0f, (!qo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new pw6(this, (byte) 11));
            x6e x6eVar2 = new x6e(context);
            x6eVar2.setTransformType(1);
            x6eVar2.setProgress(0.0f);
            x6eVar2.setColor(ord.v0(null, ord.I9, false));
            x6eVar2.setDrawBackground(false);
            this.x.setContentDescription(qo6.M0(2131747819, null));
            this.x.addView(x6eVar2, tzg.e(56, 56, 17));
            qy4 qy4Var22 = this.x;
            qy4Var22.a(qy4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                ma2 ma2Var = this.b;
                if (ma2Var != null) {
                    ma2Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        if (this.y != 0) {
            arrayList.add(new ssd(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        }
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        arrayList.add(new ssd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x6));
        arrayList.add(new ssd(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
        arrayList.add(new ssd(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
        arrayList.add(new ssd(this.c, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.c, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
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
        wo2[] wo2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        tj9 tj9Var = this.a;
        if (tj9Var != null) {
            if (!an.Q1()) {
                Point point = an.q;
                if (point.x < point.y) {
                    i = 0;
                    tj9Var.setVisibility(i);
                }
            }
            i = 8;
            tj9Var.setVisibility(i);
        }
        gs6 gs6Var = this.n;
        if (gs6Var == null || (wo2VarArr = gs6Var.f) == null) {
            return;
        }
        for (wo2 wo2Var : wo2VarArr) {
            wo2Var.setShowSoftInputOnFocusCompat(!w0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        e38.e().b(this, e38.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            e38.e().n(this, e38.p0);
        }
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        an.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.b;
        if (ma2Var != null) {
            ma2Var.f();
        }
        if (this.y != 0 && !w0()) {
            an.i3(new af8(this, (byte) 6), 200L);
        }
        an.a3(getParentActivity(), this.classGuid);
        if (w0()) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                qsd.l(editTextBoldCursor, 30, ord.f6, null);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.y == 0) {
            return;
        }
        F0();
    }

    public final void u0(Runnable runnable) {
        if (!y0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            gs6 gs6Var = this.n;
            wo2[] wo2VarArr = gs6Var.f;
            if (i >= wo2VarArr.length) {
                gs6Var.postDelayed(new y18(this, runnable, (byte) 19), (wo2VarArr.length * 75) + 350);
                return;
            } else {
                wo2 wo2Var = wo2VarArr[i];
                wo2Var.postDelayed(new cf8(wo2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final boolean w0() {
        if (!y0() || this.y == 0 || an.S1()) {
            return false;
        }
        Point point = an.q;
        return point.x < point.y && !an.E1();
    }

    public final boolean x0() {
        byte b = this.y;
        return (b == 1 && this.H) || ((b == 2 || b == 3) && pxa.p == 1);
    }

    public final boolean y0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && pxa.p == 0);
    }

    public final /* synthetic */ void z0(c68 c68Var, int i) {
        int value = c68Var.getValue();
        if (value == 0) {
            pxa.w = 0;
        } else if (value == 1) {
            pxa.w = 60;
        } else if (value == 2) {
            pxa.w = e38.W4;
        } else if (value == 3) {
            pxa.w = 3600;
        } else if (value == 4) {
            pxa.w = 18000;
        }
        this.b.g(i);
        mfe.h(this.currentAccount).u(false);
    }
}
