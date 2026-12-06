// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class d2d extends FrameLayout implements kvb {
    public static final n63 T = n63.h;
    public int E;
    public final nvb F;
    public final boolean G;
    public final ArrayList H;
    public ValueAnimator I;
    public float J;
    public float K;
    public String L;
    public final ArrayList M;
    public float N;
    public float O;
    public float P;
    public String Q;
    public String R;
    public boolean S;
    public int a;
    public final LinearLayout b;
    public final z1d c;
    public final c0d d;
    public final FrameLayout e;
    public final TextView f;
    public final gj h;
    public ValueAnimator n;
    public jxa r;
    public jxa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public d2d(int i, nvb nvbVar, Context context) {
        super(context);
        int i2 = svb.Di;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = nvbVar;
        this.G = true;
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, n0f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(ul.M(1.0f));
        linearLayout.addView(frameLayout, n0f.r(59, 60, 16));
        this.E = ul.M(59.0f);
        c0d c0dVar = new c0d(60, context, true);
        this.d = c0dVar;
        c0dVar.g();
        frameLayout.addView(c0dVar, n0f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = svb.z6;
        qwb.X(textView, i3, nvbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(ul.p1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, n0f.e(-2, 60, 19));
        z1d z1dVar = new z1d(this, context);
        this.c = z1dVar;
        qwb.X(z1dVar, svb.G6, nvbVar);
        qwb.D(z1dVar, i3, nvbVar);
        z1dVar.setHint("0");
        z1dVar.setTextSize(1, 44.0f);
        z1dVar.setTypeface(ul.p1("fonts/gram.ttf"));
        z1dVar.setIncludeFontPadding(false);
        z1dVar.setSingleLine(true);
        z1dVar.setGravity(21);
        z1dVar.setBackground(null);
        z1dVar.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        z1dVar.setMinWidth(ul.M(24.0f));
        z1dVar.setHorizontallyScrolling(true);
        z1dVar.setCursorWidth(3.0f);
        z1dVar.setCursorSize(ul.M(48.0f));
        svb.w0(i2, nvbVar);
        qwb.l(z1dVar, 30, i2, nvbVar);
        qwb.l(z1dVar, 36, i2, nvbVar);
        mwb K = qwb.K(0.3f, i2);
        qwb.n(z1dVar, 3, K.a, -1, 2, K.d, nvbVar);
        z1dVar.setAllowDrawCursor(true);
        z1dVar.setInputType(8194);
        z1dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        z1dVar.setImeOptions(33554438);
        linearLayout.addView(z1dVar, n0f.r(-2, 60, 16));
        gj gjVar = new gj(context, false, true, false, true, true);
        this.h = gjVar;
        gjVar.c.m(0.35f, 420L, 3.5f, n63.h);
        gjVar.setScaleProperty(0.2f);
        gjVar.setAllowCancel(true);
        gjVar.getDrawable().c0 = new unc(gjVar, (byte) 26);
        gjVar.setTextColor(svb.w0(this.a, nvbVar));
        gjVar.setTextSize(ul.M(28.0f));
        gjVar.setTypeface(ul.p1("fonts/gram.ttf"));
        gjVar.setGravity(3);
        gjVar.getDrawable().T = false;
        gjVar.c(fg6.M0(2131749280, null), false, true);
        linearLayout.addView(gjVar, n0f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new mya(this, (byte) 29));
        z1dVar.addTextChangedListener(new z12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        jxa jxaVar = this.r;
        if (jxaVar != null) {
            jxaVar.d();
        }
        jxa jxaVar2 = this.s;
        if (jxaVar2 != null) {
            jxaVar2.d();
        }
        TextView textView = this.f;
        c0d c0dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            c0dVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            c0dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            c0dVar.setEnabled(!this.x);
            c0dVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = c0dVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            c0dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        c0dVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (c0dVar.getAlpha() < 0.01f) {
            c0dVar.setConversionWobble(f3);
        }
        jxa jxaVar3 = new jxa(new ao4(c0dVar.getConversionWobble()));
        kxa kxaVar = new kxa(0.0f);
        kxaVar.a(0.3f);
        kxaVar.b(180.0f);
        jxaVar3.m = kxaVar;
        jxaVar3.f(0.1f);
        jxaVar3.a = (-f3) * 10.0f;
        jxaVar3.b(new l20(this, (byte) 21));
        jxaVar3.h();
        this.s = jxaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        jxa jxaVar4 = new jxa(textView, jxa.s);
        kxa kxaVar2 = new kxa(0.0f);
        kxaVar2.a(0.3f);
        kxaVar2.b(180.0f);
        jxaVar4.m = kxaVar2;
        jxaVar4.a = (-f4) * 10.0f;
        jxaVar4.h();
        this.r = jxaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new n57(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new xwc(this, (byte) 6));
        this.n.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
            this.J = 1.0f;
            c();
        }
    }

    public final void c() {
        z1d z1dVar = this.c;
        Editable text = z1dVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(z1dVar.getHint(), charSequence)) {
                z1dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            a2d a2dVar = (a2d) arrayList.get(i);
            a2dVar.d = f;
            f += a2dVar.a();
            if (text.getSpanStart(a2dVar) >= 0) {
                text.setSpan(a2dVar, text.getSpanStart(a2dVar), text.getSpanEnd(a2dVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            z1dVar.setMinWidth((!z || text.length() <= 0) ? ul.M(24.0f) : ul.M(3.0f) + z1dVar.getPaddingRight() + z1dVar.getPaddingLeft());
        } else {
            float measureText = z1dVar.getPaint().measureText("0");
            int M = ul.M(24.0f);
            float f2 = this.N;
            z1dVar.setMinWidth(Math.max(M, z1dVar.getPaddingRight() + z1dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        z1dVar.requestLayout();
        z1dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        v63 v63Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        z1d z1dVar = this.c;
        gj gjVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? svb.am : svb.Di;
            this.a = i2;
            nvb nvbVar = this.F;
            int w0 = svb.w0(i2, nvbVar);
            qwb.X(textView, z ? svb.am : svb.Di, nvbVar);
            gjVar.c.v(w0, z2);
            gjVar.invalidate();
            qwb.v(z1dVar, this.a, nvbVar);
            qwb.l(z1dVar, 36, this.a, nvbVar);
            mwb K = qwb.K(0.3f, z ? svb.am : svb.Di);
            qwb.n(z1dVar, 3, K.a, -1, 2, K.d, nvbVar);
        }
        TL_wallet.currencyRate j = v63Var.j();
        String g = v63Var.g();
        boolean equals = TextUtils.equals(g, "USD");
        String str2 = (j == null || TextUtils.isEmpty(j.symbol)) ? equals ? "$" : g : j.symbol;
        boolean z4 = z && (j == null ? equals : j.symbolLeft);
        boolean z5 = j != null && j.spaceBetween;
        boolean z6 = (this.x == z && this.y == z4 && (!z4 || TextUtils.equals(textView.getText(), str2))) ? false : true;
        if (z4) {
            textView.setText(str2);
            currencyrate = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str2));
            textView.requestLayout();
        } else {
            currencyrate = j;
        }
        this.x = z;
        this.y = z4;
        if (!z) {
            i = ul.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? ul.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = fg6.M0(2131749280, null);
        } else if (!z4) {
            g = str2;
        }
        gjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gjVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? ul.M(4.0f) : 0;
        gjVar.setLayoutParams(layoutParams);
        if (!z || currencyrate == null) {
            currencyrate2 = currencyrate;
            str = ",";
        } else {
            currencyrate2 = currencyrate;
            str = currencyrate2.thousandsSeparator;
            if (str == null) {
                str = "";
            }
        }
        String str3 = (!z || currencyrate2 == null || TextUtils.isEmpty(currencyrate2.decimalSeparator)) ? "." : currencyrate2.decimalSeparator;
        if (TextUtils.equals(this.Q, str) && TextUtils.equals(this.R, str3)) {
            return;
        }
        b();
        this.Q = str;
        this.R = str3;
        f(z1dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        c0d c0dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - c0dVar.getLeft()) - (c0dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(to9.e(c0dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - c0dVar.getTop(), f3) - (ul.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        gj gjVar = this.h;
        int visibility = gjVar.getVisibility();
        z1d z1dVar = this.c;
        float A = (1.0f - f2) * gu2.A(z1dVar.getLeft(), visibility == 8 ? z1dVar.getRight() : gjVar.getRight(), 2.0f, width);
        z1dVar.setTranslationX(A);
        gjVar.setTranslationX(A);
        z1dVar.setAlpha(f2);
        gjVar.setAlpha(f2);
        c0dVar.setEnabled(z && !this.x);
        c0dVar.setIntroProgress(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Editable editable) {
        float f;
        int max;
        z1d z1dVar;
        int i;
        boolean z;
        boolean z2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        boolean z3;
        String obj = editable.toString();
        int i4 = 0;
        while (i4 < Math.min(obj.length(), this.L.length()) && obj.charAt(i4) == this.L.charAt(i4)) {
            i4++;
        }
        int i5 = 0;
        while (i5 < Math.min(obj.length(), this.L.length()) - i4) {
            char charAt = obj.charAt((obj.length() - i5) - 1);
            String str = this.L;
            if (charAt != str.charAt((str.length() - i5) - 1)) {
                break;
            } else {
                i5++;
            }
        }
        int length = (this.L.length() - i4) - i5;
        int length2 = (obj.length() - i4) - i5;
        ArrayList arrayList3 = this.H;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        c2d c2dVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new c2d(this, 0.0f) : null;
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        int size = arrayList4.size();
        float f2 = 0.0f;
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = arrayList4.get(i6);
            i6++;
            int i7 = size;
            a2d a2dVar = (a2d) obj2;
            int i8 = length2;
            arrayList5.add(a2dVar.h.c());
            arrayList8.add(Integer.valueOf(a2dVar.a()));
            f2 += a2dVar.a();
            c2d c2dVar2 = a2dVar.n;
            if (c2dVar2 != null) {
                arrayList6.add(c2dVar2.c());
                arrayList7.add(a2dVar.b);
            }
            length2 = i8;
            size = i7;
        }
        int i9 = length2;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        Object[] objArr = (a2d[]) editable.getSpans(0, editable.length(), a2d.class);
        int i10 = 0;
        for (int length3 = objArr.length; i10 < length3; length3 = length3) {
            editable.removeSpan(objArr[i10]);
            i10++;
        }
        arrayList3.clear();
        ArrayList arrayList9 = this.M;
        arrayList9.clear();
        int max2 = Math.max(obj.indexOf(46), obj.indexOf(44));
        int length4 = max2 < 0 ? obj.length() : max2;
        c2d c2dVar3 = c2dVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        z1d z1dVar2 = this.c;
        if (isAttachedToWindow) {
            z1dVar = z1dVar2;
            i = max;
            if (z1dVar.getSelectionStart() == z1dVar.getSelectionEnd()) {
                z = true;
                boolean[] zArr = new boolean[arrayList4.size()];
                z2 = z;
                boolean[] zArr2 = new boolean[arrayList6.size()];
                i2 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i2 < obj.length()) {
                    int i13 = i2 < i4 ? i2 : i2 >= i4 + i9 ? (i2 - i9) + length : -1;
                    ArrayList arrayList10 = arrayList7;
                    boolean z4 = i13 >= 0 && i13 < arrayList4.size();
                    if (z4) {
                        zArr[i13] = true;
                    }
                    boolean z5 = z4;
                    boolean z6 = !this.Q.isEmpty() && i2 > 0 && i2 < length4 && (length4 - i2) % 3 == 0;
                    int i14 = length4;
                    ArrayList arrayList11 = arrayList9;
                    String valueOf = i2 == max2 ? this.R : String.valueOf(obj.charAt(i2));
                    if (max2 < 0 || i2 < max2) {
                        i3 = max2;
                        z3 = false;
                    } else {
                        i3 = max2;
                        z3 = true;
                    }
                    a2d a2dVar2 = new a2d(this, valueOf, z6, z3);
                    float measureText = z6 ? z1dVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = z1dVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (a2dVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(a2dVar2.b) + paint.measureText(a2dVar2.a);
                    paint.setTextSize(textSize);
                    a2dVar2.f = (int) Math.ceil(measureText2);
                    a2dVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && c2dVar3 != null) {
                        a2dVar2.e = a2dVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        a2dVar2.e = (int) Math.ceil(z1dVar.getPaint().measureText("0"));
                    }
                    i11 += a2dVar2.e;
                    a2dVar2.h = new c2d(this, z5 ? (c2d) arrayList5.get(i13) : i2 == 0 ? c2dVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        a2dVar2.n = new c2d(this, size2 >= 0 ? (c2d) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(a2dVar2);
                    this.K += a2dVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(a2dVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    a2d a2dVar3 = (a2d) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    a2dVar3.e = Math.max(0, Math.round(f) - i11) + a2dVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((a2d) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            a2d a2dVar4 = (a2d) arrayList4.get(i17);
                            b2d b2dVar = new b2d(this, a2dVar4.a, a2dVar4.c, (c2d) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(b2dVar);
                        }
                        i17++;
                        arrayList12 = arrayList2;
                    }
                    ArrayList arrayList14 = arrayList12;
                    int i18 = 0;
                    while (i18 < arrayList6.size()) {
                        if (zArr2[i18]) {
                            arrayList = arrayList13;
                        } else {
                            arrayList = arrayList13;
                            arrayList14.add(new b2d(this, (String) arrayList.get(i18), false, (c2d) arrayList6.get(i18)));
                        }
                        i18++;
                        arrayList13 = arrayList;
                    }
                    if (obj.isEmpty() && !arrayList4.isEmpty()) {
                        this.N = f;
                    }
                }
                this.L = obj;
                this.J = !z2 ? 0.0f : 1.0f;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I = ofFloat;
                    ofFloat.setDuration(320L);
                    this.I.setInterpolator(new LinearInterpolator());
                    this.I.addUpdateListener(new dxb(this, (byte) 26));
                    this.I.start();
                }
                c();
            }
        } else {
            z1dVar = z1dVar2;
            i = max;
        }
        z = false;
        boolean[] zArr3 = new boolean[arrayList4.size()];
        z2 = z;
        boolean[] zArr22 = new boolean[arrayList6.size()];
        i2 = 0;
        int i112 = 0;
        int i122 = 0;
        while (i2 < obj.length()) {
        }
        ArrayList arrayList122 = arrayList9;
        ArrayList arrayList132 = arrayList7;
        if (!arrayList3.isEmpty()) {
        }
        if (z2) {
        }
        this.L = obj;
        this.J = !z2 ? 0.0f : 1.0f;
        if (z2) {
        }
        c();
    }

    public ao getCurrencyView() {
        return this.h;
    }

    public c0d getDiamondView() {
        return this.d;
    }

    public EditTextBoldCursor getEditText() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b();
        a(false);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z1d z1dVar = this.c;
        int baseline = z1dVar.getBaseline() + z1dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        this.h.setTranslationY((baseline - r0.getTop()) - r0.getBaseline());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(0, makeMeasureSpec);
        float min = Math.min(1.0f, getMeasuredWidth() / Math.max(1, linearLayout.getMeasuredWidth()));
        linearLayout.setPivotX(linearLayout.getMeasuredWidth() / 2.0f);
        linearLayout.setPivotY(linearLayout.getMeasuredHeight() / 2.0f);
        linearLayout.setScaleX(min);
        linearLayout.setScaleY(min);
    }

    public void setAmountText(String str) {
        this.S = true;
        try {
            this.c.setText(str);
        } finally {
            this.S = false;
        }
    }

    public void setScaleProperty(float f) {
        this.P = 1.0f - Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override // kvb
    public final void updateColors() {
        gj gjVar;
        z1d z1dVar = this.c;
        if (z1dVar != null) {
            try {
                int w0 = svb.w0(this.a, this.F);
                z1dVar.setCursorColor(w0);
                z1dVar.setHandlesColor(w0);
                if (!this.G || (gjVar = this.h) == null) {
                    return;
                }
                gjVar.c.v(w0, false);
                gjVar.invalidate();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
