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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i88 extends hva implements nu7, bwb {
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
    public final /* synthetic */ m88 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final zb n;
    public final zb r;
    public final j88 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i88(m88 m88Var, Context context, int i) {
        super(context);
        float f;
        this.R = m88Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = jwb.D6;
        hxb.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = jwb.G6;
        ah4.w(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(jh6.a0 ? 5 : 3);
        textView2.setLineSpacing(am.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((jh6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, b1f.r(-2, -2, jh6.a0 ? 5 : 3));
            ImageView k = ah4.k(context, R.drawable.phone_activate);
            boolean z = jh6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, b1f.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, b1f.d(-1, -2.0f, jh6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, b1f.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, b1f.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, b1f.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = ah4.k(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hxb.s(k2, i3, null, mode);
                frameLayout2.addView(k2, b1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                hxb.s(imageView, jwb.P9, null, mode);
                frameLayout2.addView(imageView, b1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(jh6.M0(2131745222, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                hxb.s(imageView2, jwb.P9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, b1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(jh6.M0(2131745216, null));
            }
            addView(textView2, b1f.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, b1f.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, b1f.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        zb zbVar = new zb(context, (byte) 27);
        this.n = zbVar;
        hxb.X(zbVar, i2, null);
        zbVar.setLineSpacing(am.M(f), 1.0f);
        if (i == 3) {
            zbVar.setTextSize(1, 14.0f);
            addView(zbVar, b1f.r(-2, -2, jh6.a0 ? 5 : 3));
            j88 j88Var = new j88(context);
            Paint paint = new Paint();
            j88Var.a = paint;
            Paint paint2 = new Paint();
            j88Var.b = paint2;
            paint.setColor(jwb.x0(null, jwb.Vi, false));
            paint2.setColor(jwb.x0(null, jwb.Wi, false));
            this.s = j88Var;
            zbVar.setGravity(jh6.a0 ? 5 : 3);
            addView(j88Var, b1f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            zbVar.setPadding(0, am.M(f), 0, am.M(10.0f));
            zbVar.setTextSize(1, 15.0f);
            zbVar.setGravity(49);
            addView(zbVar, b1f.r(-2, -2, 49));
        }
        zb zbVar2 = new zb(context, (byte) 28);
        this.r = zbVar2;
        hxb.X(zbVar2, jwb.q6, null);
        zbVar2.setLineSpacing(am.M(f), 1.0f);
        zbVar2.setPadding(0, am.M(f), 0, am.M(10.0f));
        zbVar2.setTextSize(1, 15.0f);
        zbVar2.setGravity(49);
        if (i == 1) {
            zbVar2.setText(jh6.M0(2131751402, null));
        } else {
            zbVar2.setText(jh6.M0(2131751408, null));
        }
        addView(zbVar2, b1f.r(-2, -2, 49));
        zbVar2.setOnClickListener(new fb7(this, (byte) 11));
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
            sb.append(qe8.i(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // hva
    public final boolean b() {
        return true;
    }

    @Override // hva
    public final boolean c(boolean z) {
        int i;
        m88 m88Var = this.R;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m88Var.getParentActivity());
            String M0 = jh6.M0(R.string.AppName, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744399, null);
            alertDialog$Builder.j(jh6.M0(2131751730, null), null);
            alertDialog$Builder.g(jh6.M0(2131744417, null), new e88(this, b));
            m88Var.showDialog(ceVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) m88Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new vg2(b), 2);
        r();
        q();
        int i2 = this.M;
        if (i2 == 2) {
            am.B3(false);
            ru7.e().n(this, ru7.l4);
        } else if (i2 == 3) {
            am.A3(false);
            ru7.e().n(this, ru7.m4);
        }
        this.J = false;
        return true;
    }

    @Override // hva
    public final void d() {
        this.K = false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.J || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == ru7.l4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == ru7.m4) {
            String valueOf = String.valueOf(objArr[0]);
            if (am.x(this.O, valueOf)) {
                this.I = true;
                this.d[0].setText(valueOf);
                this.I = false;
                h(null);
            }
        }
    }

    @Override // hva
    public final void f() {
        int i = this.M;
        if (i == 2) {
            am.B3(false);
            ru7.e().n(this, ru7.l4);
        } else if (i == 3) {
            am.A3(false);
            ru7.e().n(this, ru7.m4);
        }
        this.J = false;
        r();
        q();
    }

    @Override // hva
    public final void h(String str) {
        int i;
        if (this.K) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            am.C3(this.c);
            return;
        }
        this.K = true;
        byte b = 3;
        int i2 = this.M;
        if (i2 == 2) {
            am.B3(false);
            ru7.e().n(this, ru7.l4);
        } else if (i2 == 3) {
            am.A3(false);
            ru7.e().n(this, ru7.m4);
        }
        this.J = false;
        m88 m88Var = this.R;
        m88Var.R1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        m88Var.C1();
        i = ((e) m88Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(verifyphone, new dr7(this, verifyphone, b), 2);
    }

    @Override // hva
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
                am.H3(this.d[length]);
                return;
            }
        }
    }

    @Override // hva
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.J = true;
            int i3 = this.M;
            if (i3 == 2) {
                am.B3(true);
                ru7.e().a(this, ru7.l4);
            } else if (i3 == 3) {
                am.A3(true);
                ru7.e().a(this, ru7.m4);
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
                    int i8 = jwb.G6;
                    hxb.X(editTextBoldCursor, i8, null);
                    hxb.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(am.M(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    hxb.x(this, mutate, jwb.l6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(am.o());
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
                    this.c.addView(this.d[i7], b1f.t(34, 36, 1, 0, 0, i7 != this.P - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new g88(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: f88
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            i88 i88Var = i88.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = i88Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = i88Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            i88Var.d[i11].requestFocus();
                            i88Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new t6(this, (byte) 19));
                    i7++;
                }
            }
            j88 j88Var = this.s;
            if (j88Var != null) {
                j88Var.setVisibility(this.N != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String k = gwb.k(new StringBuilder("+"), this.a, qe8.g());
            if (i3 == 2) {
                charSequence = am.V2(jh6.a0("SentSmsCode", null, 2131745217, jh6.a(k)));
            } else if (i3 == 3) {
                charSequence = am.V2(jh6.a0("SentCallCode", null, 2131745220, jh6.a(k)));
            } else if (i3 == 4) {
                charSequence = am.V2(jh6.a0("SentCallOnly", null, 2131745219, jh6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                am.H3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                am.w1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.G = System.currentTimeMillis();
            zb zbVar = this.r;
            zb zbVar2 = this.n;
            if (i3 == 3) {
                int i9 = this.N;
                i = 2;
                if (i9 == 4 || i9 == 2) {
                    zbVar.setVisibility(8);
                    zbVar2.setVisibility(0);
                    int i10 = this.N;
                    if (i10 == 4) {
                        zbVar2.setText(jh6.a0("CallText", null, 2131752576, 1, 0));
                    } else if (i10 == 2) {
                        zbVar2.setText(jh6.a0("SmsText", null, 2131744945, 1, 0));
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
                    zbVar2.setText(jh6.a0("CallText", null, 2131752576, objArr));
                    zbVar.setVisibility(this.E < 1000 ? 0 : 8);
                    zbVar2.setVisibility(this.E < 1000 ? 8 : 0);
                    p();
                    return;
                }
            } else {
                i2 = 0;
            }
            if (i3 != 4 || this.N != 2) {
                zbVar2.setVisibility(8);
                zbVar.setVisibility(8);
                o();
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[i2] = 2;
            objArr2[1] = 0;
            zbVar2.setText(jh6.a0("SmsText", null, 2131744945, objArr2));
            zbVar.setVisibility(this.E < 1000 ? i2 : 8);
            zbVar2.setVisibility(this.E < 1000 ? 8 : i2);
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
        this.x.schedule(new gz3(this, (byte) 2), 0L, 1000L);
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
        zb zbVar = this.r;
        if (zbVar.getVisibility() == 0) {
            int measuredHeight2 = zbVar.getMeasuredHeight();
            i5 = (measuredHeight + bottom) - measuredHeight2;
            zbVar.layout(zbVar.getLeft(), i5, zbVar.getRight(), measuredHeight2 + i5);
        } else {
            zb zbVar2 = this.n;
            if (zbVar2.getVisibility() == 0) {
                int measuredHeight3 = zbVar2.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight3;
                zbVar2.layout(zbVar2.getLeft(), i5, zbVar2.getRight(), measuredHeight3 + i5);
            } else {
                i5 = measuredHeight + bottom;
            }
        }
        LinearLayout linearLayout = this.c;
        int measuredHeight4 = linearLayout.getMeasuredHeight();
        int g = zr8.g(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M == 3 || (imageView = this.h) == null) {
            return;
        }
        int M = am.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int M2 = am.M(80.0f);
        int M3 = am.M(291.0f);
        m88 m88Var = this.R;
        if (m88Var.t0 - M < M2) {
            setMeasuredDimension(getMeasuredWidth(), M + M2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(m88Var.t0, M3));
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new h88(this), 0L, 1000L);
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
            lf4.g(e, true);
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
            lf4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        m88 m88Var = this.R;
        m88Var.C1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        i = ((e) m88Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new zb5(this, bundle, tL_auth_resendCode, (byte) 25), 2);
    }

    @Override // hva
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
                    editTextBoldCursor.setCursorColor(jwb.x0(null, jwb.G6, false));
                }
                i++;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
