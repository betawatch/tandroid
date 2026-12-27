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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements m28 {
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
    public final ae8 W;
    public be8 X;
    public vi6 Y;
    public dn4 Z;
    public ti9 a;
    private int autoLockRow;
    public la2 b;
    public pn9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public cpd e;
    public y98 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public es6 n;
    public TextView r;
    public ImageView s;
    public ca3 w;
    public py4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new ae8(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        return !pwa.q.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 2;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = oo6.M0(2131751356, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131751355, null);
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.j(oo6.M0(2131751354, null), new yb8(this, b));
                dfVar.show();
                hrd.X((TextView) dfVar.d(-1), fqd.k7, null);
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
                    String M02 = oo6.M0(2131753754, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    o58 o58Var = new o58(getParentActivity(), null);
                    o58Var.setMinValue(0);
                    o58Var.setMaxValue(4);
                    int i2 = pwa.w;
                    if (i2 == 0) {
                        o58Var.setValue(0);
                    } else if (i2 == 60) {
                        o58Var.setValue(1);
                    } else if (i2 == 300) {
                        o58Var.setValue(2);
                    } else if (i2 == 3600) {
                        o58Var.setValue(3);
                    } else if (i2 == 18000) {
                        o58Var.setValue(4);
                    }
                    o58Var.setFormatter(new ns7((byte) 29));
                    alertDialog$Builder2.n(o58Var);
                    alertDialog$Builder2.g(oo6.M0(2131751277, null), new wg((Object) this, (Object) o58Var, i, (byte) 12));
                    showDialog(dfVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                pwa.B = !pwa.B;
                aee.h(this.currentAccount).u(false);
                ((cnd) view).setChecked(pwa.B);
                return;
            }
            if (i == this.R) {
                pwa.y = !pwa.y;
                aee.h(this.currentAccount).u(false);
                ((cnd) view).setChecked(pwa.y);
                q28.e().k(q28.p0, Boolean.FALSE);
                if (pwa.y) {
                    return;
                }
                dl.r0(this, null, oo6.M0(2131745406, null), null);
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
                aee.h(this.currentAccount).u(false);
                ((cnd) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(b2, view, X);
                ff5 ff5Var = F2.c;
                if (ff5Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    ff5.i.execute(new f91((Object) ff5Var, ff5Var.l(), z2, (Object) new dq3(vaVar, (byte) 14), (byte) 1));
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
            for (vo2 vo2Var : this.n.f) {
                vo2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        an.F3(y0() ? 10.0f : 4.0f, y0() ? this.n : this.f, new ae8(this, (byte) 3));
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
                for (vo2 vo2Var : this.n.f) {
                    vo2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new ae8(this, (byte) 0));
                return;
            }
            boolean isEmpty = pwa.q.isEmpty();
            try {
                pwa.u = new byte[16];
                Utilities.b.nextBytes(pwa.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(pwa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(pwa.u, 0, bArr, bytes.length + 16, 16);
                pwa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                lk4.g(e, true);
            }
            pwa.y = true;
            pwa.p = this.H ? 1 : 0;
            pwa.z();
            this.h.clearFocus();
            an.x1(this.h);
            for (vo2 vo2Var2 : this.n.f) {
                vo2Var2.clearFocus();
                an.x1(vo2Var2);
            }
            this.w.setEditText(null);
            u0(new be8(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = pwa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), oo6.a0("TooManyTries", null, 2131743484, oo6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (vo2 vo2Var3 : this.n.f) {
                    vo2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!pwa.g(code)) {
                pwa.r();
                this.h.setText("");
                for (vo2 vo2Var4 : this.n.f) {
                    vo2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            pwa.t = 0;
            pwa.z();
            this.h.clearFocus();
            an.x1(this.h);
            for (vo2 vo2Var5 : this.n.f) {
                vo2Var5.clearFocus();
                an.x1(vo2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                u0(new ae8(this, (byte) 1));
            } else {
                u0(new ae8(this, (byte) 2));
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
        this.d.setText(oo6.M0(2131751738, null));
        this.e.setText(an.X2(oo6.M0(2131747221, null)));
        this.J = y0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (vo2 vo2Var : this.n.f) {
            vo2Var.setText("");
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
        duration.setInterpolator(z ? c93.f : sz3.e);
        duration.addUpdateListener(new jg6(this, (byte) 13));
        duration.addListener(new op4((byte) 17, this, z));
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
            charSequence = oo6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = oo6.M0(2131742637, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = oo6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(oo6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(oo6.M0(2131742637, null));
        } else if (!this.I) {
            this.e.a(oo6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (y0()) {
            an.Y3(this.n, true, 1.0f, true, z);
            an.Y3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            an.Y3(this.n, false, 1.0f, true, z);
            an.Y3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            be8 be8Var = new be8(this, z, b2);
            this.X = be8Var;
            an.i3(be8Var, 3000L);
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
            lk4.g(th, true);
        }
        int i2 = this.T;
        this.autoLockRow = i2;
        this.T = i2 + 2;
        this.L = i2 + 1;
        if (getMessagesController().r4.C0.f) {
            int i3 = this.T;
            this.M = i3;
            this.T = i3 + 2;
            this.N = i3 + 1;
            if (ff5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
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
        r46 r46Var = new r46(this, b);
        o3b o3bVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        if (o3bVar != null) {
            o3bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(r46Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(r46Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        byte b4 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, hyg.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        de8 de8Var = new de8(this, context, frameLayout);
        byte b5 = 2;
        de8Var.setDelegate(new oy0(this, b5));
        this.fragmentView = de8Var;
        de8Var.addView(frameLayout, hyg.l(1.0f, -1, 0));
        ca3 ca3Var = new ca3(context);
        this.w = ca3Var;
        ca3Var.setVisibility(w0() ? 0 : 8);
        de8Var.addView(this.w, hyg.o(-1, q28.G3));
        byte b6 = 10;
        if (b3 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(oo6.M0(2131747222, null));
            frameLayout2.setTag(Integer.valueOf(fqd.U6));
            pn9 pn9Var = new pn9(context, null);
            this.c = pn9Var;
            pn9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new yt((byte) 10, b4, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, hyg.c(-1.0f, -1));
            pn9 pn9Var2 = this.c;
            la2 la2Var = new la2(this, context, (byte) 8);
            this.b = la2Var;
            pn9Var2.setAdapter(la2Var);
            this.c.setOnItemClickListener(new to4(this, (byte) 18));
        } else if (b3 == 1 || b3 == 2 || b3 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                hrd.h(fqd.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                hrd.l(this.actionBar, 1, fqd.A6, null);
                hrd.l(this.actionBar, 3, fqd.o8, null);
                this.actionBar.setCastShadows(false);
                s6 y = this.actionBar.y();
                if (b3 == 1) {
                    t7 a = y.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, oo6.M0(2131747218, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new ee8(this, c8Var, b2));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, hyg.c(-1.0f, -1));
            ti9 ti9Var = new ti9(context);
            this.a = ti9Var;
            ti9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, q28.E1, q28.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            ti9 ti9Var2 = this.a;
            if (!an.Q1()) {
                Point point = an.q;
                if (point.x < point.y) {
                    i = 0;
                    ti9Var2.setVisibility(i);
                    linearLayout.addView(this.a, hyg.r(q28.E1, q28.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = fqd.A6;
                    hrd.X(textView, i2, null);
                    this.d.setTypeface(an.o());
                    if (b3 != 1) {
                        boolean isEmpty = pwa.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(oo6.M0(2131751631, null));
                        } else {
                            textView2.setText(oo6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(oo6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, hyg.t(-2, -2, 1, 0, 16, 0, 0));
                    cpd cpdVar = new cpd(context);
                    this.e = cpdVar;
                    cpdVar.setFactory(new tq3(context, b5));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, hyg.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    hrd.X(textView3, fqd.xi, null);
                    textView3.setPadding(an.M(32.0f), 0, an.M(32.0f), 0);
                    textView3.setGravity((!x0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new nw6(context, b6));
                    textView3.setVisibility(b3 != 2 ? 0 : 8);
                    textView3.setText(oo6.M0(2131750511, null));
                    frameLayout2.addView(textView3, hyg.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    sg8.o(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    hrd.X(this.r, fqd.x6, null);
                    this.r.setText(oo6.M0(2131747217, null));
                    this.r.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
                    an.Y3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    y98 y98Var = new y98(context, null);
                    this.f = y98Var;
                    y98Var.setText(oo6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    hrd.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!oo6.a0 ? 5 : 3);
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
                    hrd.v(this.h, fqd.f6, null);
                    this.h.setCursorSize(an.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = an.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new lv0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, hyg.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    hrd.s(this.s, fqd.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = fqd.c6;
                    hrd.R(imageView2, fqd.d0(getThemedColor(i3), 1, -1), null, hrd.M(i3), getResourceProvider());
                    an.Y3(this.s, (b3 == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new f10(this, atomicBoolean, b7));
                    this.s.setOnClickListener(new h46(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, hyg.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, hyg.c(-2.0f, -1));
                    frameLayout3.addView(this.f, hyg.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 18));
                    this.h.addTextChangedListener(new fe8(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new ge8((byte) 0));
                    es6 es6Var = new es6((byte) 2, context, this);
                    this.n = es6Var;
                    es6Var.b(4, 10);
                    for (vo2 vo2Var : this.n.f) {
                        vo2Var.setShowSoftInputOnFocusCompat(!w0());
                        vo2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        vo2Var.setTextSize(1, 24.0f);
                        vo2Var.addTextChangedListener(new fe8(this, (byte) 1));
                        vo2Var.setOnFocusChangeListener(new h65(this, vo2Var, b4));
                    }
                    frameLayout3.addView(this.n, hyg.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, hyg.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b3 == 1) {
                        frameLayout2.setTag(Integer.valueOf(fqd.X5));
                    }
                    py4 py4Var = new py4(this.resourceProvider, context, false);
                    this.x = py4Var;
                    sg8.o(py4Var);
                    frameLayout2.addView(this.x, hyg.d(56, 56.0f, (!oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new nw6(this, (byte) 11));
                    l5e l5eVar = new l5e(context);
                    l5eVar.setTransformType(1);
                    l5eVar.setProgress(0.0f);
                    l5eVar.setColor(fqd.v0(null, fqd.I9, false));
                    l5eVar.setDrawBackground(false);
                    this.x.setContentDescription(oo6.M0(2131747819, null));
                    this.x.addView(l5eVar, hyg.e(56, 56, 17));
                    py4 py4Var2 = this.x;
                    py4Var2.a(py4Var2);
                    G0();
                }
            }
            i = 8;
            ti9Var2.setVisibility(i);
            linearLayout.addView(this.a, hyg.r(q28.E1, q28.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = fqd.A6;
            hrd.X(textView5, i22, null);
            this.d.setTypeface(an.o());
            if (b3 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, hyg.t(-2, -2, 1, 0, 16, 0, 0));
            cpd cpdVar2 = new cpd(context);
            this.e = cpdVar2;
            cpdVar2.setFactory(new tq3(context, b5));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, hyg.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            hrd.X(textView32, fqd.xi, null);
            textView32.setPadding(an.M(32.0f), 0, an.M(32.0f), 0);
            textView32.setGravity((!x0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new nw6(context, b6));
            textView32.setVisibility(b3 != 2 ? 0 : 8);
            textView32.setText(oo6.M0(2131750511, null));
            frameLayout2.addView(textView32, hyg.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            sg8.o(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            hrd.X(this.r, fqd.x6, null);
            this.r.setText(oo6.M0(2131747217, null));
            this.r.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
            an.Y3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            y98 y98Var2 = new y98(context, null);
            this.f = y98Var2;
            y98Var2.setText(oo6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            hrd.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!oo6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b72 = 6;
            if (b3 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            hrd.v(this.h, fqd.f6, null);
            this.h.setCursorSize(an.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = an.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new lv0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, hyg.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            hrd.s(this.s, fqd.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = fqd.c6;
            hrd.R(imageView22, fqd.d0(getThemedColor(i32), 1, -1), null, hrd.M(i32), getResourceProvider());
            an.Y3(this.s, (b3 == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new f10(this, atomicBoolean2, b72));
            this.s.setOnClickListener(new h46(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, hyg.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, hyg.c(-2.0f, -1));
            frameLayout3.addView(this.f, hyg.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 18));
            this.h.addTextChangedListener(new fe8(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new ge8((byte) 0));
            es6 es6Var2 = new es6((byte) 2, context, this);
            this.n = es6Var2;
            es6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, hyg.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, hyg.t(-1, -2, 1, 0, 32, 0, 72));
            if (b3 == 1) {
            }
            py4 py4Var3 = new py4(this.resourceProvider, context, false);
            this.x = py4Var3;
            sg8.o(py4Var3);
            frameLayout2.addView(this.x, hyg.d(56, 56.0f, (!oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new nw6(this, (byte) 11));
            l5e l5eVar2 = new l5e(context);
            l5eVar2.setTransformType(1);
            l5eVar2.setProgress(0.0f);
            l5eVar2.setColor(fqd.v0(null, fqd.I9, false));
            l5eVar2.setDrawBackground(false);
            this.x.setContentDescription(oo6.M0(2131747819, null));
            this.x.addView(l5eVar2, hyg.e(56, 56, 17));
            py4 py4Var22 = this.x;
            py4Var22.a(py4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                la2 la2Var = this.b;
                if (la2Var != null) {
                    la2Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.U6));
        if (this.y != 0) {
            arrayList.add(new jrd(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m8));
        }
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A8));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.y8));
        arrayList.add(new jrd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.z8));
        arrayList.add(new jrd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.x6));
        arrayList.add(new jrd(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.e6));
        arrayList.add(new jrd(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f6));
        arrayList.add(new jrd(this.c, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.c, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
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
        vo2[] vo2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        ti9 ti9Var = this.a;
        if (ti9Var != null) {
            if (!an.Q1()) {
                Point point = an.q;
                if (point.x < point.y) {
                    i = 0;
                    ti9Var.setVisibility(i);
                }
            }
            i = 8;
            ti9Var.setVisibility(i);
        }
        es6 es6Var = this.n;
        if (es6Var == null || (vo2VarArr = es6Var.f) == null) {
            return;
        }
        for (vo2 vo2Var : vo2VarArr) {
            vo2Var.setShowSoftInputOnFocusCompat(!w0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        q28.e().b(this, q28.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            q28.e().n(this, q28.p0);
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
        la2 la2Var = this.b;
        if (la2Var != null) {
            la2Var.f();
        }
        if (this.y != 0 && !w0()) {
            an.i3(new ae8(this, (byte) 6), 200L);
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
                hrd.l(editTextBoldCursor, 30, fqd.f6, null);
            }
        } catch (Exception e) {
            lk4.g(e, true);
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
            es6 es6Var = this.n;
            vo2[] vo2VarArr = es6Var.f;
            if (i >= vo2VarArr.length) {
                es6Var.postDelayed(new n18(this, runnable, (byte) 16), (vo2VarArr.length * 75) + 350);
                return;
            } else {
                vo2 vo2Var = vo2VarArr[i];
                vo2Var.postDelayed(new ce8(vo2Var, (byte) 0), i * 75);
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
        return (b == 1 && this.H) || ((b == 2 || b == 3) && pwa.p == 1);
    }

    public final boolean y0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && pwa.p == 0);
    }

    public final /* synthetic */ void z0(o58 o58Var, int i) {
        int value = o58Var.getValue();
        if (value == 0) {
            pwa.w = 0;
        } else if (value == 1) {
            pwa.w = 60;
        } else if (value == 2) {
            pwa.w = q28.W4;
        } else if (value == 3) {
            pwa.w = 3600;
        } else if (value == 4) {
            pwa.w = 18000;
        }
        this.b.g(i);
        aee.h(this.currentAccount).u(false);
    }
}
