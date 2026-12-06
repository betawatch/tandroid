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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n78 extends qua implements ut7, kvb {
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
    public final /* synthetic */ r78 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final zb n;
    public final zb r;
    public final o78 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n78(r78 r78Var, Context context, int i) {
        super(context);
        float f;
        float f2;
        this.R = r78Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = svb.D6;
        qwb.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(ul.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = svb.G6;
        xg4.w(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(fg6.a0 ? 5 : 3);
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((fg6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, n0f.r(-2, -2, fg6.a0 ? 5 : 3));
            ImageView k = xg4.k(context, R.drawable.phone_activate);
            boolean z = fg6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, n0f.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, n0f.d(-1, -2.0f, fg6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, n0f.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, n0f.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, n0f.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = xg4.k(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qwb.s(k2, i3, null, mode);
                frameLayout2.addView(k2, n0f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                qwb.s(imageView, svb.P9, null, mode);
                frameLayout2.addView(imageView, n0f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(fg6.M0(2131745245, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                qwb.s(imageView2, svb.P9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, n0f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(fg6.M0(2131745239, null));
            }
            addView(textView2, n0f.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, n0f.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, n0f.r(-2, 36, 1));
        byte b = 8;
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        zb zbVar = new zb(context, (byte) 27);
        this.n = zbVar;
        qwb.X(zbVar, i2, null);
        zbVar.setLineSpacing(ul.M(f), 1.0f);
        if (i == 3) {
            zbVar.setTextSize(1, 14.0f);
            addView(zbVar, n0f.r(-2, -2, fg6.a0 ? 5 : 3));
            o78 o78Var = new o78(context);
            Paint paint = new Paint();
            o78Var.a = paint;
            Paint paint2 = new Paint();
            o78Var.b = paint2;
            f2 = 10.0f;
            paint.setColor(svb.x0(null, svb.Vi, false));
            paint2.setColor(svb.x0(null, svb.Wi, false));
            this.s = o78Var;
            zbVar.setGravity(fg6.a0 ? 5 : 3);
            addView(o78Var, n0f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            f2 = 10.0f;
            zbVar.setPadding(0, ul.M(f), 0, ul.M(10.0f));
            zbVar.setTextSize(1, 15.0f);
            zbVar.setGravity(49);
            addView(zbVar, n0f.r(-2, -2, 49));
        }
        zb zbVar2 = new zb(context, (byte) 28);
        this.r = zbVar2;
        qwb.X(zbVar2, svb.q6, null);
        zbVar2.setLineSpacing(ul.M(f), 1.0f);
        zbVar2.setPadding(0, ul.M(f), 0, ul.M(f2));
        zbVar2.setTextSize(1, 15.0f);
        zbVar2.setGravity(49);
        if (i == 1) {
            zbVar2.setText(fg6.M0(2131751401, null));
        } else {
            zbVar2.setText(fg6.M0(2131751407, null));
        }
        addView(zbVar2, n0f.r(-2, -2, 49));
        zbVar2.setOnClickListener(new os7(this, b));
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
            sb.append(ud8.i(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // qua
    public final boolean b() {
        return true;
    }

    @Override // qua
    public final boolean c(boolean z) {
        int i;
        r78 r78Var = this.R;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
            String M0 = fg6.M0(R.string.AppName, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744422, null);
            alertDialog$Builder.j(fg6.M0(2131751729, null), null);
            alertDialog$Builder.g(fg6.M0(2131744440, null), new j78(this, b));
            r78Var.showDialog(wdVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) r78Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new sg2(b), 2);
        r();
        q();
        int i2 = this.M;
        if (i2 == 2) {
            ul.A3(false);
            yt7.e().n(this, yt7.l4);
        } else if (i2 == 3) {
            ul.z3(false);
            yt7.e().n(this, yt7.m4);
        }
        this.J = false;
        return true;
    }

    @Override // qua
    public final void d() {
        this.K = false;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.J || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == yt7.l4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == yt7.m4) {
            String valueOf = String.valueOf(objArr[0]);
            if (ul.x(this.O, valueOf)) {
                this.I = true;
                this.d[0].setText(valueOf);
                this.I = false;
                h(null);
            }
        }
    }

    @Override // qua
    public final void f() {
        int i = this.M;
        if (i == 2) {
            ul.A3(false);
            yt7.e().n(this, yt7.l4);
        } else if (i == 3) {
            ul.z3(false);
            yt7.e().n(this, yt7.m4);
        }
        this.J = false;
        r();
        q();
    }

    @Override // qua
    public final void h(String str) {
        int i;
        if (this.K) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            ul.B3(this.c);
            return;
        }
        this.K = true;
        byte b = 3;
        int i2 = this.M;
        if (i2 == 2) {
            ul.A3(false);
            yt7.e().n(this, yt7.l4);
        } else if (i2 == 3) {
            ul.z3(false);
            yt7.e().n(this, yt7.m4);
        }
        this.J = false;
        r78 r78Var = this.R;
        r78Var.Q1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        r78Var.B1();
        i = ((e) r78Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(verifyphone, new iq7(this, verifyphone, b), 2);
    }

    @Override // qua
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
                ul.G3(this.d[length]);
                return;
            }
        }
    }

    @Override // qua
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.J = true;
            int i3 = this.M;
            if (i3 == 2) {
                ul.A3(true);
                yt7.e().a(this, yt7.l4);
            } else if (i3 == 3) {
                ul.z3(true);
                yt7.e().a(this, yt7.m4);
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
                    int i8 = svb.G6;
                    qwb.X(editTextBoldCursor, i8, null);
                    qwb.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(ul.M(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    qwb.x(this, mutate, svb.l6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(ul.o());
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
                    this.c.addView(this.d[i7], n0f.t(34, 36, 1, 0, 0, i7 != this.P - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new l78(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: k78
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            n78 n78Var = n78.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = n78Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = n78Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            n78Var.d[i11].requestFocus();
                            n78Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new t6(this, (byte) 17));
                    i7++;
                }
            }
            o78 o78Var = this.s;
            if (o78Var != null) {
                o78Var.setVisibility(this.N != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String k = pvb.k(new StringBuilder("+"), this.a, ud8.g());
            if (i3 == 2) {
                charSequence = ul.U2(fg6.a0("SentSmsCode", null, 2131745240, fg6.a(k)));
            } else if (i3 == 3) {
                charSequence = ul.U2(fg6.a0("SentCallCode", null, 2131745243, fg6.a(k)));
            } else if (i3 == 4) {
                charSequence = ul.U2(fg6.a0("SentCallOnly", null, 2131745242, fg6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                ul.G3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                ul.v1(editTextBoldCursorArr4[0]);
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
                        zbVar2.setText(fg6.a0("CallText", null, 2131752575, 1, 0));
                    } else if (i10 == 2) {
                        zbVar2.setText(fg6.a0("SmsText", null, 2131744968, 1, 0));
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
                    zbVar2.setText(fg6.a0("CallText", null, 2131752575, objArr));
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
            zbVar2.setText(fg6.a0("SmsText", null, 2131744968, objArr2));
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
        this.x.schedule(new ez3(this, (byte) 2), 0L, 1000L);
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
        int g = er8.g(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M == 3 || (imageView = this.h) == null) {
            return;
        }
        int M = ul.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int M2 = ul.M(80.0f);
        int M3 = ul.M(291.0f);
        r78 r78Var = this.R;
        if (r78Var.t0 - M < M2) {
            setMeasuredDimension(getMeasuredWidth(), M + M2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(r78Var.t0, M3));
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new m78(this), 0L, 1000L);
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
            if4.g(e, true);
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
            if4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        r78 r78Var = this.R;
        r78Var.B1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        i = ((e) r78Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new ua5(this, bundle, tL_auth_resendCode, (byte) 25), 2);
    }

    @Override // qua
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
                    editTextBoldCursor.setCursorColor(svb.x0(null, svb.G6, false));
                }
                i++;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
