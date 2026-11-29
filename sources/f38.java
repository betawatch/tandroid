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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f38 extends ypa implements kp7, tqb {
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
    public final /* synthetic */ j38 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final xb n;
    public final xb r;
    public final g38 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f38(j38 j38Var, Context context, int i) {
        super(context);
        float f;
        this.R = j38Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = brb.D6;
        asb.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(hm.L(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = brb.G6;
        te4.w(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(nd6.a0 ? 5 : 3);
        textView2.setLineSpacing(hm.L(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((nd6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, dve.r(-2, -2, nd6.a0 ? 5 : 3));
            ImageView k = te4.k(context, R.drawable.phone_activate);
            boolean z = nd6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, dve.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, dve.d(-1, -2.0f, nd6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, dve.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, dve.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, dve.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = te4.k(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                asb.s(k2, i3, null, mode);
                frameLayout2.addView(k2, dve.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                asb.s(imageView, brb.P9, null, mode);
                frameLayout2.addView(imageView, dve.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(nd6.M0(2131745268, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                asb.s(imageView2, brb.P9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, dve.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(nd6.M0(2131745262, null));
            }
            addView(textView2, dve.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, dve.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, dve.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        xb xbVar = new xb(context, (byte) 27);
        this.n = xbVar;
        asb.X(xbVar, i2, null);
        xbVar.setLineSpacing(hm.L(f), 1.0f);
        if (i == 3) {
            xbVar.setTextSize(1, 14.0f);
            addView(xbVar, dve.r(-2, -2, nd6.a0 ? 5 : 3));
            g38 g38Var = new g38(context);
            Paint paint = new Paint();
            g38Var.a = paint;
            Paint paint2 = new Paint();
            g38Var.b = paint2;
            paint.setColor(brb.w0(null, brb.Xi, false));
            paint2.setColor(brb.w0(null, brb.Yi, false));
            this.s = g38Var;
            xbVar.setGravity(nd6.a0 ? 5 : 3);
            addView(g38Var, dve.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            xbVar.setPadding(0, hm.L(f), 0, hm.L(10.0f));
            xbVar.setTextSize(1, 15.0f);
            xbVar.setGravity(49);
            addView(xbVar, dve.r(-2, -2, 49));
        }
        xb xbVar2 = new xb(context, (byte) 28);
        this.r = xbVar2;
        asb.X(xbVar2, brb.q6, null);
        xbVar2.setLineSpacing(hm.L(f), 1.0f);
        xbVar2.setPadding(0, hm.L(f), 0, hm.L(10.0f));
        xbVar2.setTextSize(1, 15.0f);
        xbVar2.setGravity(49);
        if (i == 1) {
            xbVar2.setText(nd6.M0(2131751376, null));
        } else {
            xbVar2.setText(nd6.M0(2131751382, null));
        }
        addView(xbVar2, dve.r(-2, -2, 49));
        xbVar2.setOnClickListener(new b97(this, (byte) 9));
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
            sb.append(o98.h(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // ypa
    public final boolean b() {
        return true;
    }

    @Override // ypa
    public final boolean c(boolean z) {
        int i;
        j38 j38Var = this.R;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j38Var.getParentActivity());
            String M0 = nd6.M0(R.string.AppName, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131744448, null);
            alertDialog$Builder.j(nd6.M0(2131751704, null), null);
            alertDialog$Builder.g(nd6.M0(2131744466, null), new b38(this, b));
            j38Var.showDialog(ieVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) j38Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new dg2(b), 2);
        r();
        q();
        int i2 = this.M;
        if (i2 == 2) {
            hm.y3(false);
            op7.e().n(this, op7.j4);
        } else if (i2 == 3) {
            hm.x3(false);
            op7.e().n(this, op7.k4);
        }
        this.J = false;
        return true;
    }

    @Override // ypa
    public final void d() {
        this.K = false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.J || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == op7.j4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == op7.k4) {
            String valueOf = String.valueOf(objArr[0]);
            if (hm.x(this.O, valueOf)) {
                this.I = true;
                this.d[0].setText(valueOf);
                this.I = false;
                h(null);
            }
        }
    }

    @Override // ypa
    public final void e() {
        int i = this.M;
        if (i == 2) {
            hm.y3(false);
            op7.e().n(this, op7.j4);
        } else if (i == 3) {
            hm.x3(false);
            op7.e().n(this, op7.k4);
        }
        this.J = false;
        r();
        q();
    }

    @Override // ypa
    public final void h(String str) {
        int i;
        if (this.K) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            hm.z3(this.c);
            return;
        }
        this.K = true;
        byte b = 3;
        int i2 = this.M;
        if (i2 == 2) {
            hm.y3(false);
            op7.e().n(this, op7.j4);
        } else if (i2 == 3) {
            hm.x3(false);
            op7.e().n(this, op7.k4);
        }
        this.J = false;
        j38 j38Var = this.R;
        j38Var.Q1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        j38Var.B1();
        i = ((e) j38Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(verifyphone, new un7(this, verifyphone, b), 2);
    }

    @Override // ypa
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
                hm.E3(this.d[length]);
                return;
            }
        }
    }

    @Override // ypa
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.J = true;
            int i3 = this.M;
            if (i3 == 2) {
                hm.y3(true);
                op7.e().a(this, op7.j4);
            } else if (i3 == 3) {
                hm.x3(true);
                op7.e().a(this, op7.k4);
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
                    int i8 = brb.G6;
                    asb.X(editTextBoldCursor, i8, null);
                    asb.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(hm.L(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    asb.x(this, mutate, brb.l6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(hm.o());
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
                    this.c.addView(this.d[i7], dve.t(34, 36, 1, 0, 0, i7 != this.P - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new d38(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: c38
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            f38 f38Var = f38.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = f38Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = f38Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            f38Var.d[i11].requestFocus();
                            f38Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new j(this, (byte) 19));
                    i7++;
                }
            }
            g38 g38Var = this.s;
            if (g38Var != null) {
                g38Var.setVisibility(this.N != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String k = yqb.k(new StringBuilder("+"), this.a, o98.f());
            if (i3 == 2) {
                charSequence = hm.S2(nd6.a0("SentSmsCode", null, 2131745263, nd6.a(k)));
            } else if (i3 == 3) {
                charSequence = hm.S2(nd6.a0("SentCallCode", null, 2131745266, nd6.a(k)));
            } else if (i3 == 4) {
                charSequence = hm.S2(nd6.a0("SentCallOnly", null, 2131745265, nd6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                hm.E3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                hm.t1(editTextBoldCursorArr4[0]);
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
                        xbVar2.setText(nd6.a0("CallText", null, 2131752550, 1, 0));
                    } else if (i10 == 2) {
                        xbVar2.setText(nd6.a0("SmsText", null, 2131744991, 1, 0));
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
                    xbVar2.setText(nd6.a0("CallText", null, 2131752550, objArr));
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
            xbVar2.setText(nd6.a0("SmsText", null, 2131744991, objArr2));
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
        this.x.schedule(new by3(this, (byte) 2), 0L, 1000L);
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
        int g = um8.g(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M == 3 || (imageView = this.h) == null) {
            return;
        }
        int L = hm.L(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int L2 = hm.L(80.0f);
        int L3 = hm.L(291.0f);
        j38 j38Var = this.R;
        if (j38Var.t0 - L < L2) {
            setMeasuredDimension(getMeasuredWidth(), L + L2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(j38Var.t0, L3));
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new e38(this), 0L, 1000L);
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
            fd4.g(e, true);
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
            fd4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        j38 j38Var = this.R;
        j38Var.B1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        i = ((e) j38Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new e85(this, bundle, tL_auth_resendCode, (byte) 24), 2);
    }

    @Override // ypa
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
                    editTextBoldCursor.setCursorColor(brb.w0(null, brb.G6, false));
                }
                i++;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
