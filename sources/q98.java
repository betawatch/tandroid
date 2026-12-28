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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q98 extends fva implements uv7, tie {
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
    public final /* synthetic */ u98 U;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final l77 n;
    public final l77 r;
    public final r98 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q98(u98 u98Var, Context context, int i) {
        super(context);
        float f;
        this.U = u98Var;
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
        int i2 = aje.x6;
        cke.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = aje.A6;
        rh4.w(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, nqh.r(-2, -2, ki6.a0 ? 5 : 3));
            ImageView l = rh4.l(context, R.drawable.phone_activate);
            boolean z = ki6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(l, nqh.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, nqh.d(-1, -2.0f, ki6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, nqh.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(l, nqh.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, nqh.r(-2, -2, 49));
            if (i == 1) {
                ImageView l2 = rh4.l(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                cke.s(l2, i3, null, mode);
                frameLayout2.addView(l2, nqh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                cke.s(imageView, aje.J9, null, mode);
                frameLayout2.addView(imageView, nqh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(ki6.M0(2131745128, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                cke.s(imageView2, aje.J9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, nqh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(ki6.M0(2131745122, null));
            }
            addView(textView2, nqh.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, nqh.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, nqh.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        l77 l77Var = new l77(context, b);
        this.n = l77Var;
        cke.X(l77Var, i2, null);
        l77Var.setLineSpacing(nm.M(f), 1.0f);
        if (i == 3) {
            l77Var.setTextSize(1, 14.0f);
            addView(l77Var, nqh.r(-2, -2, ki6.a0 ? 5 : 3));
            r98 r98Var = new r98(context);
            Paint paint = new Paint();
            r98Var.a = paint;
            Paint paint2 = new Paint();
            r98Var.b = paint2;
            paint.setColor(aje.v0(null, aje.Pi, false));
            paint2.setColor(aje.v0(null, aje.Qi, false));
            this.s = r98Var;
            l77Var.setGravity(ki6.a0 ? 5 : 3);
            addView(r98Var, nqh.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            l77Var.setPadding(0, nm.M(f), 0, nm.M(10.0f));
            l77Var.setTextSize(1, 15.0f);
            l77Var.setGravity(49);
            addView(l77Var, nqh.r(-2, -2, 49));
        }
        l77 l77Var2 = new l77(context, (byte) 2);
        this.r = l77Var2;
        cke.X(l77Var2, aje.k6, null);
        l77Var2.setLineSpacing(nm.M(f), 1.0f);
        l77Var2.setPadding(0, nm.M(f), 0, nm.M(10.0f));
        l77Var2.setTextSize(1, 15.0f);
        l77Var2.setGravity(49);
        if (i == 1) {
            l77Var2.setText(ki6.M0(2131751366, null));
        } else {
            l77Var2.setText(ki6.M0(2131751372, null));
        }
        addView(l77Var2, nqh.r(-2, -2, 49));
        l77Var2.setOnClickListener(new hq6(this, (byte) 14));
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
            sb.append(sf8.i(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // fva
    public final boolean b() {
        return true;
    }

    @Override // fva
    public final boolean c(boolean z) {
        int i;
        u98 u98Var = this.U;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
            String M0 = ki6.M0(R.string.AppName, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131744276, null);
            alertDialog$Builder.j(ki6.M0(2131751694, null), null);
            alertDialog$Builder.g(ki6.M0(2131744294, null), new m98(this, b));
            u98Var.showDialog(zeVar);
            return false;
        }
        kod kodVar = new kod();
        kodVar.phone_number = this.a;
        kodVar.phone_code_hash = this.b;
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(kodVar, new ag1((byte) 2), 2);
        s();
        r();
        int i2 = this.P;
        if (i2 == 2) {
            nm.D3(false);
            yv7.e().n(this, yv7.p4);
        } else if (i2 == 3) {
            nm.C3(false);
            yv7.e().n(this, yv7.q4);
        }
        this.M = false;
        return true;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.M || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == yv7.p4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == yv7.q4) {
            String valueOf = String.valueOf(objArr[0]);
            if (nm.x(this.R, valueOf)) {
                this.L = true;
                this.d[0].setText(valueOf);
                this.L = false;
                h(null);
            }
        }
    }

    @Override // fva
    public final void e() {
        this.N = false;
    }

    @Override // fva
    public final void f() {
        int i = this.P;
        if (i == 2) {
            nm.D3(false);
            yv7.e().n(this, yv7.p4);
        } else if (i == 3) {
            nm.C3(false);
            yv7.e().n(this, yv7.q4);
        }
        this.M = false;
        s();
        r();
    }

    @Override // fva
    public final void h(String str) {
        int i;
        if (this.N) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            nm.E3(this.c);
            return;
        }
        this.N = true;
        int i2 = this.P;
        if (i2 == 2) {
            nm.D3(false);
            yv7.e().n(this, yv7.p4);
        } else if (i2 == 3) {
            nm.C3(false);
            yv7.e().n(this, yv7.q4);
        }
        this.M = false;
        u98 u98Var = this.U;
        u98Var.Y1(true, true);
        tnd tndVar = new tnd();
        tndVar.phone_number = this.a;
        tndVar.phone_code = code;
        tndVar.phone_code_hash = this.b;
        s();
        u98Var.J1();
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tndVar, new eh7(this, tndVar, (byte) 5), 2);
    }

    @Override // fva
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
                nm.J3(this.d[length]);
                return;
            }
        }
    }

    @Override // fva
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.M = true;
            int i3 = this.P;
            if (i3 == 2) {
                nm.D3(true);
                yv7.e().a(this, yv7.p4);
            } else if (i3 == 3) {
                nm.C3(true);
                yv7.e().a(this, yv7.q4);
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
                    int i8 = aje.A6;
                    cke.X(editTextBoldCursor, i8, null);
                    cke.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(nm.M(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    cke.x(this, mutate, aje.f6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(nm.o());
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
                    this.c.addView(this.d[i7], nqh.t(34, 36, 1, 0, 0, i7 != this.S - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new o98(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: n98
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            q98 q98Var = q98.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = q98Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = q98Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            q98Var.d[i11].requestFocus();
                            q98Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new s6(this, (byte) 20));
                    i7++;
                }
            }
            r98 r98Var = this.s;
            if (r98Var != null) {
                r98Var.setVisibility(this.Q != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String l = emb.l(new StringBuilder("+"), this.a, sf8.g());
            if (i3 == 2) {
                charSequence = nm.X2(ki6.a0("SentSmsCode", null, 2131745123, ki6.a(l)));
            } else if (i3 == 3) {
                charSequence = nm.X2(ki6.a0("SentCallCode", null, 2131745126, ki6.a(l)));
            } else if (i3 == 4) {
                charSequence = nm.X2(ki6.a0("SentCallOnly", null, 2131745125, ki6.a(l)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                nm.J3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                nm.x1(editTextBoldCursorArr4[0]);
            }
            s();
            r();
            this.J = System.currentTimeMillis();
            l77 l77Var = this.r;
            l77 l77Var2 = this.n;
            if (i3 == 3) {
                int i9 = this.Q;
                i = 2;
                if (i9 == 4 || i9 == 2) {
                    l77Var.setVisibility(8);
                    l77Var2.setVisibility(0);
                    int i10 = this.Q;
                    if (i10 == 4) {
                        l77Var2.setText(ki6.a0("CallText", null, 2131752544, 1, 0));
                    } else if (i10 == 2) {
                        l77Var2.setText(ki6.a0("SmsText", null, 2131744822, 1, 0));
                    }
                    q();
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
                    l77Var2.setText(ki6.a0("CallText", null, 2131752544, objArr));
                    l77Var.setVisibility(this.H < 1000 ? 0 : 8);
                    l77Var2.setVisibility(this.H < 1000 ? 8 : 0);
                    q();
                    return;
                }
            } else {
                i2 = 0;
            }
            if (i3 != 4 || this.Q != 2) {
                l77Var2.setVisibility(8);
                l77Var.setVisibility(8);
                o();
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[i2] = 2;
            objArr2[1] = 0;
            l77Var2.setText(ki6.a0("SmsText", null, 2131744822, objArr2));
            l77Var.setVisibility(this.H < 1000 ? i2 : 8);
            l77Var2.setVisibility(this.H < 1000 ? 8 : i2);
            q();
        }
    }

    public final void o() {
        if (this.x != null) {
            return;
        }
        this.I = 15000;
        this.x = new Timer();
        this.K = System.currentTimeMillis();
        this.x.schedule(new r04(this, (byte) 2), 0L, 1000L);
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
        l77 l77Var = this.r;
        if (l77Var.getVisibility() == 0) {
            int measuredHeight2 = l77Var.getMeasuredHeight();
            i5 = (measuredHeight + bottom) - measuredHeight2;
            l77Var.layout(l77Var.getLeft(), i5, l77Var.getRight(), measuredHeight2 + i5);
        } else {
            l77 l77Var2 = this.n;
            if (l77Var2.getVisibility() == 0) {
                int measuredHeight3 = l77Var2.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight3;
                l77Var2.layout(l77Var2.getLeft(), i5, l77Var2.getRight(), measuredHeight3 + i5);
            } else {
                i5 = measuredHeight + bottom;
            }
        }
        LinearLayout linearLayout = this.c;
        int measuredHeight4 = linearLayout.getMeasuredHeight();
        int h = vs8.h(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), h, linearLayout.getRight(), measuredHeight4 + h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.P == 3 || (imageView = this.h) == null) {
            return;
        }
        int M = nm.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int M2 = nm.M(80.0f);
        int M3 = nm.M(291.0f);
        u98 u98Var = this.U;
        if (u98Var.w0 - M < M2) {
            setMeasuredDimension(getMeasuredWidth(), M + M2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(u98Var.w0, M3));
        }
    }

    public final void q() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new p98(this), 0L, 1000L);
    }

    public final void r() {
        try {
            synchronized (this.y) {
                Timer timer = this.x;
                if (timer != null) {
                    timer.cancel();
                    this.x = null;
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void s() {
        try {
            synchronized (this.y) {
                Timer timer = this.w;
                if (timer != null) {
                    timer.cancel();
                    this.w = null;
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void t() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.N = true;
        u98 u98Var = this.U;
        u98Var.J1();
        wod wodVar = new wod();
        wodVar.phone_number = this.a;
        wodVar.phone_code_hash = this.b;
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(wodVar, new me5(this, bundle, wodVar, (byte) 25), 2);
    }

    @Override // fva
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
                    editTextBoldCursor.setCursorColor(aje.v0(null, aje.A6, false));
                }
                i++;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
