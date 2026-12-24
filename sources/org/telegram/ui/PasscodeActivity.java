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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements f38 {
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
    public final ff8 W;
    public gf8 X;
    public dj6 Y;
    public ln4 Z;
    public yj9 a;
    private int autoLockRow;
    public ta2 b;
    public uo9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public h7c e;
    public ab8 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ms6 n;
    public TextView r;
    public ImageView s;
    public ma3 w;
    public wy4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new ff8(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e u0() {
        return !yxa.q.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 3;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xo6.M0(2131751356, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131751355, null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.j(xo6.M0(2131751354, null), new xc8(this, b));
                efVar.show();
                n9c.X((TextView) efVar.d(-1), l8c.k7, null);
                return;
            }
            if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
                return;
            }
            if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = xo6.M0(2131753754, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    h68 h68Var = new h68(getParentActivity(), null);
                    h68Var.setMinValue(0);
                    h68Var.setMaxValue(4);
                    int i2 = yxa.w;
                    if (i2 == 0) {
                        h68Var.setValue(0);
                    } else if (i2 == 60) {
                        h68Var.setValue(1);
                    } else if (i2 == 300) {
                        h68Var.setValue(2);
                    } else if (i2 == 3600) {
                        h68Var.setValue(3);
                    } else if (i2 == 18000) {
                        h68Var.setValue(4);
                    }
                    h68Var.setFormatter(new ft7((byte) 29));
                    alertDialog$Builder2.n(h68Var);
                    alertDialog$Builder2.g(xo6.M0(2131751277, null), new xg((Object) this, (Object) h68Var, i, (byte) 12));
                    showDialog(efVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                yxa.B = !yxa.B;
                hwc.h(this.currentAccount).u(false);
                ((g5c) view).setChecked(yxa.B);
                return;
            }
            if (i == this.R) {
                yxa.y = !yxa.y;
                hwc.h(this.currentAccount).u(false);
                ((g5c) view).setChecked(yxa.y);
                j38.e().k(j38.p0, Boolean.FALSE);
                if (yxa.y) {
                    return;
                }
                el.r0(this, null, xo6.M0(2131745403, null), null);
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
                hwc.h(this.currentAccount).u(false);
                ((g5c) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(b, view, X);
                pf5 pf5Var = F2.c;
                if (pf5Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    pf5.i.execute(new m91((Object) pf5Var, pf5Var.l(), z2, (Object) new lq3(vaVar, (byte) 14), (byte) 1));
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
            for (ep2 ep2Var : this.n.f) {
                ep2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        cn.E3(y0() ? 10.0f : 4.0f, y0() ? this.n : this.f, new ff8(this, (byte) 3));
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
                for (ep2 ep2Var : this.n.f) {
                    ep2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new ff8(this, (byte) 0));
                return;
            }
            boolean isEmpty = yxa.q.isEmpty();
            try {
                yxa.u = new byte[16];
                Utilities.b.nextBytes(yxa.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(yxa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(yxa.u, 0, bArr, bytes.length + 16, 16);
                yxa.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                tk4.g(e, true);
            }
            yxa.y = true;
            yxa.p = this.H ? 1 : 0;
            yxa.z();
            this.h.clearFocus();
            cn.x1(this.h);
            for (ep2 ep2Var2 : this.n.f) {
                ep2Var2.clearFocus();
                cn.x1(ep2Var2);
            }
            this.w.setEditText(null);
            t0(new gf8(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = yxa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), xo6.a0("TooManyTries", null, 2131743481, xo6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (ep2 ep2Var3 : this.n.f) {
                    ep2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!yxa.g(code)) {
                yxa.r();
                this.h.setText("");
                for (ep2 ep2Var4 : this.n.f) {
                    ep2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            yxa.t = 0;
            yxa.z();
            this.h.clearFocus();
            cn.x1(this.h);
            for (ep2 ep2Var5 : this.n.f) {
                ep2Var5.clearFocus();
                cn.x1(ep2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                t0(new ff8(this, (byte) 1));
            } else {
                t0(new ff8(this, (byte) 2));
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
        this.d.setText(xo6.M0(2131751738, null));
        this.e.setText(cn.W2(xo6.M0(2131747218, null)));
        this.J = y0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (ep2 ep2Var : this.n.f) {
            ep2Var.setText("");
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
        duration.setInterpolator(z ? m93.f : zz3.e);
        duration.addUpdateListener(new bm6(this, (byte) 12));
        duration.addListener(new yp4((byte) 17, this, z));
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
            charSequence = xo6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = xo6.M0(2131742634, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = xo6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(xo6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(xo6.M0(2131742634, null));
        } else if (!this.I) {
            this.e.a(xo6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (y0()) {
            cn.X3(this.n, true, 1.0f, true, z);
            cn.X3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            cn.X3(this.n, false, 1.0f, true, z);
            cn.X3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            gf8 gf8Var = new gf8(this, z, b2);
            this.X = gf8Var;
            cn.h3(gf8Var, 3000L);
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
            tk4.g(th, true);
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
            if (pf5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03db A[LOOP:0: B:54:0x03d9->B:55:0x03db, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0165  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        b56 b56Var = new b56(this, (byte) 17);
        v4b v4bVar = this.simpleActionBar;
        byte b = 0;
        boolean z = false;
        if (v4bVar != null) {
            v4bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(b56Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(b56Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b2 = this.y;
        byte b3 = 1;
        if (b2 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, mgf.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        if8 if8Var = new if8(this, context, frameLayout);
        byte b4 = 2;
        if8Var.setDelegate(new ty0(this, b4));
        this.fragmentView = if8Var;
        if8Var.addView(frameLayout, mgf.l(1.0f, -1, 0));
        ma3 ma3Var = new ma3(context);
        this.w = ma3Var;
        ma3Var.setVisibility(w0() ? 0 : 8);
        if8Var.addView(this.w, mgf.o(-1, j38.G3));
        if (b2 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(xo6.M0(2131747219, null));
            frameLayout2.setTag(Integer.valueOf(l8c.U6));
            uo9 uo9Var = new uo9(context, null);
            this.c = uo9Var;
            uo9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new au((byte) 10, b3, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, mgf.c(-1.0f, -1));
            uo9 uo9Var2 = this.c;
            ta2 ta2Var = new ta2(this, context, (byte) 8);
            this.b = ta2Var;
            uo9Var2.setAdapter(ta2Var);
            this.c.setOnItemClickListener(new ep4(this, (byte) 18));
        } else if (b2 == 1 || b2 == 2 || b2 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                n9c.h(l8c.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                n9c.l(this.actionBar, 1, l8c.A6, null);
                n9c.l(this.actionBar, 3, l8c.o8, null);
                this.actionBar.setCastShadows(false);
                s6 y = this.actionBar.y();
                if (b2 == 1) {
                    t7 a = y.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, xo6.M0(2131747215, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new jf8(this, c8Var, b));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, mgf.c(-1.0f, -1));
            yj9 yj9Var = new yj9(context);
            this.a = yj9Var;
            yj9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, j38.E1, j38.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            yj9 yj9Var2 = this.a;
            if (!cn.Q1()) {
                Point point = cn.q;
                if (point.x < point.y) {
                    i = 0;
                    yj9Var2.setVisibility(i);
                    linearLayout.addView(this.a, mgf.r(j38.E1, j38.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = l8c.A6;
                    n9c.X(textView, i2, null);
                    this.d.setTypeface(cn.o());
                    if (b2 != 1) {
                        boolean isEmpty = yxa.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(xo6.M0(2131751631, null));
                        } else {
                            textView2.setText(xo6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(xo6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, mgf.t(-2, -2, 1, 0, 16, 0, 0));
                    h7c h7cVar = new h7c(context);
                    this.e = h7cVar;
                    h7cVar.setFactory(new br3(context, b4));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, mgf.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    n9c.X(textView3, l8c.xi, null);
                    textView3.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
                    textView3.setGravity((!x0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new jx6(context, (byte) 9));
                    textView3.setVisibility(b2 != 2 ? 0 : 8);
                    textView3.setText(xo6.M0(2131750511, null));
                    frameLayout2.addView(textView3, mgf.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    xh8.n(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    n9c.X(this.r, l8c.x6, null);
                    this.r.setText(xo6.M0(2131747214, null));
                    this.r.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                    cn.X3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    ab8 ab8Var = new ab8(context, null);
                    this.f = ab8Var;
                    ab8Var.setText(xo6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    n9c.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!xo6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b5 = 6;
                    if (b2 != 1) {
                        this.I = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.I = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    n9c.v(this.h, l8c.f6, null);
                    this.h.setCursorSize(cn.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = cn.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new qv0(this, (byte) 16));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, mgf.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    n9c.s(this.s, l8c.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = l8c.c6;
                    n9c.R(imageView2, l8c.d0(getThemedColor(i3), 1, -1), null, n9c.M(i3), getResourceProvider());
                    cn.X3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new h10(this, atomicBoolean, b5));
                    this.s.setOnClickListener(new r46(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, mgf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, mgf.c(-2.0f, -1));
                    frameLayout3.addView(this.f, mgf.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 18));
                    this.h.addTextChangedListener(new kf8(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new lf8((byte) 0));
                    ms6 ms6Var = new ms6((byte) 2, context, this);
                    this.n = ms6Var;
                    ms6Var.b(4, 10);
                    for (ep2 ep2Var : this.n.f) {
                        ep2Var.setShowSoftInputOnFocusCompat(!w0());
                        ep2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        ep2Var.setTextSize(1, 24.0f);
                        ep2Var.addTextChangedListener(new kf8(this, (byte) 1));
                        ep2Var.setOnFocusChangeListener(new o65(this, ep2Var, b3));
                    }
                    frameLayout3.addView(this.n, mgf.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, mgf.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b2 == 1) {
                        frameLayout2.setTag(Integer.valueOf(l8c.X5));
                    }
                    wy4 wy4Var = new wy4(this.resourceProvider, context, false);
                    this.x = wy4Var;
                    xh8.n(wy4Var);
                    frameLayout2.addView(this.x, mgf.d(56, 56.0f, (!xo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new jx6(this, (byte) 10));
                    tnc tncVar = new tnc(context);
                    tncVar.setTransformType(1);
                    tncVar.setProgress(0.0f);
                    tncVar.setColor(l8c.v0(null, l8c.I9, false));
                    tncVar.setDrawBackground(false);
                    this.x.setContentDescription(xo6.M0(2131747816, null));
                    this.x.addView(tncVar, mgf.e(56, 56, 17));
                    wy4 wy4Var2 = this.x;
                    wy4Var2.a(wy4Var2);
                    G0();
                }
            }
            i = 8;
            yj9Var2.setVisibility(i);
            linearLayout.addView(this.a, mgf.r(j38.E1, j38.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = l8c.A6;
            n9c.X(textView5, i22, null);
            this.d.setTypeface(cn.o());
            if (b2 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, mgf.t(-2, -2, 1, 0, 16, 0, 0));
            h7c h7cVar2 = new h7c(context);
            this.e = h7cVar2;
            h7cVar2.setFactory(new br3(context, b4));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, mgf.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            n9c.X(textView32, l8c.xi, null);
            textView32.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
            textView32.setGravity((!x0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new jx6(context, (byte) 9));
            textView32.setVisibility(b2 != 2 ? 0 : 8);
            textView32.setText(xo6.M0(2131750511, null));
            frameLayout2.addView(textView32, mgf.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            xh8.n(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            n9c.X(this.r, l8c.x6, null);
            this.r.setText(xo6.M0(2131747214, null));
            this.r.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
            cn.X3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            ab8 ab8Var2 = new ab8(context, null);
            this.f = ab8Var2;
            ab8Var2.setText(xo6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            n9c.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!xo6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b52 = 6;
            if (b2 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            n9c.v(this.h, l8c.f6, null);
            this.h.setCursorSize(cn.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = cn.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new qv0(this, (byte) 16));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, mgf.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            n9c.s(this.s, l8c.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = l8c.c6;
            n9c.R(imageView22, l8c.d0(getThemedColor(i32), 1, -1), null, n9c.M(i32), getResourceProvider());
            cn.X3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new h10(this, atomicBoolean2, b52));
            this.s.setOnClickListener(new r46(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, mgf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, mgf.c(-2.0f, -1));
            frameLayout3.addView(this.f, mgf.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 18));
            this.h.addTextChangedListener(new kf8(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new lf8((byte) 0));
            ms6 ms6Var2 = new ms6((byte) 2, context, this);
            this.n = ms6Var2;
            ms6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, mgf.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, mgf.t(-1, -2, 1, 0, 32, 0, 72));
            if (b2 == 1) {
            }
            wy4 wy4Var3 = new wy4(this.resourceProvider, context, false);
            this.x = wy4Var3;
            xh8.n(wy4Var3);
            frameLayout2.addView(this.x, mgf.d(56, 56.0f, (!xo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new jx6(this, (byte) 10));
            tnc tncVar2 = new tnc(context);
            tncVar2.setTransformType(1);
            tncVar2.setProgress(0.0f);
            tncVar2.setColor(l8c.v0(null, l8c.I9, false));
            tncVar2.setDrawBackground(false);
            this.x.setContentDescription(xo6.M0(2131747816, null));
            this.x.addView(tncVar2, mgf.e(56, 56, 17));
            wy4 wy4Var22 = this.x;
            wy4Var22.a(wy4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                ta2 ta2Var = this.b;
                if (ta2Var != null) {
                    ta2Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        if (this.y != 0) {
            arrayList.add(new p9c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        }
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A8));
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.y8));
        arrayList.add(new p9c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.z8));
        arrayList.add(new p9c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x6));
        arrayList.add(new p9c(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
        arrayList.add(new p9c(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
        arrayList.add(new p9c(this.c, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.c, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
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
        ep2[] ep2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        yj9 yj9Var = this.a;
        if (yj9Var != null) {
            if (!cn.Q1()) {
                Point point = cn.q;
                if (point.x < point.y) {
                    i = 0;
                    yj9Var.setVisibility(i);
                }
            }
            i = 8;
            yj9Var.setVisibility(i);
        }
        ms6 ms6Var = this.n;
        if (ms6Var == null || (ep2VarArr = ms6Var.f) == null) {
            return;
        }
        for (ep2 ep2Var : ep2VarArr) {
            ep2Var.setShowSoftInputOnFocusCompat(!w0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        j38.e().b(this, j38.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            j38.e().n(this, j38.p0);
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
        ta2 ta2Var = this.b;
        if (ta2Var != null) {
            ta2Var.f();
        }
        if (this.y != 0 && !w0()) {
            cn.h3(new ff8(this, (byte) 6), 200L);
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
                n9c.l(editTextBoldCursor, 30, l8c.f6, null);
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
            ms6 ms6Var = this.n;
            ep2[] ep2VarArr = ms6Var.f;
            if (i >= ep2VarArr.length) {
                ms6Var.postDelayed(new d28(this, runnable, (byte) 19), (ep2VarArr.length * 75) + 350);
                return;
            } else {
                ep2 ep2Var = ep2VarArr[i];
                ep2Var.postDelayed(new hf8(ep2Var, (byte) 0), i * 75);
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
        return (b == 1 && this.H) || ((b == 2 || b == 3) && yxa.p == 1);
    }

    public final boolean y0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && yxa.p == 0);
    }

    public final /* synthetic */ void z0(h68 h68Var, int i) {
        int value = h68Var.getValue();
        if (value == 0) {
            yxa.w = 0;
        } else if (value == 1) {
            yxa.w = 60;
        } else if (value == 2) {
            yxa.w = j38.W4;
        } else if (value == 3) {
            yxa.w = 3600;
        } else if (value == 4) {
            yxa.w = 18000;
        }
        this.b.g(i);
        hwc.h(this.currentAccount).u(false);
    }
}
