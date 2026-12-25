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
import org.telegram.tlgen.TLMethod_account_verifyPhone;
import org.telegram.tlgen.TLMethod_auth_cancelCode;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sg8 extends p5b implements r28, w6c {
    public int H;
    public int I;
    public double J;
    public double K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public final int P;
    public int Q;
    public String R;
    public int S;
    public int T;
    public final /* synthetic */ wg8 U;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ac n;
    public final ac r;
    public final tg8 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg8(wg8 wg8Var, Context context, int i) {
        super(context);
        float f;
        this.U = wg8Var;
        this.y = new Object();
        this.H = 60000;
        this.I = 15000;
        this.O = "";
        this.R = "*";
        this.P = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = d7c.x6;
        f8c.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = d7c.A6;
        pl4.w(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(uo6.a0 ? 5 : 3);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((uo6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, eff.r(-2, -2, uo6.a0 ? 5 : 3));
            ImageView l = pl4.l(context, R.drawable.phone_activate);
            boolean z = uo6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(l, eff.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, eff.d(-1, -2.0f, uo6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, eff.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(l, eff.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, eff.r(-2, -2, 49));
            if (i == 1) {
                ImageView l2 = pl4.l(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                f8c.s(l2, i3, null, mode);
                frameLayout2.addView(l2, eff.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                f8c.s(imageView, d7c.J9, null, mode);
                frameLayout2.addView(imageView, eff.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(uo6.M0(2131745128, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                f8c.s(imageView2, d7c.J9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, eff.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(uo6.M0(2131745122, null));
            }
            addView(textView2, eff.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, eff.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, eff.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        ac acVar = new ac(context, (byte) 27);
        this.n = acVar;
        f8c.X(acVar, i2, null);
        acVar.setLineSpacing(cn.M(f), 1.0f);
        if (i == 3) {
            acVar.setTextSize(1, 14.0f);
            addView(acVar, eff.r(-2, -2, uo6.a0 ? 5 : 3));
            tg8 tg8Var = new tg8(context);
            Paint paint = new Paint();
            tg8Var.a = paint;
            Paint paint2 = new Paint();
            tg8Var.b = paint2;
            paint.setColor(d7c.v0(null, d7c.Pi, false));
            paint2.setColor(d7c.v0(null, d7c.Qi, false));
            this.s = tg8Var;
            acVar.setGravity(uo6.a0 ? 5 : 3);
            addView(tg8Var, eff.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            acVar.setPadding(0, cn.M(f), 0, cn.M(10.0f));
            acVar.setTextSize(1, 15.0f);
            acVar.setGravity(49);
            addView(acVar, eff.r(-2, -2, 49));
        }
        ac acVar2 = new ac(context, (byte) 28);
        this.r = acVar2;
        f8c.X(acVar2, d7c.k6, null);
        acVar2.setLineSpacing(cn.M(f), 1.0f);
        acVar2.setPadding(0, cn.M(f), 0, cn.M(10.0f));
        acVar2.setTextSize(1, 15.0f);
        acVar2.setGravity(49);
        if (i == 1) {
            acVar2.setText(uo6.M0(2131751366, null));
        } else {
            acVar2.setText(uo6.M0(2131751372, null));
        }
        addView(acVar2, eff.r(-2, -2, 49));
        acVar2.setOnClickListener(new tw6(this, (byte) 14));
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
            sb.append(an8.i(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // p5b
    public final boolean b() {
        return true;
    }

    @Override // p5b
    public final boolean c(boolean z) {
        int i;
        wg8 wg8Var = this.U;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
            String M0 = uo6.M0(R.string.AppName, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131744276, null);
            alertDialog$Builder.j(uo6.M0(2131751694, null), null);
            alertDialog$Builder.g(uo6.M0(2131744294, null), new og8(this, b));
            wg8Var.showDialog(efVar);
            return false;
        }
        TLMethod_auth_cancelCode tLMethod_auth_cancelCode = new TLMethod_auth_cancelCode();
        tLMethod_auth_cancelCode.phone_number = this.a;
        tLMethod_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) wg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_cancelCode, new jj2(b), 2);
        r();
        q();
        int i2 = this.P;
        if (i2 == 2) {
            cn.C3(false);
            v28.e().n(this, v28.p4);
        } else if (i2 == 3) {
            cn.B3(false);
            v28.e().n(this, v28.q4);
        }
        this.M = false;
        return true;
    }

    @Override // p5b
    public final void d() {
        this.N = false;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.M || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == v28.p4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == v28.q4) {
            String valueOf = String.valueOf(objArr[0]);
            if (cn.x(this.R, valueOf)) {
                this.L = true;
                this.d[0].setText(valueOf);
                this.L = false;
                h(null);
            }
        }
    }

    @Override // p5b
    public final void e() {
        int i = this.P;
        if (i == 2) {
            cn.C3(false);
            v28.e().n(this, v28.p4);
        } else if (i == 3) {
            cn.B3(false);
            v28.e().n(this, v28.q4);
        }
        this.M = false;
        r();
        q();
    }

    @Override // p5b
    public final void h(String str) {
        int i;
        if (this.N) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            cn.D3(this.c);
            return;
        }
        this.N = true;
        int i2 = this.P;
        if (i2 == 2) {
            cn.C3(false);
            v28.e().n(this, v28.p4);
        } else if (i2 == 3) {
            cn.B3(false);
            v28.e().n(this, v28.q4);
        }
        this.M = false;
        wg8 wg8Var = this.U;
        wg8Var.Y1(true, true);
        TLMethod_account_verifyPhone tLMethod_account_verifyPhone = new TLMethod_account_verifyPhone();
        tLMethod_account_verifyPhone.phone_number = this.a;
        tLMethod_account_verifyPhone.phone_code = code;
        tLMethod_account_verifyPhone.phone_code_hash = this.b;
        r();
        wg8Var.J1();
        i = ((e) wg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_verifyPhone, new ao7(this, tLMethod_account_verifyPhone, (byte) 5), 2);
    }

    @Override // p5b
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
                cn.I3(this.d[length]);
                return;
            }
        }
    }

    @Override // p5b
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.M = true;
            int i3 = this.P;
            if (i3 == 2) {
                cn.C3(true);
                v28.e().a(this, v28.p4);
            } else if (i3 == 3) {
                cn.B3(true);
                v28.e().a(this, v28.q4);
            }
            this.a = bundle.getString("phone");
            this.b = bundle.getString("phoneHash");
            int i4 = bundle.getInt("timeout");
            this.H = i4;
            this.T = i4;
            this.Q = bundle.getInt("nextType");
            this.R = bundle.getString("pattern");
            int i5 = bundle.getInt("length");
            this.S = i5;
            if (i5 == 0) {
                i5 = 5;
                this.S = 5;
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
                while (i7 < this.S) {
                    this.d[i7] = new EditTextBoldCursor(getContext());
                    EditTextBoldCursor editTextBoldCursor = this.d[i7];
                    int i8 = d7c.A6;
                    f8c.X(editTextBoldCursor, i8, null);
                    f8c.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(cn.M(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    f8c.x(this, mutate, d7c.f6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(cn.o());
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
                    this.c.addView(this.d[i7], eff.t(34, 36, 1, 0, 0, i7 != this.S - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new qg8(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: pg8
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            sg8 sg8Var = sg8.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = sg8Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = sg8Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            sg8Var.d[i11].requestFocus();
                            sg8Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new t6(this, (byte) 20));
                    i7++;
                }
            }
            tg8 tg8Var = this.s;
            if (tg8Var != null) {
                tg8Var.setVisibility(this.Q != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String k = bxb.k(new StringBuilder("+"), this.a, an8.g());
            if (i3 == 2) {
                charSequence = cn.W2(uo6.a0("SentSmsCode", null, 2131745123, uo6.a(k)));
            } else if (i3 == 3) {
                charSequence = cn.W2(uo6.a0("SentCallCode", null, 2131745126, uo6.a(k)));
            } else if (i3 == 4) {
                charSequence = cn.W2(uo6.a0("SentCallOnly", null, 2131745125, uo6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                cn.I3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                cn.x1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.J = System.currentTimeMillis();
            ac acVar = this.r;
            ac acVar2 = this.n;
            if (i3 == 3) {
                int i9 = this.Q;
                i = 2;
                if (i9 == 4 || i9 == 2) {
                    acVar.setVisibility(8);
                    acVar2.setVisibility(0);
                    int i10 = this.Q;
                    if (i10 == 4) {
                        acVar2.setText(uo6.a0("CallText", null, 2131752544, 1, 0));
                    } else if (i10 == 2) {
                        acVar2.setText(uo6.a0("SmsText", null, 2131744822, 1, 0));
                    }
                    p();
                    return;
                }
            } else {
                i = 2;
            }
            if (i3 == i) {
                int i11 = this.Q;
                i2 = 0;
                if (i11 == 4 || i11 == 3) {
                    Object[] objArr = new Object[i];
                    objArr[0] = 2;
                    objArr[1] = 0;
                    acVar2.setText(uo6.a0("CallText", null, 2131752544, objArr));
                    acVar.setVisibility(this.H < 1000 ? 0 : 8);
                    acVar2.setVisibility(this.H < 1000 ? 8 : 0);
                    p();
                    return;
                }
            } else {
                i2 = 0;
            }
            if (i3 != 4 || this.Q != 2) {
                acVar2.setVisibility(8);
                acVar.setVisibility(8);
                o();
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[i2] = 2;
            objArr2[1] = 0;
            acVar2.setText(uo6.a0("SmsText", null, 2131744822, objArr2));
            acVar.setVisibility(this.H < 1000 ? i2 : 8);
            acVar2.setVisibility(this.H < 1000 ? 8 : i2);
            p();
        }
    }

    public final void o() {
        if (this.x != null) {
            return;
        }
        this.I = 15000;
        this.x = new Timer();
        this.K = System.currentTimeMillis();
        this.x.schedule(new x34(this, (byte) 2), 0L, 1000L);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.P == 3 || this.h == null) {
            return;
        }
        int bottom = this.e.getBottom();
        int measuredHeight = getMeasuredHeight() - bottom;
        ac acVar = this.r;
        if (acVar.getVisibility() == 0) {
            int measuredHeight2 = acVar.getMeasuredHeight();
            i5 = (measuredHeight + bottom) - measuredHeight2;
            acVar.layout(acVar.getLeft(), i5, acVar.getRight(), measuredHeight2 + i5);
        } else {
            ac acVar2 = this.n;
            if (acVar2.getVisibility() == 0) {
                int measuredHeight3 = acVar2.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight3;
                acVar2.layout(acVar2.getLeft(), i5, acVar2.getRight(), measuredHeight3 + i5);
            } else {
                i5 = measuredHeight + bottom;
            }
        }
        LinearLayout linearLayout = this.c;
        int measuredHeight4 = linearLayout.getMeasuredHeight();
        int h = k09.h(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), h, linearLayout.getRight(), measuredHeight4 + h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.P == 3 || (imageView = this.h) == null) {
            return;
        }
        int M = cn.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int M2 = cn.M(80.0f);
        int M3 = cn.M(291.0f);
        wg8 wg8Var = this.U;
        if (wg8Var.w0 - M < M2) {
            setMeasuredDimension(getMeasuredWidth(), M + M2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(wg8Var.w0, M3));
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new rg8(this), 0L, 1000L);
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
            rk4.g(e, true);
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
            rk4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.N = true;
        wg8 wg8Var = this.U;
        wg8Var.J1();
        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
        tLMethod_auth_resendCode.phone_number = this.a;
        tLMethod_auth_resendCode.phone_code_hash = this.b;
        i = ((e) wg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new vi5(this, bundle, tLMethod_auth_resendCode, (byte) 25), 2);
    }

    @Override // p5b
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
                    editTextBoldCursor.setCursorColor(d7c.v0(null, d7c.A6, false));
                }
                i++;
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
