// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Timer;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c48 extends xqa implements hq7, qrb {
    public int E;
    public int F;
    public double G;
    public double H;
    public boolean I;
    public boolean J;
    public boolean K;
    public String L;
    public final int M;
    public int N;
    public String O;
    public int P;
    public int Q;
    public final /* synthetic */ g48 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final xb n;
    public final xb r;
    public final d48 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c48(g48 g48Var, Context context, int i) {
        super(context);
        float f;
        this.R = g48Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = xrb.D6;
        vsb.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(hl.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = xrb.G6;
        se4.x(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(xd6.a0 ? 5 : 3);
        textView2.setLineSpacing(hl.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((xd6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, rwe.r(-2, -2, xd6.a0 ? 5 : 3));
            ImageView k = se4.k(context, R.drawable.phone_activate);
            boolean z = xd6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, rwe.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, rwe.d(-1, -2.0f, xd6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, rwe.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, rwe.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, rwe.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = se4.k(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vsb.s(k2, i3, null, mode);
                frameLayout2.addView(k2, rwe.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                vsb.s(imageView, xrb.P9, null, mode);
                frameLayout2.addView(imageView, rwe.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(xd6.M0(2131745292, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                vsb.s(imageView2, xrb.P9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, rwe.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(xd6.M0(2131745286, null));
            }
            addView(textView2, rwe.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, rwe.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, rwe.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        xb xbVar = new xb(context, (byte) 27);
        this.n = xbVar;
        vsb.X(xbVar, i2, null);
        xbVar.setLineSpacing(hl.M(f), 1.0f);
        if (i == 3) {
            xbVar.setTextSize(1, 14.0f);
            addView(xbVar, rwe.r(-2, -2, xd6.a0 ? 5 : 3));
            d48 d48Var = new d48(context);
            Paint paint = new Paint();
            d48Var.a = paint;
            Paint paint2 = new Paint();
            d48Var.b = paint2;
            paint.setColor(xrb.w0(null, xrb.Xi, false));
            paint2.setColor(xrb.w0(null, xrb.Yi, false));
            this.s = d48Var;
            xbVar.setGravity(xd6.a0 ? 5 : 3);
            addView(d48Var, rwe.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            xbVar.setPadding(0, hl.M(f), 0, hl.M(10.0f));
            xbVar.setTextSize(1, 15.0f);
            xbVar.setGravity(49);
            addView(xbVar, rwe.r(-2, -2, 49));
        }
        xb xbVar2 = new xb(context, (byte) 28);
        this.r = xbVar2;
        vsb.X(xbVar2, xrb.q6, null);
        xbVar2.setLineSpacing(hl.M(f), 1.0f);
        xbVar2.setPadding(0, hl.M(f), 0, hl.M(10.0f));
        xbVar2.setTextSize(1, 15.0f);
        xbVar2.setGravity(49);
        if (i == 1) {
            xbVar2.setText(xd6.M0(2131751400, null));
        } else {
            xbVar2.setText(xd6.M0(2131751406, null));
        }
        addView(xbVar2, rwe.r(-2, -2, 49));
        xbVar2.setOnClickListener(new tt7(this, (byte) 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCode() {
        if (this.d == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            if (i >= editTextBoldCursorArr.length) {
                return sb.toString();
            }
            sb.append(ka8.h(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // xqa
    public final boolean b() {
        return true;
    }

    @Override // xqa
    public final boolean c(boolean z) {
        int i;
        g48 g48Var = this.R;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g48Var.getParentActivity());
            String M0 = xd6.M0(R.string.AppName, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131744472, null);
            alertDialog$Builder.j(xd6.M0(2131751728, null), null);
            alertDialog$Builder.g(xd6.M0(2131744490, null), new y38(this, b));
            g48Var.showDialog(idVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) g48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new hf2(b), 2);
        r();
        q();
        int i2 = this.M;
        if (i2 == 2) {
            hl.z3(false);
            lq7.e().n(this, lq7.j4);
        } else if (i2 == 3) {
            hl.y3(false);
            lq7.e().n(this, lq7.k4);
        }
        this.J = false;
        return true;
    }

    @Override // xqa
    public final void d() {
        this.K = false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.J || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == lq7.j4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == lq7.k4) {
            String valueOf = String.valueOf(objArr[0]);
            if (hl.x(this.O, valueOf)) {
                this.I = true;
                this.d[0].setText(valueOf);
                this.I = false;
                h(null);
            }
        }
    }

    @Override // xqa
    public final void e() {
        int i = this.M;
        if (i == 2) {
            hl.z3(false);
            lq7.e().n(this, lq7.j4);
        } else if (i == 3) {
            hl.y3(false);
            lq7.e().n(this, lq7.k4);
        }
        this.J = false;
        r();
        q();
    }

    @Override // xqa
    public final void h(String str) {
        int i;
        if (this.K) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            hl.A3(this.c);
            return;
        }
        this.K = true;
        byte b = 3;
        int i2 = this.M;
        if (i2 == 2) {
            hl.z3(false);
            lq7.e().n(this, lq7.j4);
        } else if (i2 == 3) {
            hl.y3(false);
            lq7.e().n(this, lq7.k4);
        }
        this.J = false;
        g48 g48Var = this.R;
        g48Var.P1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        g48Var.A1();
        i = ((e) g48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(verifyphone, new bo7(this, verifyphone, b), 2);
    }

    @Override // xqa
    public final void j() {
        LinearLayout linearLayout = this.c;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        for (int length = this.d.length - 1; length >= 0; length--) {
            if (length == 0 || this.d[length].length() != 0) {
                this.d[length].requestFocus();
                EditTextBoldCursor editTextBoldCursor = this.d[length];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                hl.F3(this.d[length]);
                return;
            }
        }
    }

    @Override // xqa
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.J = true;
            int i3 = this.M;
            if (i3 == 2) {
                hl.z3(true);
                lq7.e().a(this, lq7.j4);
            } else if (i3 == 3) {
                hl.y3(true);
                lq7.e().a(this, lq7.k4);
            }
            this.a = bundle.getString("phone");
            this.b = bundle.getString("phoneHash");
            int i4 = bundle.getInt("timeout");
            this.E = i4;
            this.Q = i4;
            this.N = bundle.getInt("nextType");
            this.O = bundle.getString("pattern");
            int i5 = bundle.getInt("length");
            this.P = i5;
            if (i5 == 0) {
                i5 = 5;
                this.P = 5;
            }
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            CharSequence charSequence = "";
            if (editTextBoldCursorArr != null && editTextBoldCursorArr.length == i5) {
                int i6 = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.d;
                    if (i6 >= editTextBoldCursorArr2.length) {
                        break;
                    }
                    editTextBoldCursorArr2[i6].setText("");
                    i6++;
                }
            } else {
                this.d = new EditTextBoldCursor[i5];
                final int i7 = 0;
                while (i7 < this.P) {
                    this.d[i7] = new EditTextBoldCursor(getContext());
                    EditTextBoldCursor editTextBoldCursor = this.d[i7];
                    int i8 = xrb.G6;
                    vsb.X(editTextBoldCursor, i8, null);
                    vsb.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(hl.M(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    vsb.x(this, mutate, xrb.l6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(hl.o());
                    this.d[i7].setPadding(0, 0, 0, 0);
                    this.d[i7].setGravity(49);
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.d;
                    if (i3 == 3) {
                        editTextBoldCursorArr3[i7].setEnabled(false);
                        this.d[i7].setInputType(0);
                        this.d[i7].setVisibility(8);
                    } else {
                        editTextBoldCursorArr3[i7].setInputType(3);
                    }
                    this.c.addView(this.d[i7], rwe.t(34, 36, 1, 0, 0, i7 != this.P - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new a48(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: z38
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            c48 c48Var = c48.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = c48Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = c48Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            c48Var.d[i11].requestFocus();
                            c48Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new j(this, (byte) 18));
                    i7++;
                }
            }
            d48 d48Var = this.s;
            if (d48Var != null) {
                d48Var.setVisibility(this.N != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String l = irb.l(new StringBuilder("+"), this.a, ka8.f());
            if (i3 == 2) {
                charSequence = hl.T2(xd6.a0("SentSmsCode", null, 2131745287, xd6.a(l)));
            } else if (i3 == 3) {
                charSequence = hl.T2(xd6.a0("SentCallCode", null, 2131745290, xd6.a(l)));
            } else if (i3 == 4) {
                charSequence = hl.T2(xd6.a0("SentCallOnly", null, 2131745289, xd6.a(l)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                hl.F3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                hl.u1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.G = System.currentTimeMillis();
            xb xbVar = this.r;
            xb xbVar2 = this.n;
            if (i3 == 3) {
                int i9 = this.N;
                i = 2;
                if (i9 == 4 || i9 == 2) {
                    xbVar.setVisibility(8);
                    xbVar2.setVisibility(0);
                    int i10 = this.N;
                    if (i10 == 4) {
                        xbVar2.setText(xd6.a0("CallText", null, 2131752574, 1, 0));
                    } else if (i10 == 2) {
                        xbVar2.setText(xd6.a0("SmsText", null, 2131745015, 1, 0));
                    }
                    p();
                    return;
                }
            } else {
                i = 2;
            }
            if (i3 == i) {
                int i11 = this.N;
                i2 = 0;
                if (i11 == 4 || i11 == 3) {
                    Object[] objArr = new Object[i];
                    objArr[0] = 2;
                    objArr[1] = 0;
                    xbVar2.setText(xd6.a0("CallText", null, 2131752574, objArr));
                    xbVar.setVisibility(this.E < 1000 ? 0 : 8);
                    xbVar2.setVisibility(this.E < 1000 ? 8 : 0);
                    p();
                    return;
                }
            } else {
                i2 = 0;
            }
            if (i3 != 4 || this.N != 2) {
                xbVar2.setVisibility(8);
                xbVar.setVisibility(8);
                o();
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[i2] = 2;
            objArr2[1] = 0;
            xbVar2.setText(xd6.a0("SmsText", null, 2131745015, objArr2));
            xbVar.setVisibility(this.E < 1000 ? i2 : 8);
            xbVar2.setVisibility(this.E < 1000 ? 8 : i2);
            p();
        }
    }

    public final void o() {
        if (this.x != null) {
            return;
        }
        this.F = 15000;
        this.x = new Timer();
        this.H = System.currentTimeMillis();
        this.x.schedule(new hx3(this, (byte) 2), 0L, 1000L);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.M == 3 || this.h == null) {
            return;
        }
        int bottom = this.e.getBottom();
        int measuredHeight = getMeasuredHeight() - bottom;
        xb xbVar = this.r;
        if (xbVar.getVisibility() == 0) {
            int measuredHeight2 = xbVar.getMeasuredHeight();
            i5 = (measuredHeight + bottom) - measuredHeight2;
            xbVar.layout(xbVar.getLeft(), i5, xbVar.getRight(), measuredHeight2 + i5);
        } else {
            xb xbVar2 = this.n;
            if (xbVar2.getVisibility() == 0) {
                int measuredHeight3 = xbVar2.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight3;
                xbVar2.layout(xbVar2.getLeft(), i5, xbVar2.getRight(), measuredHeight3 + i5);
            } else {
                i5 = measuredHeight + bottom;
            }
        }
        LinearLayout linearLayout = this.c;
        int measuredHeight4 = linearLayout.getMeasuredHeight();
        int g = tn8.g(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M == 3 || (imageView = this.h) == null) {
            return;
        }
        int M = hl.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int M2 = hl.M(80.0f);
        int M3 = hl.M(291.0f);
        g48 g48Var = this.R;
        if (g48Var.t0 - M < M2) {
            setMeasuredDimension(getMeasuredWidth(), M + M2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(g48Var.t0, M3));
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new b48(this), 0L, 1000L);
    }

    public final void q() {
        try {
            synchronized (this.y) {
                Timer timer = this.x;
                if (timer != null) {
                    timer.cancel();
                    this.x = null;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void r() {
        try {
            synchronized (this.y) {
                Timer timer = this.w;
                if (timer != null) {
                    timer.cancel();
                    this.w = null;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        g48 g48Var = this.R;
        g48Var.A1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        i = ((e) g48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new n85(this, bundle, tL_auth_resendCode, (byte) 25), 2);
    }

    @Override // xqa, qrb
    public final void updateColors() {
        try {
            if (this.d == null) {
                return;
            }
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.d;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setCursorColor(xrb.w0(null, xrb.G6, false));
                }
                i++;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
