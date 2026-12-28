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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements uv7 {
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
    public final g78 W;
    public h78 X;
    public tc6 Y;
    public mj4 Z;
    public sa9 a;
    private int autoLockRow;
    public m82 b;
    public kf9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public xhe e;
    public f38 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public zl6 n;
    public TextView r;
    public ImageView s;
    public h73 w;
    public qu4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new g78(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e v0() {
        return !fna.q.isEmpty() ? new PasscodeActivity(2) : new v8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 2;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131751356, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131751355, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131751354, null), new e58(this, b));
                zeVar.show();
                cke.X((TextView) zeVar.d(-1), aje.k7, null);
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
                    String M02 = ki6.M0(2131753754, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    wy7 wy7Var = new wy7(getParentActivity(), null);
                    wy7Var.setMinValue(0);
                    wy7Var.setMaxValue(4);
                    int i2 = fna.w;
                    if (i2 == 0) {
                        wy7Var.setValue(0);
                    } else if (i2 == 60) {
                        wy7Var.setValue(1);
                    } else if (i2 == 300) {
                        wy7Var.setValue(2);
                    } else if (i2 == 3600) {
                        wy7Var.setValue(3);
                    } else if (i2 == 18000) {
                        wy7Var.setValue(4);
                    }
                    wy7Var.setFormatter(new yl7((byte) 29));
                    alertDialog$Builder2.n(wy7Var);
                    alertDialog$Builder2.g(ki6.M0(2131751277, null), new tg((Object) this, (Object) wy7Var, i, (byte) 12));
                    showDialog(zeVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                fna.B = !fna.B;
                b6f.h(this.currentAccount).u(false);
                ((xfe) view).setChecked(fna.B);
                return;
            }
            if (i == this.R) {
                fna.y = !fna.y;
                b6f.h(this.currentAccount).u(false);
                ((xfe) view).setChecked(fna.y);
                yv7.e().k(yv7.p0, Boolean.FALSE);
                if (fna.y) {
                    return;
                }
                qk.r0(this, null, ki6.M0(2131745406, null), null);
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
                b6f.h(this.currentAccount).u(false);
                ((xfe) view).setChecked(F.Y());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c F2 = org.telegram.ui.Wallet.c.F(this.currentAccount);
                boolean X = F2.X();
                boolean z2 = !X;
                ta taVar = new ta(view, X, b2);
                db5 db5Var = F2.c;
                if (db5Var == null) {
                    taVar.a(Boolean.FALSE);
                } else {
                    db5.i.execute(new b81((Object) db5Var, db5Var.l(), z2, (Object) new en3(taVar, (byte) 14), (byte) 1));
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
            for (hm2 hm2Var : this.n.f) {
                hm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        nm.F3(y0() ? 10.0f : 4.0f, y0() ? this.n : this.f, new g78(this, (byte) 3));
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
                for (hm2 hm2Var : this.n.f) {
                    hm2Var.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new g78(this, (byte) 0));
                return;
            }
            boolean isEmpty = fna.q.isEmpty();
            try {
                fna.u = new byte[16];
                Utilities.b.nextBytes(fna.u);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(fna.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(fna.u, 0, bArr, bytes.length + 16, 16);
                fna.q = Utilities.f(Utilities.o(length, bArr, 0));
            } catch (Exception e) {
                tg4.g(e, true);
            }
            fna.y = true;
            fna.p = this.H ? 1 : 0;
            fna.z();
            this.h.clearFocus();
            nm.x1(this.h);
            for (hm2 hm2Var2 : this.n.f) {
                hm2Var2.clearFocus();
                nm.x1(hm2Var2);
            }
            this.w.setEditText(null);
            u0(new h78(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = fna.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), ki6.a0("TooManyTries", null, 2131743484, ki6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (hm2 hm2Var3 : this.n.f) {
                    hm2Var3.setText("");
                }
                this.h.setText("");
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!fna.g(code)) {
                fna.r();
                this.h.setText("");
                for (hm2 hm2Var4 : this.n.f) {
                    hm2Var4.setText("");
                }
                if (y0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            fna.t = 0;
            fna.z();
            this.h.clearFocus();
            nm.x1(this.h);
            for (hm2 hm2Var5 : this.n.f) {
                hm2Var5.clearFocus();
                nm.x1(hm2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                u0(new g78(this, (byte) 1));
            } else {
                u0(new g78(this, (byte) 2));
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
        this.d.setText(ki6.M0(2131751738, null));
        this.e.setText(nm.X2(ki6.M0(2131747221, null)));
        this.J = y0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (hm2 hm2Var : this.n.f) {
            hm2Var.setText("");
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
        duration.setInterpolator(z ? h63.f : sw3.e);
        duration.addUpdateListener(new ja6(this, (byte) 13));
        duration.addListener(new vl4(this, z, (byte) 17));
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
            charSequence = ki6.M0(2131751034, null);
        } else if (b == 3) {
            charSequence = ki6.M0(2131742637, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = ki6.M0(!this.H ? 2131751630 : 2131751629, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(ki6.M0(2131751034, null), z, false);
        } else if (b == 3) {
            this.e.setText(ki6.M0(2131742637, null));
        } else if (!this.I) {
            this.e.a(ki6.M0(this.H ? 2131751629 : 2131751630, null), z, false);
        }
        if (y0()) {
            nm.Y3(this.n, true, 1.0f, true, z);
            nm.Y3(this.f, false, 1.0f, true, z);
        } else if (x0()) {
            nm.Y3(this.n, false, 1.0f, true, z);
            nm.Y3(this.f, true, 1.0f, true, z);
        }
        if (x0()) {
            h78 h78Var = new h78(this, z, b2);
            this.X = h78Var;
            nm.i3(h78Var, 3000L);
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
            tg4.g(th, true);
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
            if (db5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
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
        a8 a8Var;
        byte b = 16;
        fz5 fz5Var = new fz5(this, b);
        mta mtaVar = this.simpleActionBar;
        boolean z = false;
        if (mtaVar != null) {
            mtaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(fz5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(fz5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b2 = this.y;
        byte b3 = 1;
        if (b2 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, nqh.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        j78 j78Var = new j78(this, context, frameLayout);
        byte b4 = 2;
        j78Var.setDelegate(new ox0(this, b4));
        this.fragmentView = j78Var;
        j78Var.addView(frameLayout, nqh.l(1.0f, -1, 0));
        h73 h73Var = new h73(context);
        this.w = h73Var;
        h73Var.setVisibility(w0() ? 0 : 8);
        j78Var.addView(this.w, nqh.o(-1, yv7.G3));
        byte b5 = 10;
        if (b2 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(ki6.M0(2131747222, null));
            frameLayout2.setTag(Integer.valueOf(aje.U6));
            kf9 kf9Var = new kf9(context, null);
            this.c = kf9Var;
            kf9Var.z1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new lt((byte) 10, b3, z));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, nqh.c(-1.0f, -1));
            kf9 kf9Var2 = this.c;
            m82 m82Var = new m82(this, context, (byte) 13);
            this.b = m82Var;
            kf9Var2.setAdapter(m82Var);
            this.c.setOnItemClickListener(new dl4(this, (byte) 18));
        } else if (b2 == 1 || b2 == 2 || b2 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                cke.h(aje.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                cke.l(this.actionBar, 1, aje.A6, null);
                cke.l(this.actionBar, 3, aje.o8, null);
                this.actionBar.setCastShadows(false);
                r6 y = this.actionBar.y();
                if (b2 == 1) {
                    r7 a = y.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    a8Var = a.e(1, R.drawable.msg_permissions, ki6.M0(2131747218, null));
                } else {
                    a8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new gb2(this, a8Var, b3));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, nqh.c(-1.0f, -1));
            sa9 sa9Var = new sa9(context);
            this.a = sa9Var;
            sa9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, yv7.E1, yv7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            sa9 sa9Var2 = this.a;
            if (!nm.Q1()) {
                Point point = nm.q;
                if (point.x < point.y) {
                    i = 0;
                    sa9Var2.setVisibility(i);
                    linearLayout.addView(this.a, nqh.r(yv7.E1, yv7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = aje.A6;
                    cke.X(textView, i2, null);
                    this.d.setTypeface(nm.o());
                    if (b2 != 1) {
                        boolean isEmpty = fna.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(ki6.M0(2131751631, null));
                        } else {
                            textView2.setText(ki6.M0(2131751042, null));
                        }
                    } else {
                        this.d.setText(ki6.M0(2131751035, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, nqh.t(-2, -2, 1, 0, 16, 0, 0));
                    xhe xheVar = new xhe(context);
                    this.e = xheVar;
                    xheVar.setFactory(new un3(context, b4));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, nqh.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    cke.X(textView3, aje.xi, null);
                    textView3.setPadding(nm.M(32.0f), 0, nm.M(32.0f), 0);
                    textView3.setGravity((!x0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new hq6(context, b5));
                    textView3.setVisibility(b2 != 2 ? 0 : 8);
                    textView3.setText(ki6.M0(2131750511, null));
                    frameLayout2.addView(textView3, nqh.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    wa7.b(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    cke.X(this.r, aje.x6, null);
                    this.r.setText(ki6.M0(2131747217, null));
                    this.r.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                    nm.Y3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    f38 f38Var = new f38(context, null);
                    this.f = f38Var;
                    f38Var.setText(ki6.M0(2131751039, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    cke.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!ki6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b6 = 6;
                    if (b2 != 1) {
                        this.I = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.I = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    cke.v(this.h, aje.f6, null);
                    this.h.setCursorSize(nm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = nm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new lu0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, nqh.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    cke.s(this.s, aje.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = aje.c6;
                    cke.R(imageView2, aje.d0(getThemedColor(i3), 1, -1), null, cke.M(i3), getResourceProvider());
                    nm.Y3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new q00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new vy5(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, nqh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, nqh.c(-2.0f, -1));
                    frameLayout3.addView(this.f, nqh.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new s6(this, (byte) 18));
                    this.h.addTextChangedListener(new k78(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new l78((byte) 0));
                    zl6 zl6Var = new zl6((byte) 2, context, this);
                    this.n = zl6Var;
                    zl6Var.b(4, 10);
                    for (hm2 hm2Var : this.n.f) {
                        hm2Var.setShowSoftInputOnFocusCompat(!w0());
                        hm2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        hm2Var.setTextSize(1, 24.0f);
                        hm2Var.addTextChangedListener(new k78(this, (byte) 1));
                        hm2Var.setOnFocusChangeListener(new g25(this, hm2Var, b3));
                    }
                    frameLayout3.addView(this.n, nqh.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, nqh.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b2 == 1) {
                        frameLayout2.setTag(Integer.valueOf(aje.X5));
                    }
                    qu4 qu4Var = new qu4(this.resourceProvider, context, false);
                    this.x = qu4Var;
                    wa7.b(qu4Var);
                    frameLayout2.addView(this.x, nqh.d(56, 56.0f, (!ki6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new hq6(this, (byte) 11));
                    zxe zxeVar = new zxe(context);
                    zxeVar.setTransformType(1);
                    zxeVar.setProgress(0.0f);
                    zxeVar.setColor(aje.v0(null, aje.I9, false));
                    zxeVar.setDrawBackground(false);
                    this.x.setContentDescription(ki6.M0(2131747819, null));
                    this.x.addView(zxeVar, nqh.e(56, 56, 17));
                    qu4 qu4Var2 = this.x;
                    qu4Var2.a(qu4Var2);
                    G0();
                }
            }
            i = 8;
            sa9Var2.setVisibility(i);
            linearLayout.addView(this.a, nqh.r(yv7.E1, yv7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = aje.A6;
            cke.X(textView5, i22, null);
            this.d.setTypeface(nm.o());
            if (b2 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, nqh.t(-2, -2, 1, 0, 16, 0, 0));
            xhe xheVar2 = new xhe(context);
            this.e = xheVar2;
            xheVar2.setFactory(new un3(context, b4));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, nqh.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            cke.X(textView32, aje.xi, null);
            textView32.setPadding(nm.M(32.0f), 0, nm.M(32.0f), 0);
            textView32.setGravity((!x0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new hq6(context, b5));
            textView32.setVisibility(b2 != 2 ? 0 : 8);
            textView32.setText(ki6.M0(2131750511, null));
            frameLayout2.addView(textView32, nqh.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            wa7.b(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            cke.X(this.r, aje.x6, null);
            this.r.setText(ki6.M0(2131747217, null));
            this.r.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
            nm.Y3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            f38 f38Var2 = new f38(context, null);
            this.f = f38Var2;
            f38Var2.setText(ki6.M0(2131751039, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            cke.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!ki6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b62 = 6;
            if (b2 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            cke.v(this.h, aje.f6, null);
            this.h.setCursorSize(nm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = nm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new lu0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, nqh.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            cke.s(this.s, aje.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = aje.c6;
            cke.R(imageView22, aje.d0(getThemedColor(i32), 1, -1), null, cke.M(i32), getResourceProvider());
            nm.Y3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new q00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new vy5(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, nqh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, nqh.c(-2.0f, -1));
            frameLayout3.addView(this.f, nqh.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new s6(this, (byte) 18));
            this.h.addTextChangedListener(new k78(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new l78((byte) 0));
            zl6 zl6Var2 = new zl6((byte) 2, context, this);
            this.n = zl6Var2;
            zl6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, nqh.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, nqh.t(-1, -2, 1, 0, 32, 0, 72));
            if (b2 == 1) {
            }
            qu4 qu4Var3 = new qu4(this.resourceProvider, context, false);
            this.x = qu4Var3;
            wa7.b(qu4Var3);
            frameLayout2.addView(this.x, nqh.d(56, 56.0f, (!ki6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new hq6(this, (byte) 11));
            zxe zxeVar2 = new zxe(context);
            zxeVar2.setTransformType(1);
            zxeVar2.setProgress(0.0f);
            zxeVar2.setColor(aje.v0(null, aje.I9, false));
            zxeVar2.setDrawBackground(false);
            this.x.setContentDescription(ki6.M0(2131747819, null));
            this.x.addView(zxeVar2, nqh.e(56, 56, 17));
            qu4 qu4Var22 = this.x;
            qu4Var22.a(qu4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                m82 m82Var = this.b;
                if (m82Var != null) {
                    m82Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        if (this.y != 0) {
            arrayList.add(new eke(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        }
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A8));
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.y8));
        arrayList.add(new eke(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.z8));
        arrayList.add(new eke(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x6));
        arrayList.add(new eke(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
        arrayList.add(new eke(this.c, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.c, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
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
        hm2[] hm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(w0(), false);
        sa9 sa9Var = this.a;
        if (sa9Var != null) {
            if (!nm.Q1()) {
                Point point = nm.q;
                if (point.x < point.y) {
                    i = 0;
                    sa9Var.setVisibility(i);
                }
            }
            i = 8;
            sa9Var.setVisibility(i);
        }
        zl6 zl6Var = this.n;
        if (zl6Var == null || (hm2VarArr = zl6Var.f) == null) {
            return;
        }
        for (hm2 hm2Var : hm2VarArr) {
            hm2Var.setShowSoftInputOnFocusCompat(!w0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        yv7.e().b(this, yv7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            yv7.e().n(this, yv7.p0);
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
        m82 m82Var = this.b;
        if (m82Var != null) {
            m82Var.f();
        }
        if (this.y != 0 && !w0()) {
            nm.i3(new g78(this, (byte) 6), 200L);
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
                cke.l(editTextBoldCursor, 30, aje.f6, null);
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
            zl6 zl6Var = this.n;
            hm2[] hm2VarArr = zl6Var.f;
            if (i >= hm2VarArr.length) {
                zl6Var.postDelayed(new wu7(this, runnable, (byte) 16), (hm2VarArr.length * 75) + 350);
                return;
            } else {
                hm2 hm2Var = hm2VarArr[i];
                hm2Var.postDelayed(new i78(hm2Var, (byte) 0), i * 75);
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
        return (b == 1 && this.H) || ((b == 2 || b == 3) && fna.p == 1);
    }

    public final boolean y0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && fna.p == 0);
    }

    public final /* synthetic */ void z0(wy7 wy7Var, int i) {
        int value = wy7Var.getValue();
        if (value == 0) {
            fna.w = 0;
        } else if (value == 1) {
            fna.w = 60;
        } else if (value == 2) {
            fna.w = yv7.W4;
        } else if (value == 3) {
            fna.w = 3600;
        } else if (value == 4) {
            fna.w = 18000;
        }
        this.b.g(i);
        b6f.h(this.currentAccount).u(false);
    }
}
