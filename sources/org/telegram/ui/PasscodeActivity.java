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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements r28 {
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
    public final fe8 W;
    public ge8 X;
    public bj6 Y;
    public jn4 Z;
    public yi9 a;
    private int autoLockRow;
    public ra2 b;
    public un9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public a6c e;
    public da8 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ks6 n;
    public TextView r;
    public ImageView s;
    public ka3 w;
    public uy4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new fe8(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        return !xwa.q.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 2;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131751356, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131751355, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131751354, null), new dc8(this, b));
                efVar.show();
                f8c.X((TextView) efVar.d(-1), d7c.k7, null);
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
                    String M02 = uo6.M0(2131753754, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    t58 t58Var = new t58(getParentActivity(), null);
                    t58Var.setMinValue(0);
                    t58Var.setMaxValue(4);
                    int i2 = xwa.w;
                    if (i2 == 0) {
                        t58Var.setValue(0);
                    } else if (i2 == 60) {
                        t58Var.setValue(1);
                    } else if (i2 == 300) {
                        t58Var.setValue(2);
                    } else if (i2 == 3600) {
                        t58Var.setValue(3);
                    } else if (i2 == 18000) {
                        t58Var.setValue(4);
                    }
                    t58Var.setFormatter(new rs7((byte) 29));
                    alertDialog$Builder2.n(t58Var);
                    alertDialog$Builder2.g(uo6.M0(2131751277, null), new xg((Object) this, (Object) t58Var, i, (byte) 12));
                    showDialog(efVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                xwa.B = !xwa.B;
                yuc.h(this.currentAccount).u(false);
                ((a4c) view).setChecked(xwa.B);
                return;
            }
            if (i == this.R) {
                xwa.y = !xwa.y;
                yuc.h(this.currentAccount).u(false);
                ((a4c) view).setChecked(xwa.y);
                v28.e().k(v28.p0, Boolean.FALSE);
                if (xwa.y) {
                    return;
                }
                el.r0(this, null, uo6.M0(2131745406, null), null);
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
                yuc.h(this.currentAccount).u(false);
                ((a4c) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(b2, view, X);
                lf5 lf5Var = F2.c;
                if (lf5Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    lf5.i.execute(new k91((Object) lf5Var, lf5Var.l(), z2, (Object) new jq3(vaVar, (byte) 14), (byte) 1));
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
            for (cp2 cp2Var : this.n.f) {
                cp2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        cn.E3(y0() ? 10.0f : 4.0f, y0() ? this.n : this.f, new fe8(this, (byte) 3));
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
                cn.V3(this.r, true);
                for (cp2 cp2Var : this.n.f) {
                    cp2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new fe8(this, (byte) 0));
                return;
            }
            boolean isEmpty = xwa.q.isEmpty();
            try {
                xwa.u = new byte[16];
                Utilities.b.nextBytes(xwa.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(xwa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(xwa.u, 0, bArr, bytes.length + 16, 16);
                xwa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                rk4.g(e, true);
            }
            xwa.y = true;
            xwa.p = this.H ? 1 : 0;
            xwa.z();
            this.h.clearFocus();
            cn.x1(this.h);
            for (cp2 cp2Var2 : this.n.f) {
                cp2Var2.clearFocus();
                cn.x1(cp2Var2);
            }
            this.w.setEditText(null);
            t0(new ge8(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = xwa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), uo6.a0("TooManyTries", null, 2131743484, uo6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (cp2 cp2Var3 : this.n.f) {
                    cp2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!xwa.g(code)) {
                xwa.r();
                this.h.setText("");
                for (cp2 cp2Var4 : this.n.f) {
                    cp2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            xwa.t = 0;
            xwa.z();
            this.h.clearFocus();
            cn.x1(this.h);
            for (cp2 cp2Var5 : this.n.f) {
                cp2Var5.clearFocus();
                cn.x1(cp2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                t0(new fe8(this, (byte) 1));
            } else {
                t0(new fe8(this, (byte) 2));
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
        this.d.setText(uo6.M0(2131751738, null));
        this.e.setText(cn.W2(uo6.M0(2131747221, null)));
        this.J = y0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (cp2 cp2Var : this.n.f) {
            cp2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
        if (z) {
            cn.x1(this.fragmentView);
            cn.a3(getParentActivity(), this.classGuid);
        } else {
            cn.D2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : cn.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? k93.f : xz3.e);
        duration.addUpdateListener(new qg6(this, (byte) 13));
        duration.addListener(new wp4((byte) 17, this, z));
        duration.start();
    }

    public final void F0() {
        if (y0()) {
            this.n.f[0].requestFocus();
            if (w0()) {
                return;
            }
            cn.I3(this.n.f[0]);
            return;
        }
        if (x0()) {
            this.h.requestFocus();
            cn.I3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = uo6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = uo6.M0(2131742637, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = uo6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(uo6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(uo6.M0(2131742637, null));
        } else if (!this.I) {
            this.e.a(uo6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (y0()) {
            cn.X3(this.n, true, 1.0f, true, z);
            cn.X3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            cn.X3(this.n, false, 1.0f, true, z);
            cn.X3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            ge8 ge8Var = new ge8(this, z, b2);
            this.X = ge8Var;
            cn.h3(ge8Var, 3000L);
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
            if (new am0(new zl0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = cn.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        int i2 = this.T;
        this.autoLockRow = i2;
        this.T = i2 + 2;
        this.L = i2 + 1;
        if (getMessagesController().r4.B0.f) {
            int i3 = this.T;
            this.M = i3;
            this.T = i3 + 2;
            this.N = i3 + 1;
            if (lf5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03e0 A[LOOP:0: B:54:0x03de->B:55:0x03e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0169  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        byte b = 16;
        y46 y46Var = new y46(this, b);
        v3b v3bVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        if (v3bVar != null) {
            v3bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(y46Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(y46Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        byte b4 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, eff.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        ie8 ie8Var = new ie8(this, context, frameLayout);
        byte b5 = 2;
        ie8Var.setDelegate(new sy0(this, b5));
        this.fragmentView = ie8Var;
        ie8Var.addView(frameLayout, eff.l(1.0f, -1, 0));
        ka3 ka3Var = new ka3(context);
        this.w = ka3Var;
        ka3Var.setVisibility(w0() ? 0 : 8);
        ie8Var.addView(this.w, eff.o(-1, v28.G3));
        byte b6 = 10;
        if (b3 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(uo6.M0(2131747222, null));
            frameLayout2.setTag(Integer.valueOf(d7c.U6));
            un9 un9Var = new un9(context, null);
            this.c = un9Var;
            un9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new au((byte) 10, b4, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, eff.c(-1.0f, -1));
            un9 un9Var2 = this.c;
            ra2 ra2Var = new ra2(this, context, (byte) 8);
            this.b = ra2Var;
            un9Var2.setAdapter(ra2Var);
            this.c.setOnItemClickListener(new cp4(this, (byte) 18));
        } else if (b3 == 1 || b3 == 2 || b3 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                f8c.h(d7c.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                f8c.l(this.actionBar, 1, d7c.A6, null);
                f8c.l(this.actionBar, 3, d7c.o8, null);
                this.actionBar.setCastShadows(false);
                s6 z2 = this.actionBar.z();
                if (b3 == 1) {
                    t7 a = z2.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, uo6.M0(2131747218, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new je8(this, c8Var, b2));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, eff.c(-1.0f, -1));
            yi9 yi9Var = new yi9(context);
            this.a = yi9Var;
            yi9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, v28.E1, v28.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            yi9 yi9Var2 = this.a;
            if (!cn.Q1()) {
                Point point = cn.q;
                if (point.x < point.y) {
                    i = 0;
                    yi9Var2.setVisibility(i);
                    linearLayout.addView(this.a, eff.r(v28.E1, v28.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = d7c.A6;
                    f8c.X(textView, i2, null);
                    this.d.setTypeface(cn.o());
                    if (b3 != 1) {
                        boolean isEmpty = xwa.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(uo6.M0(2131751631, null));
                        } else {
                            textView2.setText(uo6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(uo6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, eff.t(-2, -2, 1, 0, 16, 0, 0));
                    a6c a6cVar = new a6c(context);
                    this.e = a6cVar;
                    a6cVar.setFactory(new zq3(context, b5));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, eff.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    f8c.X(textView3, d7c.xi, null);
                    textView3.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
                    textView3.setGravity((!x0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new tw6(context, b6));
                    textView3.setVisibility(b3 != 2 ? 0 : 8);
                    textView3.setText(uo6.M0(2131750511, null));
                    frameLayout2.addView(textView3, eff.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    xg8.n(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    f8c.X(this.r, d7c.x6, null);
                    this.r.setText(uo6.M0(2131747217, null));
                    this.r.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                    cn.X3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    da8 da8Var = new da8(context, null);
                    this.f = da8Var;
                    da8Var.setText(uo6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    f8c.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!uo6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b7 = 6;
                    if (b3 != 1) {
                        this.I = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.I = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    f8c.v(this.h, d7c.f6, null);
                    this.h.setCursorSize(cn.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = cn.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new pv0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, eff.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    f8c.s(this.s, d7c.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = d7c.c6;
                    f8c.R(imageView2, d7c.d0(getThemedColor(i3), 1, -1), null, f8c.M(i3), getResourceProvider());
                    cn.X3(this.s, (b3 == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new h10(this, atomicBoolean, b7));
                    this.s.setOnClickListener(new o46(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, eff.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, eff.c(-2.0f, -1));
                    frameLayout3.addView(this.f, eff.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 18));
                    this.h.addTextChangedListener(new ke8(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new le8((byte) 0));
                    ks6 ks6Var = new ks6((byte) 2, context, this);
                    this.n = ks6Var;
                    ks6Var.b(4, 10);
                    for (cp2 cp2Var : this.n.f) {
                        cp2Var.setShowSoftInputOnFocusCompat(!w0());
                        cp2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        cp2Var.setTextSize(1, 24.0f);
                        cp2Var.addTextChangedListener(new ke8(this, (byte) 1));
                        cp2Var.setOnFocusChangeListener(new l65(this, cp2Var, b4));
                    }
                    frameLayout3.addView(this.n, eff.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, eff.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b3 == 1) {
                        frameLayout2.setTag(Integer.valueOf(d7c.X5));
                    }
                    uy4 uy4Var = new uy4(this.resourceProvider, context, false);
                    this.x = uy4Var;
                    xg8.n(uy4Var);
                    frameLayout2.addView(this.x, eff.d(56, 56.0f, (!uo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new tw6(this, (byte) 11));
                    lmc lmcVar = new lmc(context);
                    lmcVar.setTransformType(1);
                    lmcVar.setProgress(0.0f);
                    lmcVar.setColor(d7c.v0(null, d7c.I9, false));
                    lmcVar.setDrawBackground(false);
                    this.x.setContentDescription(uo6.M0(2131747819, null));
                    this.x.addView(lmcVar, eff.e(56, 56, 17));
                    uy4 uy4Var2 = this.x;
                    uy4Var2.a(uy4Var2);
                    G0();
                }
            }
            i = 8;
            yi9Var2.setVisibility(i);
            linearLayout.addView(this.a, eff.r(v28.E1, v28.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = d7c.A6;
            f8c.X(textView5, i22, null);
            this.d.setTypeface(cn.o());
            if (b3 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, eff.t(-2, -2, 1, 0, 16, 0, 0));
            a6c a6cVar2 = new a6c(context);
            this.e = a6cVar2;
            a6cVar2.setFactory(new zq3(context, b5));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, eff.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            f8c.X(textView32, d7c.xi, null);
            textView32.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
            textView32.setGravity((!x0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new tw6(context, b6));
            textView32.setVisibility(b3 != 2 ? 0 : 8);
            textView32.setText(uo6.M0(2131750511, null));
            frameLayout2.addView(textView32, eff.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            xg8.n(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            f8c.X(this.r, d7c.x6, null);
            this.r.setText(uo6.M0(2131747217, null));
            this.r.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
            cn.X3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            da8 da8Var2 = new da8(context, null);
            this.f = da8Var2;
            da8Var2.setText(uo6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            f8c.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!uo6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b72 = 6;
            if (b3 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            f8c.v(this.h, d7c.f6, null);
            this.h.setCursorSize(cn.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = cn.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new pv0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, eff.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            f8c.s(this.s, d7c.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = d7c.c6;
            f8c.R(imageView22, d7c.d0(getThemedColor(i32), 1, -1), null, f8c.M(i32), getResourceProvider());
            cn.X3(this.s, (b3 == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new h10(this, atomicBoolean2, b72));
            this.s.setOnClickListener(new o46(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, eff.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, eff.c(-2.0f, -1));
            frameLayout3.addView(this.f, eff.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 18));
            this.h.addTextChangedListener(new ke8(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new le8((byte) 0));
            ks6 ks6Var2 = new ks6((byte) 2, context, this);
            this.n = ks6Var2;
            ks6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, eff.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, eff.t(-1, -2, 1, 0, 32, 0, 72));
            if (b3 == 1) {
            }
            uy4 uy4Var3 = new uy4(this.resourceProvider, context, false);
            this.x = uy4Var3;
            xg8.n(uy4Var3);
            frameLayout2.addView(this.x, eff.d(56, 56.0f, (!uo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new tw6(this, (byte) 11));
            lmc lmcVar2 = new lmc(context);
            lmcVar2.setTransformType(1);
            lmcVar2.setProgress(0.0f);
            lmcVar2.setColor(d7c.v0(null, d7c.I9, false));
            lmcVar2.setDrawBackground(false);
            this.x.setContentDescription(uo6.M0(2131747819, null));
            this.x.addView(lmcVar2, eff.e(56, 56, 17));
            uy4 uy4Var22 = this.x;
            uy4Var22.a(uy4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                ra2 ra2Var = this.b;
                if (ra2Var != null) {
                    ra2Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        if (this.y != 0) {
            arrayList.add(new h8c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        }
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        arrayList.add(new h8c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x6));
        arrayList.add(new h8c(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
        arrayList.add(new h8c(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
        arrayList.add(new h8c(this.c, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.c, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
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
        cp2[] cp2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        yi9 yi9Var = this.a;
        if (yi9Var != null) {
            if (!cn.Q1()) {
                Point point = cn.q;
                if (point.x < point.y) {
                    i = 0;
                    yi9Var.setVisibility(i);
                }
            }
            i = 8;
            yi9Var.setVisibility(i);
        }
        ks6 ks6Var = this.n;
        if (ks6Var == null || (cp2VarArr = ks6Var.f) == null) {
            return;
        }
        for (cp2 cp2Var : cp2VarArr) {
            cp2Var.setShowSoftInputOnFocusCompat(!w0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        v28.e().b(this, v28.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            v28.e().n(this, v28.p0);
        }
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cn.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.b;
        if (ra2Var != null) {
            ra2Var.f();
        }
        if (this.y != 0 && !w0()) {
            cn.h3(new fe8(this, (byte) 6), 200L);
        }
        cn.Z2(getParentActivity(), this.classGuid);
        if (w0()) {
            cn.x1(this.fragmentView);
            cn.a3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                f8c.l(editTextBoldCursor, 30, d7c.f6, null);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.y == 0) {
            return;
        }
        F0();
    }

    public final void t0(Runnable runnable) {
        if (!y0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ks6 ks6Var = this.n;
            cp2[] cp2VarArr = ks6Var.f;
            if (i >= cp2VarArr.length) {
                ks6Var.postDelayed(new t18(this, runnable, (byte) 16), (cp2VarArr.length * 75) + 350);
                return;
            } else {
                cp2 cp2Var = cp2VarArr[i];
                cp2Var.postDelayed(new he8(cp2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final boolean w0() {
        if (!y0() || this.y == 0 || cn.S1()) {
            return false;
        }
        Point point = cn.q;
        return point.x < point.y && !cn.E1();
    }

    public final boolean x0() {
        byte b = this.y;
        return (b == 1 && this.H) || ((b == 2 || b == 3) && xwa.p == 1);
    }

    public final boolean y0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && xwa.p == 0);
    }

    public final /* synthetic */ void z0(t58 t58Var, int i) {
        int value = t58Var.getValue();
        if (value == 0) {
            xwa.w = 0;
        } else if (value == 1) {
            xwa.w = 60;
        } else if (value == 2) {
            xwa.w = v28.W4;
        } else if (value == 3) {
            xwa.w = 3600;
        } else if (value == 4) {
            xwa.w = 18000;
        }
        this.b.g(i);
        yuc.h(this.currentAccount).u(false);
    }
}
