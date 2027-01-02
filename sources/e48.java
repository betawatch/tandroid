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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e48 extends mla implements fq7, xue {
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
    public final /* synthetic */ i48 U;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final k27 n;
    public final k27 r;
    public final f48 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e48(i48 i48Var, Context context, int i) {
        super(context);
        float f;
        this.U = i48Var;
        this.y = new Object();
        this.H = 60000;
        this.I = 15000;
        this.O = "";
        this.R = "*";
        this.P = i;
        byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = eve.x6;
        fwe.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = eve.A6;
        vd4.x(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(md6.a0 ? 5 : 3);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((md6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, f2i.r(-2, -2, md6.a0 ? 5 : 3));
            ImageView m = vd4.m(context, R.drawable.phone_activate);
            boolean z = md6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(m, f2i.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, f2i.d(-1, -2.0f, md6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, f2i.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(m, f2i.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, f2i.r(-2, -2, 49));
            if (i == 1) {
                ImageView m2 = vd4.m(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                fwe.s(m2, i3, null, mode);
                frameLayout2.addView(m2, f2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                fwe.s(imageView, eve.J9, null, mode);
                frameLayout2.addView(imageView, f2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(md6.M0(2131745095, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                fwe.s(imageView2, eve.J9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, f2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(md6.M0(2131745089, null));
            }
            addView(textView2, f2i.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, f2i.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, f2i.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        k27 k27Var = new k27(context, b);
        this.n = k27Var;
        fwe.X(k27Var, i2, null);
        k27Var.setLineSpacing(pm.M(f), 1.0f);
        if (i == 3) {
            k27Var.setTextSize(1, 14.0f);
            addView(k27Var, f2i.r(-2, -2, md6.a0 ? 5 : 3));
            f48 f48Var = new f48(context);
            Paint paint = new Paint();
            f48Var.a = paint;
            Paint paint2 = new Paint();
            f48Var.b = paint2;
            paint.setColor(eve.v0(null, eve.Pi, false));
            paint2.setColor(eve.v0(null, eve.Qi, false));
            this.s = f48Var;
            k27Var.setGravity(md6.a0 ? 5 : 3);
            addView(f48Var, f2i.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            k27Var.setPadding(0, pm.M(f), 0, pm.M(10.0f));
            k27Var.setTextSize(1, 15.0f);
            k27Var.setGravity(49);
            addView(k27Var, f2i.r(-2, -2, 49));
        }
        k27 k27Var2 = new k27(context, (byte) 2);
        this.r = k27Var2;
        fwe.X(k27Var2, eve.k6, null);
        k27Var2.setLineSpacing(pm.M(f), 1.0f);
        k27Var2.setPadding(0, pm.M(f), 0, pm.M(10.0f));
        k27Var2.setTextSize(1, 15.0f);
        k27Var2.setGravity(49);
        if (i == 1) {
            k27Var2.setText(md6.M0(2131751366, null));
        } else {
            k27Var2.setText(md6.M0(2131751372, null));
        }
        addView(k27Var2, f2i.r(-2, -2, 49));
        k27Var2.setOnClickListener(new gl6(this, (byte) 14));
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
            sb.append(x98.i(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // mla
    public final boolean b() {
        return true;
    }

    @Override // mla
    public final boolean c(boolean z) {
        int i;
        i48 i48Var = this.U;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i48Var.getParentActivity());
            String M0 = md6.M0(R.string.AppName, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131744206, null);
            alertDialog$Builder.j(md6.M0(2131751694, null), null);
            alertDialog$Builder.g(md6.M0(2131744224, null), new a48(this, b));
            i48Var.showDialog(bfVar);
            return false;
        }
        m0e m0eVar = new m0e();
        m0eVar.phone_number = this.a;
        m0eVar.phone_code_hash = this.b;
        i = ((e) i48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(m0eVar, new gf1((byte) 2), 2);
        r();
        q();
        int i2 = this.P;
        if (i2 == 2) {
            pm.D3(false);
            jq7.e().n(this, jq7.p4);
        } else if (i2 == 3) {
            pm.C3(false);
            jq7.e().n(this, jq7.q4);
        }
        this.M = false;
        return true;
    }

    @Override // mla
    public final void d() {
        this.N = false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.M || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == jq7.p4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == jq7.q4) {
            String valueOf = String.valueOf(objArr[0]);
            if (pm.x(this.R, valueOf)) {
                this.L = true;
                this.d[0].setText(valueOf);
                this.L = false;
                h(null);
            }
        }
    }

    @Override // mla
    public final void e() {
        int i = this.P;
        if (i == 2) {
            pm.D3(false);
            jq7.e().n(this, jq7.p4);
        } else if (i == 3) {
            pm.C3(false);
            jq7.e().n(this, jq7.q4);
        }
        this.M = false;
        r();
        q();
    }

    @Override // mla
    public final void h(String str) {
        int i;
        if (this.N) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            pm.E3(this.c);
            return;
        }
        this.N = true;
        int i2 = this.P;
        if (i2 == 2) {
            pm.D3(false);
            jq7.e().n(this, jq7.p4);
        } else if (i2 == 3) {
            pm.C3(false);
            jq7.e().n(this, jq7.q4);
        }
        this.M = false;
        i48 i48Var = this.U;
        i48Var.Y1(true, true);
        vzd vzdVar = new vzd();
        vzdVar.phone_number = this.a;
        vzdVar.phone_code = code;
        vzdVar.phone_code_hash = this.b;
        r();
        i48Var.J1();
        i = ((e) i48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(vzdVar, new c87(this, vzdVar, (byte) 6), 2);
    }

    @Override // mla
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
                pm.J3(this.d[length]);
                return;
            }
        }
    }

    @Override // mla
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.M = true;
            int i3 = this.P;
            if (i3 == 2) {
                pm.D3(true);
                jq7.e().a(this, jq7.p4);
            } else if (i3 == 3) {
                pm.C3(true);
                jq7.e().a(this, jq7.q4);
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
                    int i8 = eve.A6;
                    fwe.X(editTextBoldCursor, i8, null);
                    fwe.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(pm.M(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    fwe.x(this, mutate, eve.f6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(pm.o());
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
                    this.c.addView(this.d[i7], f2i.t(34, 36, 1, 0, 0, i7 != this.S - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new c48(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: b48
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            e48 e48Var = e48.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = e48Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = e48Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            e48Var.d[i11].requestFocus();
                            e48Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new u6(this, (byte) 20));
                    i7++;
                }
            }
            f48 f48Var = this.s;
            if (f48Var != null) {
                f48Var.setVisibility(this.Q != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String l = dja.l(new StringBuilder("+"), this.a, x98.g());
            if (i3 == 2) {
                charSequence = pm.X2(md6.a0("SentSmsCode", null, 2131745090, md6.a(l)));
            } else if (i3 == 3) {
                charSequence = pm.X2(md6.a0("SentCallCode", null, 2131745093, md6.a(l)));
            } else if (i3 == 4) {
                charSequence = pm.X2(md6.a0("SentCallOnly", null, 2131745092, md6.a(l)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                pm.J3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                pm.x1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.J = System.currentTimeMillis();
            k27 k27Var = this.r;
            k27 k27Var2 = this.n;
            if (i3 == 3) {
                int i9 = this.Q;
                i = 2;
                if (i9 == 4 || i9 == 2) {
                    k27Var.setVisibility(8);
                    k27Var2.setVisibility(0);
                    int i10 = this.Q;
                    if (i10 == 4) {
                        k27Var2.setText(md6.a0("CallText", null, 2131752544, 1, 0));
                    } else if (i10 == 2) {
                        k27Var2.setText(md6.a0("SmsText", null, 2131744787, 1, 0));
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
                    k27Var2.setText(md6.a0("CallText", null, 2131752544, objArr));
                    k27Var.setVisibility(this.H < 1000 ? 0 : 8);
                    k27Var2.setVisibility(this.H < 1000 ? 8 : 0);
                    p();
                    return;
                }
            } else {
                i2 = 0;
            }
            if (i3 != 4 || this.Q != 2) {
                k27Var2.setVisibility(8);
                k27Var.setVisibility(8);
                o();
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[i2] = 2;
            objArr2[1] = 0;
            k27Var2.setText(md6.a0("SmsText", null, 2131744787, objArr2));
            k27Var.setVisibility(this.H < 1000 ? i2 : 8);
            k27Var2.setVisibility(this.H < 1000 ? 8 : i2);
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
        this.x.schedule(new d48(this, (byte) 0), 0L, 1000L);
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
        k27 k27Var = this.r;
        if (k27Var.getVisibility() == 0) {
            int measuredHeight2 = k27Var.getMeasuredHeight();
            i5 = (measuredHeight + bottom) - measuredHeight2;
            k27Var.layout(k27Var.getLeft(), i5, k27Var.getRight(), measuredHeight2 + i5);
        } else {
            k27 k27Var2 = this.n;
            if (k27Var2.getVisibility() == 0) {
                int measuredHeight3 = k27Var2.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight3;
                k27Var2.layout(k27Var2.getLeft(), i5, k27Var2.getRight(), measuredHeight3 + i5);
            } else {
                i5 = measuredHeight + bottom;
            }
        }
        LinearLayout linearLayout = this.c;
        int measuredHeight4 = linearLayout.getMeasuredHeight();
        int h = qm8.h(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), h, linearLayout.getRight(), measuredHeight4 + h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.P == 3 || (imageView = this.h) == null) {
            return;
        }
        int M = pm.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int M2 = pm.M(80.0f);
        int M3 = pm.M(291.0f);
        i48 i48Var = this.U;
        if (i48Var.w0 - M < M2) {
            setMeasuredDimension(getMeasuredWidth(), M + M2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(i48Var.w0, M3));
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new d48(this, (byte) 1), 0L, 1000L);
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
            xc4.g(e, true);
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
            xc4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.N = true;
        i48 i48Var = this.U;
        i48Var.J1();
        y0e y0eVar = new y0e();
        y0eVar.phone_number = this.a;
        y0eVar.phone_code_hash = this.b;
        i = ((e) i48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(y0eVar, new y95(this, bundle, y0eVar, (byte) 28), 2);
    }

    @Override // mla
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
                    editTextBoldCursor.setCursorColor(eve.v0(null, eve.A6, false));
                }
                i++;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
