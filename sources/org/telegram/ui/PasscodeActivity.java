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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements fq7 {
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
    public final y18 W;
    public z18 X;
    public g76 Y;
    public of4 Z;
    public p39 a;
    private int autoLockRow;
    public st b;
    public a89 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public bue e;
    public wx7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public xg6 n;
    public TextView r;
    public ImageView s;
    public o43 w;
    public jq4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new y18(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        return !yda.q.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = md6.M0(2131751356, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131751355, null);
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(md6.M0(2131751354, null), new ws7(this, (byte) 8));
                bfVar.show();
                fwe.X((TextView) bfVar.d(-1), eve.k7, null);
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
                    String M02 = md6.M0(2131753754, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    gt7 gt7Var = new gt7(getParentActivity(), null);
                    gt7Var.setMinValue(0);
                    gt7Var.setMaxValue(4);
                    int i2 = yda.w;
                    if (i2 == 0) {
                        gt7Var.setValue(0);
                    } else if (i2 == 60) {
                        gt7Var.setValue(1);
                    } else if (i2 == 300) {
                        gt7Var.setValue(2);
                    } else if (i2 == 3600) {
                        gt7Var.setValue(3);
                    } else if (i2 == 18000) {
                        gt7Var.setValue(4);
                    }
                    gt7Var.setFormatter(new ig7((byte) 28));
                    alertDialog$Builder2.n(gt7Var);
                    alertDialog$Builder2.g(md6.M0(2131751277, null), new xg((Object) this, (Object) gt7Var, i, (byte) 12));
                    showDialog(bfVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                yda.B = !yda.B;
                yhf.h(this.currentAccount).u(false);
                ((ase) view).setChecked(yda.B);
                return;
            }
            if (i == this.R) {
                yda.y = !yda.y;
                yhf.h(this.currentAccount).u(false);
                ((ase) view).setChecked(yda.y);
                jq7.e().k(jq7.p0, Boolean.FALSE);
                if (yda.y) {
                    return;
                }
                sk.r0(this, null, md6.M0(2131745373, null), null);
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
                yhf.h(this.currentAccount).u(false);
                ((ase) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                va vaVar = new va(view, X, b);
                p65 p65Var = F2.c;
                if (p65Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    p65.i.execute(new k71((Object) p65Var, p65Var.l(), z2, (Object) new ik3(vaVar, (byte) 14), (byte) 1));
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
            for (zj2 zj2Var : this.n.f) {
                zj2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        pm.F3(y0() ? 10.0f : 4.0f, y0() ? this.n : this.f, new y18(this, (byte) 3));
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
                pm.W3(this.r, true);
                for (zj2 zj2Var : this.n.f) {
                    zj2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new y18(this, (byte) 0));
                return;
            }
            boolean isEmpty = yda.q.isEmpty();
            try {
                yda.u = new byte[16];
                Utilities.b.nextBytes(yda.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(yda.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(yda.u, 0, bArr, bytes.length + 16, 16);
                yda.q = Utilities.f(Utilities.o(length, bArr, 0));
            } catch (Exception e) {
                xc4.g(e, true);
            }
            yda.y = true;
            yda.p = this.H ? 1 : 0;
            yda.z();
            this.h.clearFocus();
            pm.x1(this.h);
            for (zj2 zj2Var2 : this.n.f) {
                zj2Var2.clearFocus();
                pm.x1(zj2Var2);
            }
            this.w.setEditText(null);
            u0(new z18(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = yda.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), md6.a0("TooManyTries", null, 2131743386, md6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (zj2 zj2Var3 : this.n.f) {
                    zj2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!yda.g(code)) {
                yda.r();
                this.h.setText("");
                for (zj2 zj2Var4 : this.n.f) {
                    zj2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            yda.t = 0;
            yda.z();
            this.h.clearFocus();
            pm.x1(this.h);
            for (zj2 zj2Var5 : this.n.f) {
                zj2Var5.clearFocus();
                pm.x1(zj2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                u0(new y18(this, (byte) 1));
            } else {
                u0(new y18(this, (byte) 2));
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
        this.d.setText(md6.M0(2131751738, null));
        this.e.setText(pm.X2(md6.M0(2131747188, null)));
        this.J = y0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (zj2 zj2Var : this.n.f) {
            zj2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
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
        duration.setInterpolator(z ? q33.f : tt3.e);
        duration.addUpdateListener(new x46(this, (byte) 13));
        duration.addListener(new ph4(this, z, (byte) 17));
        duration.start();
    }

    public final void F0() {
        if (y0()) {
            this.n.f[0].requestFocus();
            if (w0()) {
                return;
            }
            pm.J3(this.n.f[0]);
            return;
        }
        if (x0()) {
            this.h.requestFocus();
            pm.J3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = md6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = md6.M0(2131742538, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = md6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(md6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(md6.M0(2131742538, null));
        } else if (!this.I) {
            this.e.a(md6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (y0()) {
            pm.Y3(this.n, true, 1.0f, true, z);
            pm.Y3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            pm.Y3(this.n, false, 1.0f, true, z);
            pm.Y3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            z18 z18Var = new z18(this, z, b2);
            this.X = z18Var;
            pm.i3(z18Var, 3000L);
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
            if (new vk0(new mm9(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = pm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            xc4.g(th, true);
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
            if (p65.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03dd A[LOOP:0: B:54:0x03db->B:55:0x03dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0168  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        kn5 kn5Var = new kn5(this, (byte) 19);
        sja sjaVar = this.simpleActionBar;
        boolean z = false;
        if (sjaVar != null) {
            sjaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(kn5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(kn5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b = this.y;
        byte b2 = 1;
        if (b == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, f2i.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        qy4 qy4Var = new qy4(this, context, frameLayout, b2);
        byte b3 = 2;
        qy4Var.setDelegate(new zw0(this, b3));
        this.fragmentView = qy4Var;
        qy4Var.addView(frameLayout, f2i.l(1.0f, -1, 0));
        o43 o43Var = new o43(context);
        this.w = o43Var;
        o43Var.setVisibility(w0() ? 0 : 8);
        qy4Var.addView(this.w, f2i.o(-1, jq7.G3));
        byte b4 = 10;
        if (b == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(md6.M0(2131747189, null));
            frameLayout2.setTag(Integer.valueOf(eve.U6));
            a89 a89Var = new a89(context, null);
            this.c = a89Var;
            a89Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new nt(b4, b2, z));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, f2i.c(-1.0f, -1));
            a89 a89Var2 = this.c;
            st stVar = new st((byte) 17, context, (Object) this);
            this.b = stVar;
            a89Var2.setAdapter(stVar);
            this.c.setOnItemClickListener(new ah4(this, (byte) 18));
        } else if (b == 1 || b == 2 || b == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            byte b5 = 4;
            if (aVar != null) {
                fwe.h(eve.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                fwe.l(this.actionBar, 1, eve.A6, null);
                fwe.l(this.actionBar, 3, eve.o8, null);
                this.actionBar.setCastShadows(false);
                t6 y = this.actionBar.y();
                if (b == 1) {
                    t7 a = y.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, md6.M0(2131747185, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new wq1(this, c8Var, b5));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, f2i.c(-1.0f, -1));
            p39 p39Var = new p39(context);
            this.a = p39Var;
            p39Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, jq7.E1, jq7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            p39 p39Var2 = this.a;
            if (!pm.Q1()) {
                Point point = pm.q;
                if (point.x < point.y) {
                    i = 0;
                    p39Var2.setVisibility(i);
                    linearLayout.addView(this.a, f2i.r(jq7.E1, jq7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = eve.A6;
                    fwe.X(textView, i2, null);
                    this.d.setTypeface(pm.o());
                    if (b != 1) {
                        boolean isEmpty = yda.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(md6.M0(2131751631, null));
                        } else {
                            textView2.setText(md6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(md6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, f2i.t(-2, -2, 1, 0, 16, 0, 0));
                    bue bueVar = new bue(context);
                    this.e = bueVar;
                    bueVar.setFactory(new xk3(context, b3));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, f2i.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    fwe.X(textView3, eve.xi, null);
                    textView3.setPadding(pm.M(32.0f), 0, pm.M(32.0f), 0);
                    byte b6 = 16;
                    textView3.setGravity((!x0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new gl6(context, b4));
                    textView3.setVisibility(b != 2 ? 0 : 8);
                    textView3.setText(md6.M0(2131750511, null));
                    frameLayout2.addView(textView3, f2i.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    mlf.b(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    fwe.X(this.r, eve.x6, null);
                    this.r.setText(md6.M0(2131747184, null));
                    this.r.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                    pm.Y3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    wx7 wx7Var = new wx7(context, null);
                    this.f = wx7Var;
                    wx7Var.setText(md6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    fwe.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!md6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    if (b != 1) {
                        this.I = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.I = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    fwe.v(this.h, eve.f6, null);
                    this.h.setCursorSize(pm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = pm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new xt0(this, b6));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, f2i.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    fwe.s(this.s, eve.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = eve.c6;
                    fwe.R(imageView2, eve.d0(getThemedColor(i3), 1, -1), null, fwe.M(i3), getResourceProvider());
                    pm.Y3(this.s, (b == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new l00(this, atomicBoolean, (byte) 7));
                    this.s.setOnClickListener(new iv5(this, atomicBoolean, (byte) 17));
                    linearLayout2.addView(this.s, f2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, f2i.c(-2.0f, -1));
                    frameLayout3.addView(this.f, f2i.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new u6(this, (byte) 18));
                    this.h.addTextChangedListener(new b28(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new c28((byte) 0));
                    xg6 xg6Var = new xg6((byte) 2, context, this);
                    this.n = xg6Var;
                    xg6Var.b(4, 10);
                    for (zj2 zj2Var : this.n.f) {
                        zj2Var.setShowSoftInputOnFocusCompat(!w0());
                        zj2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        zj2Var.setTextSize(1, 24.0f);
                        zj2Var.addTextChangedListener(new b28(this, (byte) 1));
                        zj2Var.setOnFocusChangeListener(new xx4(this, zj2Var, b2));
                    }
                    frameLayout3.addView(this.n, f2i.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, f2i.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b == 1) {
                        frameLayout2.setTag(Integer.valueOf(eve.X5));
                    }
                    jq4 jq4Var = new jq4(this.resourceProvider, context, false);
                    this.x = jq4Var;
                    mlf.b(jq4Var);
                    frameLayout2.addView(this.x, f2i.d(56, 56.0f, (!md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new gl6(this, (byte) 11));
                    n9f n9fVar = new n9f(context);
                    n9fVar.setTransformType(1);
                    n9fVar.setProgress(0.0f);
                    n9fVar.setColor(eve.v0(null, eve.I9, false));
                    n9fVar.setDrawBackground(false);
                    this.x.setContentDescription(md6.M0(2131747786, null));
                    this.x.addView(n9fVar, f2i.e(56, 56, 17));
                    jq4 jq4Var2 = this.x;
                    jq4Var2.a(jq4Var2);
                    G0();
                }
            }
            i = 8;
            p39Var2.setVisibility(i);
            linearLayout.addView(this.a, f2i.r(jq7.E1, jq7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = eve.A6;
            fwe.X(textView5, i22, null);
            this.d.setTypeface(pm.o());
            if (b != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, f2i.t(-2, -2, 1, 0, 16, 0, 0));
            bue bueVar2 = new bue(context);
            this.e = bueVar2;
            bueVar2.setFactory(new xk3(context, b3));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, f2i.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            fwe.X(textView32, eve.xi, null);
            textView32.setPadding(pm.M(32.0f), 0, pm.M(32.0f), 0);
            byte b62 = 16;
            textView32.setGravity((!x0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new gl6(context, b4));
            textView32.setVisibility(b != 2 ? 0 : 8);
            textView32.setText(md6.M0(2131750511, null));
            frameLayout2.addView(textView32, f2i.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            mlf.b(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            fwe.X(this.r, eve.x6, null);
            this.r.setText(md6.M0(2131747184, null));
            this.r.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
            pm.Y3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            wx7 wx7Var2 = new wx7(context, null);
            this.f = wx7Var2;
            wx7Var2.setText(md6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            fwe.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!md6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            if (b != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            fwe.v(this.h, eve.f6, null);
            this.h.setCursorSize(pm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = pm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new xt0(this, b62));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, f2i.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            fwe.s(this.s, eve.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = eve.c6;
            fwe.R(imageView22, eve.d0(getThemedColor(i32), 1, -1), null, fwe.M(i32), getResourceProvider());
            pm.Y3(this.s, (b == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new l00(this, atomicBoolean2, (byte) 7));
            this.s.setOnClickListener(new iv5(this, atomicBoolean2, (byte) 17));
            linearLayout22.addView(this.s, f2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, f2i.c(-2.0f, -1));
            frameLayout3.addView(this.f, f2i.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new u6(this, (byte) 18));
            this.h.addTextChangedListener(new b28(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new c28((byte) 0));
            xg6 xg6Var2 = new xg6((byte) 2, context, this);
            this.n = xg6Var2;
            xg6Var2.b(4, 10);
            while (r10 < r9) {
            }
            frameLayout3.addView(this.n, f2i.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, f2i.t(-1, -2, 1, 0, 32, 0, 72));
            if (b == 1) {
            }
            jq4 jq4Var3 = new jq4(this.resourceProvider, context, false);
            this.x = jq4Var3;
            mlf.b(jq4Var3);
            frameLayout2.addView(this.x, f2i.d(56, 56.0f, (!md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new gl6(this, (byte) 11));
            n9f n9fVar2 = new n9f(context);
            n9fVar2.setTransformType(1);
            n9fVar2.setProgress(0.0f);
            n9fVar2.setColor(eve.v0(null, eve.I9, false));
            n9fVar2.setDrawBackground(false);
            this.x.setContentDescription(md6.M0(2131747786, null));
            this.x.addView(n9fVar2, f2i.e(56, 56, 17));
            jq4 jq4Var22 = this.x;
            jq4Var22.a(jq4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.p0) {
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
    public final a89 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.U6));
        if (this.y != 0) {
            arrayList.add(new hwe(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
        }
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A8));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.y8));
        arrayList.add(new hwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.z8));
        arrayList.add(new hwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x6));
        arrayList.add(new hwe(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
        arrayList.add(new hwe(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
        arrayList.add(new hwe(this.c, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.c, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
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
        zj2[] zj2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        p39 p39Var = this.a;
        if (p39Var != null) {
            if (!pm.Q1()) {
                Point point = pm.q;
                if (point.x < point.y) {
                    i = 0;
                    p39Var.setVisibility(i);
                }
            }
            i = 8;
            p39Var.setVisibility(i);
        }
        xg6 xg6Var = this.n;
        if (xg6Var == null || (zj2VarArr = xg6Var.f) == null) {
            return;
        }
        for (zj2 zj2Var : zj2VarArr) {
            zj2Var.setShowSoftInputOnFocusCompat(!w0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        jq7.e().b(this, jq7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            jq7.e().n(this, jq7.p0);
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
        if (this.y != 0 && !w0()) {
            pm.i3(new y18(this, (byte) 6), 200L);
        }
        pm.a3(getParentActivity(), this.classGuid);
        if (w0()) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                fwe.l(editTextBoldCursor, 30, eve.f6, null);
            }
        } catch (Exception e) {
            xc4.g(e, true);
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
            xg6 xg6Var = this.n;
            zj2[] zj2VarArr = xg6Var.f;
            if (i >= zj2VarArr.length) {
                xg6Var.postDelayed(new qo7(this, runnable, (byte) 21), (zj2VarArr.length * 75) + 350);
                return;
            } else {
                zj2 zj2Var = zj2VarArr[i];
                zj2Var.postDelayed(new a28(zj2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final boolean w0() {
        if (!y0() || this.y == 0 || pm.S1()) {
            return false;
        }
        Point point = pm.q;
        return point.x < point.y && !pm.E1();
    }

    public final boolean x0() {
        byte b = this.y;
        return (b == 1 && this.H) || ((b == 2 || b == 3) && yda.p == 1);
    }

    public final boolean y0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && yda.p == 0);
    }

    public final /* synthetic */ void z0(gt7 gt7Var, int i) {
        int value = gt7Var.getValue();
        if (value == 0) {
            yda.w = 0;
        } else if (value == 1) {
            yda.w = 60;
        } else if (value == 2) {
            yda.w = jq7.W4;
        } else if (value == 3) {
            yda.w = 3600;
        } else if (value == 4) {
            yda.w = 18000;
        }
        this.b.g(i);
        yhf.h(this.currentAccount).u(false);
    }
}
