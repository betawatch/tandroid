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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements r18 {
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
    public final qd8 W;
    public rd8 X;
    public uh6 Y;
    public hm4 Z;
    public ei9 a;
    private int autoLockRow;
    public w92 b;
    public bn9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public f5c e;
    public l98 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public dr6 n;
    public TextView r;
    public ImageView s;
    public i93 w;
    public sx4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.H = false;
        this.I = false;
        this.W = new qd8(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e u0() {
        return !hwa.r.isEmpty() ? new PasscodeActivity(2) : new x8(6);
    }

    public final void A0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 0;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = on6.M0(2131751392, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131751391, null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131751390, null), new td8(this, b));
                eeVar.show();
                m7c.X((TextView) eeVar.d(-1), j6c.k7, null);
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
                    String M02 = on6.M0(2131753786, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = M02;
                    s48 s48Var = new s48(getParentActivity(), null);
                    s48Var.setMinValue(0);
                    s48Var.setMaxValue(4);
                    int i2 = hwa.x;
                    if (i2 == 0) {
                        s48Var.setValue(0);
                    } else if (i2 == 60) {
                        s48Var.setValue(1);
                    } else if (i2 == 300) {
                        s48Var.setValue(2);
                    } else if (i2 == 3600) {
                        s48Var.setValue(3);
                    } else if (i2 == 18000) {
                        s48Var.setValue(4);
                    }
                    s48Var.setFormatter(new tr7((byte) 29));
                    alertDialog$Builder2.n(s48Var);
                    alertDialog$Builder2.g(on6.M0(2131751313, null), new xf((Object) this, (Object) s48Var, i, (byte) 12));
                    showDialog(eeVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                hwa.C = !hwa.C;
                ztc.h(this.currentAccount).u(false);
                ((f3c) view).setChecked(hwa.C);
                return;
            }
            if (i == this.R) {
                hwa.z = !hwa.z;
                ztc.h(this.currentAccount).u(false);
                ((f3c) view).setChecked(hwa.z);
                v18.e().k(v18.p0, Boolean.FALSE);
                if (hwa.z) {
                    return;
                }
                ek.r0(this, null, on6.M0(2131745448, null), null);
                return;
            }
            if (i == this.N) {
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
                ztc.h(this.currentAccount).u(false);
                ((f3c) view).setChecked(D.V());
                return;
            }
            if (i == this.O) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                va vaVar = new va(b2, view, U);
                ge5 ge5Var = D2.c;
                if (ge5Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    ge5.i.execute(new m81((Object) ge5Var, ge5Var.l(), z2, (Object) new gp3(vaVar, (byte) 14), (byte) 1));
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
        if (x0()) {
            for (co2 co2Var : this.n.f) {
                co2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        cm.D3(x0() ? 10.0f : 4.0f, x0() ? this.n : this.f, new qd8(this, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0() {
        if (w0() && this.h.getText().length() == 0) {
            B0();
            return;
        }
        String code = x0() ? this.n.getCode() : this.h.getText().toString();
        byte b = this.y;
        Object[] objArr = 0;
        if (b == 1) {
            if (!this.J.equals(code)) {
                cm.U3(this.r, true);
                for (co2 co2Var : this.n.f) {
                    co2Var.setText("");
                }
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                B0();
                this.n.removeCallbacks(this.W);
                this.n.post(new qd8(this, (byte) 0));
                return;
            }
            boolean isEmpty = hwa.r.isEmpty();
            try {
                hwa.v = new byte[16];
                Utilities.b.nextBytes(hwa.v);
                byte[] bytes = this.J.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(hwa.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(hwa.v, 0, bArr, bytes.length + 16, 16);
                hwa.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                pj4.g(e, true);
            }
            hwa.z = true;
            hwa.q = this.H ? 1 : 0;
            hwa.x();
            this.h.clearFocus();
            cm.w1(this.h);
            for (co2 co2Var2 : this.n.f) {
                co2Var2.clearFocus();
                cm.w1(co2Var2);
            }
            this.w.setEditText(null);
            t0(new rd8(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = hwa.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), on6.a0("TooManyTries", null, 2131743557, on6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (co2 co2Var3 : this.n.f) {
                    co2Var3.setText("");
                }
                this.h.setText("");
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            if (!hwa.g(code)) {
                hwa.r();
                this.h.setText("");
                for (co2 co2Var4 : this.n.f) {
                    co2Var4.setText("");
                }
                if (x0()) {
                    this.n.f[0].requestFocus();
                }
                B0();
                return;
            }
            hwa.u = 0;
            hwa.x();
            this.h.clearFocus();
            cm.w1(this.h);
            for (co2 co2Var5 : this.n.f) {
                co2Var5.clearFocus();
                cm.w1(co2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                t0(new qd8(this, (byte) 1));
            } else {
                t0(new qd8(this, (byte) 2));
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
        this.d.setText(on6.M0(2131751774, null));
        this.e.setText(cm.V2(on6.M0(2131747262, null)));
        this.J = x0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (co2 co2Var : this.n.f) {
            co2Var.setText("");
        }
        F0();
        this.I = true;
    }

    public final void E0(boolean z, boolean z2) {
        if (z) {
            cm.w1(this.fragmentView);
            cm.Z2(getParentActivity(), this.classGuid);
        } else {
            cm.C2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : cm.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? i83.f : ry3.e);
        duration.addUpdateListener(new yk6(this, (byte) 11));
        duration.addListener(new ro4((byte) 17, this, z));
        duration.start();
    }

    public final void F0() {
        if (x0()) {
            this.n.f[0].requestFocus();
            if (v0()) {
                return;
            }
            cm.H3(this.n.f[0]);
            return;
        }
        if (w0()) {
            this.h.requestFocus();
            cm.H3(this.h);
        }
    }

    public final void G0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = on6.M0(2131751070, null);
        } else if (b == 3) {
            charSequence = on6.M0(2131742710, null);
        } else if (this.I) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = on6.M0(!this.H ? 2131751666 : 2131751665, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(on6.M0(2131751070, null), z, false);
        } else if (b == 3) {
            this.e.setText(on6.M0(2131742710, null));
        } else if (!this.I) {
            this.e.a(on6.M0(this.H ? 2131751665 : 2131751666, null), z, false);
        }
        if (x0()) {
            cm.W3(this.n, true, 1.0f, true, z);
            cm.W3(this.f, false, 1.0f, true, z);
        } else if (w0()) {
            cm.W3(this.n, false, 1.0f, true, z);
            cm.W3(this.f, true, 1.0f, true, z);
        }
        if (w0()) {
            rd8 rd8Var = new rd8(this, z, b2);
            this.X = rd8Var;
            cm.g3(rd8Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        E0(v0(), z);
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
            if (new al0(new zk0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = cm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.T;
                    this.T = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        int i2 = this.T;
        this.autoLockRow = i2;
        this.T = i2 + 2;
        this.L = i2 + 1;
        if (getMessagesController().q4.x0.f) {
            int i3 = this.T;
            this.M = i3;
            this.T = i3 + 2;
            this.N = i3 + 1;
            if (ge5.i(org.telegram.messenger.a.b)) {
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
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03d8 A[LOOP:0: B:54:0x03d6->B:55:0x03d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        t36 t36Var = new t36(this, (byte) 17);
        z2b z2bVar = this.simpleActionBar;
        byte b = 0;
        boolean z = false;
        if (z2bVar != null) {
            z2bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(t36Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(t36Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b2 = this.y;
        byte b3 = 1;
        if (b2 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, zdf.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        ud8 ud8Var = new ud8(this, context, frameLayout);
        byte b4 = 2;
        ud8Var.setDelegate(new ux0(this, b4));
        this.fragmentView = ud8Var;
        ud8Var.addView(frameLayout, zdf.l(1.0f, -1, 0));
        i93 i93Var = new i93(context);
        this.w = i93Var;
        i93Var.setVisibility(v0() ? 0 : 8);
        ud8Var.addView(this.w, zdf.o(-1, v18.G3));
        if (b2 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(on6.M0(2131747263, null));
            frameLayout2.setTag(Integer.valueOf(j6c.U6));
            bn9 bn9Var = new bn9(context, null);
            this.c = bn9Var;
            bn9Var.y1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new zs((byte) 10, b3, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, zdf.c(-1.0f, -1));
            bn9 bn9Var2 = this.c;
            w92 w92Var = new w92(this, context, r15);
            this.b = w92Var;
            bn9Var2.setAdapter(w92Var);
            this.c.setOnItemClickListener(new qo4(this, (byte) 17));
        } else if (b2 == 1 || b2 == 2 || b2 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                m7c.h(j6c.X5, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                m7c.l(this.actionBar, 1, j6c.A6, null);
                m7c.l(this.actionBar, 3, j6c.o8, null);
                this.actionBar.setCastShadows(false);
                s6 w = this.actionBar.w();
                if (b2 == 1) {
                    t7 a = w.a(0, R.drawable.ic_ab_other);
                    this.U = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, on6.M0(2131747259, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new vd8(this, c8Var, b));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, zdf.c(-1.0f, -1));
            ei9 ei9Var = new ei9(context);
            this.a = ei9Var;
            ei9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, v18.E1, v18.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            ei9 ei9Var2 = this.a;
            if (!cm.P1()) {
                Point point = cm.q;
                if (point.x < point.y) {
                    i = 0;
                    ei9Var2.setVisibility(i);
                    linearLayout.addView(this.a, zdf.r(v18.E1, v18.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = j6c.A6;
                    m7c.X(textView, i2, null);
                    this.d.setTypeface(cm.o());
                    if (b2 != 1) {
                        boolean isEmpty = hwa.r.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(on6.M0(2131751667, null));
                        } else {
                            textView2.setText(on6.M0(2131751078, null));
                        }
                    } else {
                        this.d.setText(on6.M0(2131751071, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, zdf.t(-2, -2, 1, 0, 16, 0, 0));
                    f5c f5cVar = new f5c(context);
                    this.e = f5cVar;
                    f5cVar.setFactory(new wp3(context, b4));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, zdf.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    m7c.X(textView3, j6c.xi, null);
                    textView3.setPadding(cm.M(32.0f), 0, cm.M(32.0f), 0);
                    byte b5 = 16;
                    textView3.setGravity((!w0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new k67(context, r15));
                    textView3.setVisibility(b2 == 2 ? (byte) 0 : (byte) 8);
                    textView3.setText(on6.M0(2131750547, null));
                    frameLayout2.addView(textView3, zdf.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    e29.w(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    m7c.X(this.r, j6c.x6, null);
                    this.r.setText(on6.M0(2131747258, null));
                    this.r.setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
                    cm.W3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    l98 l98Var = new l98(context, null);
                    this.f = l98Var;
                    l98Var.setText(on6.M0(2131751075, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    m7c.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!on6.a0 ? 5 : 3);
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
                    m7c.v(this.h, j6c.f6, null);
                    this.h.setCursorSize(cm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = cm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new qu0(this, b5));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, zdf.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    m7c.s(this.s, j6c.B6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = j6c.c6;
                    m7c.R(imageView2, j6c.c0(getThemedColor(i3), 1, -1), null, m7c.M(i3), getResourceProvider());
                    cm.W3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new h00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new k36(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, zdf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, zdf.c(-2.0f, -1));
                    frameLayout3.addView(this.f, zdf.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 17));
                    this.h.addTextChangedListener(new wd8(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new xd8((byte) 0));
                    dr6 dr6Var = new dr6((byte) 2, context, this);
                    this.n = dr6Var;
                    dr6Var.b(4, 10);
                    for (co2 co2Var : this.n.f) {
                        co2Var.setShowSoftInputOnFocusCompat(!v0());
                        co2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        co2Var.setTextSize(1, 24.0f);
                        co2Var.addTextChangedListener(new wd8(this, (byte) 1));
                        co2Var.setOnFocusChangeListener(new h55(this, co2Var, b3));
                    }
                    frameLayout3.addView(this.n, zdf.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, zdf.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b2 == 1) {
                        frameLayout2.setTag(Integer.valueOf(j6c.X5));
                    }
                    sx4 sx4Var = new sx4(this.resourceProvider, context, false);
                    this.x = sx4Var;
                    e29.w(sx4Var);
                    frameLayout2.addView(this.x, zdf.d(56, 56.0f, (!on6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new k67(this, (byte) 9));
                    plc plcVar = new plc(context);
                    plcVar.setTransformType(1);
                    plcVar.setProgress(0.0f);
                    plcVar.setColor(j6c.v0(null, j6c.I9, false));
                    plcVar.setDrawBackground(false);
                    this.x.setContentDescription(on6.M0(2131747860, null));
                    this.x.addView(plcVar, zdf.e(56, 56, 17));
                    sx4 sx4Var2 = this.x;
                    sx4Var2.a(sx4Var2);
                    G0();
                }
            }
            i = 8;
            ei9Var2.setVisibility(i);
            linearLayout.addView(this.a, zdf.r(v18.E1, v18.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = j6c.A6;
            m7c.X(textView5, i22, null);
            this.d.setTypeface(cm.o());
            if (b2 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, zdf.t(-2, -2, 1, 0, 16, 0, 0));
            f5c f5cVar2 = new f5c(context);
            this.e = f5cVar2;
            f5cVar2.setFactory(new wp3(context, b4));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, zdf.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            m7c.X(textView32, j6c.xi, null);
            textView32.setPadding(cm.M(32.0f), 0, cm.M(32.0f), 0);
            byte b52 = 16;
            textView32.setGravity((!w0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new k67(context, r15));
            textView32.setVisibility(b2 == 2 ? (byte) 0 : (byte) 8);
            textView32.setText(on6.M0(2131750547, null));
            frameLayout2.addView(textView32, zdf.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            e29.w(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            m7c.X(this.r, j6c.x6, null);
            this.r.setText(on6.M0(2131747258, null));
            this.r.setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
            cm.W3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            l98 l98Var2 = new l98(context, null);
            this.f = l98Var2;
            l98Var2.setText(on6.M0(2131751075, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            m7c.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!on6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b62 = 6;
            if (b2 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            m7c.v(this.h, j6c.f6, null);
            this.h.setCursorSize(cm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = cm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new qu0(this, b52));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, zdf.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            m7c.s(this.s, j6c.B6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = j6c.c6;
            m7c.R(imageView22, j6c.c0(getThemedColor(i32), 1, -1), null, m7c.M(i32), getResourceProvider());
            cm.W3(this.s, (b2 == 1 || this.I) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new h00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new k36(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, zdf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, zdf.c(-2.0f, -1));
            frameLayout3.addView(this.f, zdf.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 17));
            this.h.addTextChangedListener(new wd8(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new xd8((byte) 0));
            dr6 dr6Var2 = new dr6((byte) 2, context, this);
            this.n = dr6Var2;
            dr6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, zdf.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, zdf.t(-1, -2, 1, 0, 32, 0, 72));
            if (b2 == 1) {
            }
            sx4 sx4Var3 = new sx4(this.resourceProvider, context, false);
            this.x = sx4Var3;
            e29.w(sx4Var3);
            frameLayout2.addView(this.x, zdf.d(56, 56.0f, (!on6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new k67(this, (byte) 9));
            plc plcVar2 = new plc(context);
            plcVar2.setTransformType(1);
            plcVar2.setProgress(0.0f);
            plcVar2.setColor(j6c.v0(null, j6c.I9, false));
            plcVar2.setDrawBackground(false);
            this.x.setContentDescription(on6.M0(2131747860, null));
            this.x.addView(plcVar2, zdf.e(56, 56, 17));
            sx4 sx4Var22 = this.x;
            sx4Var22.a(sx4Var22);
            G0();
        }
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                H0();
                w92 w92Var = this.b;
                if (w92Var != null) {
                    w92Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        if (this.y != 0) {
            arrayList.add(new o7c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        }
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A8));
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.y8));
        arrayList.add(new o7c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.z8));
        arrayList.add(new o7c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x6));
        arrayList.add(new o7c(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
        arrayList.add(new o7c(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f6));
        arrayList.add(new o7c(this.c, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.c, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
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
        co2[] co2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        E0(v0(), false);
        ei9 ei9Var = this.a;
        if (ei9Var != null) {
            if (!cm.P1()) {
                Point point = cm.q;
                if (point.x < point.y) {
                    i = 0;
                    ei9Var.setVisibility(i);
                }
            }
            i = 8;
            ei9Var.setVisibility(i);
        }
        dr6 dr6Var = this.n;
        if (dr6Var == null || (co2VarArr = dr6Var.f) == null) {
            return;
        }
        for (co2 co2Var : co2VarArr) {
            co2Var.setShowSoftInputOnFocusCompat(!v0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        H0();
        if (this.y != 0) {
            return true;
        }
        v18.e().b(this, v18.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            v18.e().n(this, v18.p0);
        }
        cm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.b;
        if (w92Var != null) {
            w92Var.f();
        }
        if (this.y != 0 && !v0()) {
            cm.g3(new qd8(this, (byte) 6), 200L);
        }
        cm.Y2(getParentActivity(), this.classGuid);
        if (v0()) {
            cm.w1(this.fragmentView);
            cm.Z2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                m7c.l(editTextBoldCursor, 30, j6c.f6, null);
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        if (!x0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            dr6 dr6Var = this.n;
            co2[] co2VarArr = dr6Var.f;
            if (i >= co2VarArr.length) {
                dr6Var.postDelayed(new j18(this, runnable, (byte) 16), (co2VarArr.length * 75) + 350);
                return;
            } else {
                co2 co2Var = co2VarArr[i];
                co2Var.postDelayed(new sd8(co2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final boolean v0() {
        if (!x0() || this.y == 0 || cm.R1()) {
            return false;
        }
        Point point = cm.q;
        return point.x < point.y && !cm.D1();
    }

    public final boolean w0() {
        byte b = this.y;
        return (b == 1 && this.H) || ((b == 2 || b == 3) && hwa.q == 1);
    }

    public final boolean x0() {
        byte b = this.y;
        return (b == 1 && !this.H) || ((b == 2 || b == 3) && hwa.q == 0);
    }

    public final /* synthetic */ void y0(s48 s48Var, int i) {
        int value = s48Var.getValue();
        if (value == 0) {
            hwa.x = 0;
        } else if (value == 1) {
            hwa.x = 60;
        } else if (value == 2) {
            hwa.x = v18.W4;
        } else if (value == 3) {
            hwa.x = 3600;
        } else if (value == 4) {
            hwa.x = 18000;
        }
        this.b.g(i);
        ztc.h(this.currentAccount).u(false);
    }
}
