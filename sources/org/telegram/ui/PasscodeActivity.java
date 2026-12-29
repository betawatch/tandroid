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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements ax7 {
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
    public r7 U;
    public boolean V;
    public final y88 W;
    public z88 X;
    public xc6 Y;
    public nj4 Z;
    public lc9 a;
    private int autoLockRow;
    public n82 b;
    public ch9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public vke e;
    public w48 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public tm6 n;
    public TextView r;
    public ImageView s;
    public i73 w;
    public ru4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new y88(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        return !apa.q.isEmpty() ? new PasscodeActivity(2) : new v8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131751356, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131751355, null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131751354, null), new c18(this, (byte) 6));
                zeVar.show();
                ane.X((TextView) zeVar.d(-1), yle.k7, null);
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
                    String M02 = fj6.M0(2131753754, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    c08 c08Var = new c08(getParentActivity(), null);
                    c08Var.setMinValue(0);
                    c08Var.setMaxValue(4);
                    int i2 = apa.w;
                    if (i2 == 0) {
                        c08Var.setValue(0);
                    } else if (i2 == 60) {
                        c08Var.setValue(1);
                    } else if (i2 == 300) {
                        c08Var.setValue(2);
                    } else if (i2 == 3600) {
                        c08Var.setValue(3);
                    } else if (i2 == 18000) {
                        c08Var.setValue(4);
                    }
                    c08Var.setFormatter(new dn7((byte) 28));
                    alertDialog$Builder2.n(c08Var);
                    alertDialog$Builder2.g(fj6.M0(2131751277, null), new tg((Object) this, (Object) c08Var, i, (byte) 12));
                    showDialog(zeVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                apa.B = !apa.B;
                t9f.h(this.currentAccount).u(false);
                ((tie) view).setChecked(apa.B);
                return;
            }
            if (i == this.R) {
                apa.y = !apa.y;
                t9f.h(this.currentAccount).u(false);
                ((tie) view).setChecked(apa.y);
                ex7.e().k(ex7.p0, Boolean.FALSE);
                if (apa.y) {
                    return;
                }
                qk.r0(this, null, fj6.M0(2131745373, null), null);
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
                t9f.h(this.currentAccount).u(false);
                ((tie) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                ta taVar = new ta(view, X, b);
                fb5 fb5Var = F2.c;
                if (fb5Var == null) {
                    taVar.a(Boolean.FALSE);
                } else {
                    fb5.i.execute(new c81((Object) fb5Var, fb5Var.l(), z2, (Object) new fn3(taVar, (byte) 14), (byte) 1));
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
            for (im2 im2Var : this.n.f) {
                im2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        nm.F3(y0() ? 10.0f : 4.0f, y0() ? this.n : this.f, new y88(this, (byte) 3));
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
                nm.W3(this.r, true);
                for (im2 im2Var : this.n.f) {
                    im2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new y88(this, (byte) 0));
                return;
            }
            boolean isEmpty = apa.q.isEmpty();
            try {
                apa.u = new byte[16];
                Utilities.b.nextBytes(apa.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(apa.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(apa.u, 0, bArr, bytes.length + 16, 16);
                apa.q = Utilities.f(Utilities.o(length, bArr, 0));
            } catch (Exception e) {
                ug4.g(e, true);
            }
            apa.y = true;
            apa.p = this.H ? 1 : 0;
            apa.z();
            this.h.clearFocus();
            nm.x1(this.h);
            for (im2 im2Var2 : this.n.f) {
                im2Var2.clearFocus();
                nm.x1(im2Var2);
            }
            this.w.setEditText(null);
            u0(new z88(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = apa.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), fj6.a0("TooManyTries", null, 2131743450, fj6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (im2 im2Var3 : this.n.f) {
                    im2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!apa.g(code)) {
                apa.r();
                this.h.setText("");
                for (im2 im2Var4 : this.n.f) {
                    im2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            apa.t = 0;
            apa.z();
            this.h.clearFocus();
            nm.x1(this.h);
            for (im2 im2Var5 : this.n.f) {
                im2Var5.clearFocus();
                nm.x1(im2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                u0(new y88(this, (byte) 1));
            } else {
                u0(new y88(this, (byte) 2));
            }
        }
    }

    public final void D0() {
        if ((this.H && this.h.getText().length() == 0) || (!this.H && this.n.getCode().length() != 4)) {
            B0();
            return;
        }
        r7 r7Var = this.U;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(fj6.M0(2131751738, null));
        this.e.setText(nm.X2(fj6.M0(2131747188, null)));
        this.J = y0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (im2 im2Var : this.n.f) {
            im2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
        if (z) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
        } else {
            nm.D2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : nm.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? i63.f : tw3.e);
        duration.addUpdateListener(new na6(this, (byte) 13));
        duration.addListener(new wl4(this, z, (byte) 17));
        duration.start();
    }

    public final void F0() {
        if (y0()) {
            this.n.f[0].requestFocus();
            if (w0()) {
                return;
            }
            nm.J3(this.n.f[0]);
            return;
        }
        if (x0()) {
            this.h.requestFocus();
            nm.J3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = fj6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = fj6.M0(2131742602, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = fj6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(fj6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(fj6.M0(2131742602, null));
        } else if (!this.I) {
            this.e.a(fj6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (y0()) {
            nm.Y3(this.n, true, 1.0f, true, z);
            nm.Y3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            nm.Y3(this.n, false, 1.0f, true, z);
            nm.Y3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            z88 z88Var = new z88(this, z, b2);
            this.X = z88Var;
            nm.i3(z88Var, 3000L);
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
            if (new dl0(new cl0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = nm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            ug4.g(th, true);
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
            if (fb5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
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
        a8 a8Var;
        gz5 gz5Var = new gz5(this, (byte) 17);
        gva gvaVar = this.simpleActionBar;
        boolean z = false;
        if (gvaVar != null) {
            gvaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(gz5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(gz5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b = this.y;
        byte b2 = 1;
        if (b == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, euh.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        b98 b98Var = new b98(this, context, frameLayout);
        byte b3 = 2;
        b98Var.setDelegate(new ox0(this, b3));
        this.fragmentView = b98Var;
        b98Var.addView(frameLayout, euh.l(1.0f, -1, 0));
        i73 i73Var = new i73(context);
        this.w = i73Var;
        i73Var.setVisibility(w0() ? 0 : 8);
        b98Var.addView(this.w, euh.o(-1, ex7.G3));
        byte b4 = 10;
        if (b == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(fj6.M0(2131747189, null));
            frameLayout2.setTag(Integer.valueOf(yle.U6));
            ch9 ch9Var = new ch9(context, null);
            this.c = ch9Var;
            ch9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new lt((byte) 10, b2, z));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, euh.c(-1.0f, -1));
            ch9 ch9Var2 = this.c;
            n82 n82Var = new n82(this, context, (byte) 13);
            this.b = n82Var;
            ch9Var2.setAdapter(n82Var);
            this.c.setOnItemClickListener(new el4(this, (byte) 18));
        } else if (b == 1 || b == 2 || b == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                ane.h(yle.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                ane.l(this.actionBar, 1, yle.A6, null);
                ane.l(this.actionBar, 3, yle.o8, null);
                this.actionBar.setCastShadows(false);
                r6 y = this.actionBar.y();
                if (b == 1) {
                    r7 a = y.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    a8Var = a.e(1, R.drawable.msg_permissions, fj6.M0(2131747185, null));
                } else {
                    a8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new hb2(this, a8Var, b2));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, euh.c(-1.0f, -1));
            lc9 lc9Var = new lc9(context);
            this.a = lc9Var;
            lc9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, ex7.E1, ex7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            lc9 lc9Var2 = this.a;
            if (!nm.Q1()) {
                Point point = nm.q;
                if (point.x < point.y) {
                    i = 0;
                    lc9Var2.setVisibility(i);
                    linearLayout.addView(this.a, euh.r(ex7.E1, ex7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = yle.A6;
                    ane.X(textView, i2, null);
                    this.d.setTypeface(nm.o());
                    if (b != 1) {
                        boolean isEmpty = apa.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(fj6.M0(2131751631, null));
                        } else {
                            textView2.setText(fj6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(fj6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, euh.t(-2, -2, 1, 0, 16, 0, 0));
                    vke vkeVar = new vke(context);
                    this.e = vkeVar;
                    vkeVar.setFactory(new vn3(context, b3));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, euh.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    ane.X(textView3, yle.xi, null);
                    textView3.setPadding(nm.M(32.0f), 0, nm.M(32.0f), 0);
                    byte b5 = 16;
                    textView3.setGravity((!x0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new cr6(context, b4));
                    textView3.setVisibility(b != 2 ? 0 : 8);
                    textView3.setText(fj6.M0(2131750511, null));
                    frameLayout2.addView(textView3, euh.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    cc7.b(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    ane.X(this.r, yle.x6, null);
                    this.r.setText(fj6.M0(2131747184, null));
                    this.r.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                    nm.Y3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    w48 w48Var = new w48(context, null);
                    this.f = w48Var;
                    w48Var.setText(fj6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    ane.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!fj6.a0 ? 5 : 3);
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
                    ane.v(this.h, yle.f6, null);
                    this.h.setCursorSize(nm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = nm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new lu0(this, b5));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, euh.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    ane.s(this.s, yle.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = yle.c6;
                    ane.R(imageView2, yle.d0(getThemedColor(i3), 1, -1), null, ane.M(i3), getResourceProvider());
                    nm.Y3(this.s, (b == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new q00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new wy5(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, euh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, euh.c(-2.0f, -1));
                    frameLayout3.addView(this.f, euh.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new s6(this, (byte) 18));
                    this.h.addTextChangedListener(new c98(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new d98((byte) 0));
                    tm6 tm6Var = new tm6((byte) 2, context, this);
                    this.n = tm6Var;
                    tm6Var.b(4, 10);
                    for (im2 im2Var : this.n.f) {
                        im2Var.setShowSoftInputOnFocusCompat(!w0());
                        im2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        im2Var.setTextSize(1, 24.0f);
                        im2Var.addTextChangedListener(new c98(this, (byte) 1));
                        im2Var.setOnFocusChangeListener(new h25(this, im2Var, b2));
                    }
                    frameLayout3.addView(this.n, euh.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, euh.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b == 1) {
                        frameLayout2.setTag(Integer.valueOf(yle.X5));
                    }
                    ru4 ru4Var = new ru4(this.resourceProvider, context, false);
                    this.x = ru4Var;
                    cc7.b(ru4Var);
                    frameLayout2.addView(this.x, euh.d(56, 56.0f, (!fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new cr6(this, (byte) 11));
                    c1f c1fVar = new c1f(context);
                    c1fVar.setTransformType(1);
                    c1fVar.setProgress(0.0f);
                    c1fVar.setColor(yle.v0(null, yle.I9, false));
                    c1fVar.setDrawBackground(false);
                    this.x.setContentDescription(fj6.M0(2131747786, null));
                    this.x.addView(c1fVar, euh.e(56, 56, 17));
                    ru4 ru4Var2 = this.x;
                    ru4Var2.a(ru4Var2);
                    G0();
                }
            }
            i = 8;
            lc9Var2.setVisibility(i);
            linearLayout.addView(this.a, euh.r(ex7.E1, ex7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = yle.A6;
            ane.X(textView5, i22, null);
            this.d.setTypeface(nm.o());
            if (b != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, euh.t(-2, -2, 1, 0, 16, 0, 0));
            vke vkeVar2 = new vke(context);
            this.e = vkeVar2;
            vkeVar2.setFactory(new vn3(context, b3));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, euh.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            ane.X(textView32, yle.xi, null);
            textView32.setPadding(nm.M(32.0f), 0, nm.M(32.0f), 0);
            byte b52 = 16;
            textView32.setGravity((!x0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new cr6(context, b4));
            textView32.setVisibility(b != 2 ? 0 : 8);
            textView32.setText(fj6.M0(2131750511, null));
            frameLayout2.addView(textView32, euh.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            cc7.b(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            ane.X(this.r, yle.x6, null);
            this.r.setText(fj6.M0(2131747184, null));
            this.r.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
            nm.Y3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            w48 w48Var2 = new w48(context, null);
            this.f = w48Var2;
            w48Var2.setText(fj6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            ane.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!fj6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b62 = 6;
            if (b != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            ane.v(this.h, yle.f6, null);
            this.h.setCursorSize(nm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = nm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new lu0(this, b52));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, euh.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            ane.s(this.s, yle.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = yle.c6;
            ane.R(imageView22, yle.d0(getThemedColor(i32), 1, -1), null, ane.M(i32), getResourceProvider());
            nm.Y3(this.s, (b == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new q00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new wy5(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, euh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, euh.c(-2.0f, -1));
            frameLayout3.addView(this.f, euh.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new s6(this, (byte) 18));
            this.h.addTextChangedListener(new c98(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new d98((byte) 0));
            tm6 tm6Var2 = new tm6((byte) 2, context, this);
            this.n = tm6Var2;
            tm6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, euh.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, euh.t(-1, -2, 1, 0, 32, 0, 72));
            if (b == 1) {
            }
            ru4 ru4Var3 = new ru4(this.resourceProvider, context, false);
            this.x = ru4Var3;
            cc7.b(ru4Var3);
            frameLayout2.addView(this.x, euh.d(56, 56.0f, (!fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new cr6(this, (byte) 11));
            c1f c1fVar2 = new c1f(context);
            c1fVar2.setTransformType(1);
            c1fVar2.setProgress(0.0f);
            c1fVar2.setColor(yle.v0(null, yle.I9, false));
            c1fVar2.setDrawBackground(false);
            this.x.setContentDescription(fj6.M0(2131747786, null));
            this.x.addView(c1fVar2, euh.e(56, 56, 17));
            ru4 ru4Var22 = this.x;
            ru4Var22.a(ru4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                n82 n82Var = this.b;
                if (n82Var != null) {
                    n82Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        if (this.y != 0) {
            arrayList.add(new cne(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        }
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A8));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.y8));
        arrayList.add(new cne(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.z8));
        arrayList.add(new cne(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x6));
        arrayList.add(new cne(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
        arrayList.add(new cne(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
        arrayList.add(new cne(this.c, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.c, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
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
        im2[] im2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        lc9 lc9Var = this.a;
        if (lc9Var != null) {
            if (!nm.Q1()) {
                Point point = nm.q;
                if (point.x < point.y) {
                    i = 0;
                    lc9Var.setVisibility(i);
                }
            }
            i = 8;
            lc9Var.setVisibility(i);
        }
        tm6 tm6Var = this.n;
        if (tm6Var == null || (im2VarArr = tm6Var.f) == null) {
            return;
        }
        for (im2 im2Var : im2VarArr) {
            im2Var.setShowSoftInputOnFocusCompat(!w0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        ex7.e().b(this, ex7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ex7.e().n(this, ex7.p0);
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nm.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.b;
        if (n82Var != null) {
            n82Var.f();
        }
        if (this.y != 0 && !w0()) {
            nm.i3(new y88(this, (byte) 6), 200L);
        }
        nm.a3(getParentActivity(), this.classGuid);
        if (w0()) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                ane.l(editTextBoldCursor, 30, yle.f6, null);
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
            tm6 tm6Var = this.n;
            im2[] im2VarArr = tm6Var.f;
            if (i >= im2VarArr.length) {
                tm6Var.postDelayed(new lv7(this, runnable, (byte) 21), (im2VarArr.length * 75) + 350);
                return;
            } else {
                im2 im2Var = im2VarArr[i];
                im2Var.postDelayed(new a98(im2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final boolean w0() {
        if (!y0() || this.y == 0 || nm.S1()) {
            return false;
        }
        Point point = nm.q;
        return point.x < point.y && !nm.E1();
    }

    public final boolean x0() {
        byte b = this.y;
        return (b == 1 && this.H) || ((b == 2 || b == 3) && apa.p == 1);
    }

    public final boolean y0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && apa.p == 0);
    }

    public final /* synthetic */ void z0(c08 c08Var, int i) {
        int value = c08Var.getValue();
        if (value == 0) {
            apa.w = 0;
        } else if (value == 1) {
            apa.w = 60;
        } else if (value == 2) {
            apa.w = ex7.W4;
        } else if (value == 3) {
            apa.w = 3600;
        } else if (value == 4) {
            apa.w = 18000;
        }
        this.b.g(i);
        t9f.h(this.currentAccount).u(false);
    }
}
