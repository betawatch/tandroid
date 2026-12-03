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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class j0d extends FrameLayout implements ptb {
    public static final j63 T = j63.h;
    public int E;
    public final stb F;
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
    public final f0d c;
    public final fyc d;
    public final FrameLayout e;
    public final TextView f;
    public final zi h;
    public ValueAnimator n;
    public nva r;
    public nva s;
    public boolean w;
    public boolean x;
    public boolean y;

    public j0d(int i, stb stbVar, Context context) {
        super(context);
        int i2 = xtb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = stbVar;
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
        addView(linearLayout, tye.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(ol.M(1.0f));
        linearLayout.addView(frameLayout, tye.r(59, 60, 16));
        this.E = ol.M(59.0f);
        fyc fycVar = new fyc(60, context, true);
        this.d = fycVar;
        fycVar.g();
        frameLayout.addView(fycVar, tye.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = xtb.z6;
        vub.X(textView, i3, stbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(ol.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, tye.e(-2, 60, 19));
        f0d f0dVar = new f0d(this, context);
        this.c = f0dVar;
        vub.X(f0dVar, xtb.G6, stbVar);
        vub.D(f0dVar, i3, stbVar);
        f0dVar.setHint("0");
        f0dVar.setTextSize(1, 44.0f);
        f0dVar.setTypeface(ol.o1("fonts/gram.ttf"));
        f0dVar.setIncludeFontPadding(false);
        f0dVar.setSingleLine(true);
        f0dVar.setGravity(21);
        f0dVar.setBackground(null);
        f0dVar.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        f0dVar.setMinWidth(ol.M(24.0f));
        f0dVar.setHorizontallyScrolling(true);
        f0dVar.setCursorWidth(3.0f);
        f0dVar.setCursorSize(ol.M(48.0f));
        xtb.v0(i2, stbVar);
        vub.l(f0dVar, 30, i2, stbVar);
        vub.l(f0dVar, 36, i2, stbVar);
        rub K = vub.K(0.3f, i2);
        vub.n(f0dVar, 3, K.a, -1, 2, K.d, stbVar);
        f0dVar.setAllowDrawCursor(true);
        f0dVar.setInputType(8194);
        f0dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        f0dVar.setImeOptions(33554438);
        linearLayout.addView(f0dVar, tye.r(-2, 60, 16));
        zi ziVar = new zi(context, false, true, false, true, true);
        this.h = ziVar;
        ziVar.c.m(0.35f, 420L, 3.5f, j63.h);
        ziVar.setScaleProperty(0.2f);
        ziVar.setAllowCancel(true);
        ziVar.getDrawable().c0 = new iqc(ziVar, (byte) 20);
        ziVar.setTextColor(xtb.v0(this.a, stbVar));
        ziVar.setTextSize(ol.M(28.0f));
        ziVar.setTypeface(ol.o1("fonts/gram.ttf"));
        ziVar.setGravity(3);
        ziVar.getDrawable().T = false;
        ziVar.c(pf6.M0(2131749279, null), false, true);
        linearLayout.addView(ziVar, tye.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new gya(this, (byte) 28));
        f0dVar.addTextChangedListener(new u12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        nva nvaVar = this.r;
        if (nvaVar != null) {
            nvaVar.d();
        }
        nva nvaVar2 = this.s;
        if (nvaVar2 != null) {
            nvaVar2.d();
        }
        TextView textView = this.f;
        fyc fycVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            fycVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            fycVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            fycVar.setEnabled(!this.x);
            fycVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = fycVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            fycVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        fycVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (fycVar.getAlpha() < 0.01f) {
            fycVar.setConversionWobble(f3);
        }
        nva nvaVar3 = new nva(new pn4(fycVar.getConversionWobble()));
        ova ovaVar = new ova(0.0f);
        ovaVar.a(0.3f);
        ovaVar.b(180.0f);
        nvaVar3.m = ovaVar;
        nvaVar3.f(0.1f);
        nvaVar3.a = (-f3) * 10.0f;
        nvaVar3.b(new f20(this, (byte) 21));
        nvaVar3.h();
        this.s = nvaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        nva nvaVar4 = new nva(textView, nva.s);
        ova ovaVar2 = new ova(0.0f);
        ovaVar2.a(0.3f);
        ovaVar2.b(180.0f);
        nvaVar4.m = ovaVar2;
        nvaVar4.a = (-f4) * 10.0f;
        nvaVar4.h();
        this.r = nvaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new w47(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new eyc(this, (byte) 2));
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
        f0d f0dVar = this.c;
        Editable text = f0dVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(f0dVar.getHint(), charSequence)) {
                f0dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            g0d g0dVar = (g0d) arrayList.get(i);
            g0dVar.d = f;
            f += g0dVar.a();
            if (text.getSpanStart(g0dVar) >= 0) {
                text.setSpan(g0dVar, text.getSpanStart(g0dVar), text.getSpanEnd(g0dVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            f0dVar.setMinWidth((!z || text.length() <= 0) ? ol.M(24.0f) : ol.M(3.0f) + f0dVar.getPaddingRight() + f0dVar.getPaddingLeft());
        } else {
            float measureText = f0dVar.getPaint().measureText("0");
            int M = ol.M(24.0f);
            float f2 = this.N;
            f0dVar.setMinWidth(Math.max(M, f0dVar.getPaddingRight() + f0dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        f0dVar.requestLayout();
        f0dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        r63 r63Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        f0d f0dVar = this.c;
        zi ziVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? xtb.cm : xtb.Fi;
            this.a = i2;
            stb stbVar = this.F;
            int v0 = xtb.v0(i2, stbVar);
            vub.X(textView, z ? xtb.cm : xtb.Fi, stbVar);
            ziVar.c.v(v0, z2);
            ziVar.invalidate();
            vub.v(f0dVar, this.a, stbVar);
            vub.l(f0dVar, 36, this.a, stbVar);
            rub K = vub.K(0.3f, z ? xtb.cm : xtb.Fi);
            vub.n(f0dVar, 3, K.a, -1, 2, K.d, stbVar);
        }
        TL_wallet.currencyRate j = r63Var.j();
        String g = r63Var.g();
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
            i = ol.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? ol.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = pf6.M0(2131749279, null);
        } else if (!z4) {
            g = str2;
        }
        ziVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ziVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? ol.M(4.0f) : 0;
        ziVar.setLayoutParams(layoutParams);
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
        f(f0dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        fyc fycVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - fycVar.getLeft()) - (fycVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(dn9.e(fycVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - fycVar.getTop(), f3) - (ol.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        zi ziVar = this.h;
        int visibility = ziVar.getVisibility();
        f0d f0dVar = this.c;
        float B = (1.0f - f2) * wt2.B(f0dVar.getLeft(), visibility == 8 ? f0dVar.getRight() : ziVar.getRight(), 2.0f, width);
        f0dVar.setTranslationX(B);
        ziVar.setTranslationX(B);
        f0dVar.setAlpha(f2);
        ziVar.setAlpha(f2);
        fycVar.setEnabled(z && !this.x);
        fycVar.setIntroProgress(f);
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
        f0d f0dVar;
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
        i0d i0dVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new i0d(this, 0.0f) : null;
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
            g0d g0dVar = (g0d) obj2;
            int i8 = length2;
            arrayList5.add(g0dVar.h.c());
            arrayList8.add(Integer.valueOf(g0dVar.a()));
            f2 += g0dVar.a();
            i0d i0dVar2 = g0dVar.n;
            if (i0dVar2 != null) {
                arrayList6.add(i0dVar2.c());
                arrayList7.add(g0dVar.b);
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
        Object[] objArr = (g0d[]) editable.getSpans(0, editable.length(), g0d.class);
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
        i0d i0dVar3 = i0dVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        f0d f0dVar2 = this.c;
        if (isAttachedToWindow) {
            f0dVar = f0dVar2;
            i = max;
            if (f0dVar.getSelectionStart() == f0dVar.getSelectionEnd()) {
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
                    g0d g0dVar2 = new g0d(this, valueOf, z6, z3);
                    float measureText = z6 ? f0dVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = f0dVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (g0dVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(g0dVar2.b) + paint.measureText(g0dVar2.a);
                    paint.setTextSize(textSize);
                    g0dVar2.f = (int) Math.ceil(measureText2);
                    g0dVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && i0dVar3 != null) {
                        g0dVar2.e = g0dVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        g0dVar2.e = (int) Math.ceil(f0dVar.getPaint().measureText("0"));
                    }
                    i11 += g0dVar2.e;
                    g0dVar2.h = new i0d(this, z5 ? (i0d) arrayList5.get(i13) : i2 == 0 ? i0dVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        g0dVar2.n = new i0d(this, size2 >= 0 ? (i0d) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(g0dVar2);
                    this.K += g0dVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(g0dVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    g0d g0dVar3 = (g0d) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    g0dVar3.e = Math.max(0, Math.round(f) - i11) + g0dVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((g0d) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            g0d g0dVar4 = (g0d) arrayList4.get(i17);
                            h0d h0dVar = new h0d(this, g0dVar4.a, g0dVar4.c, (i0d) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(h0dVar);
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
                            arrayList14.add(new h0d(this, (String) arrayList.get(i18), false, (i0d) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new t2c(this, (byte) 22));
                    this.I.start();
                }
                c();
            }
        } else {
            f0dVar = f0dVar2;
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

    public un getCurrencyView() {
        return this.h;
    }

    public fyc getDiamondView() {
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
        f0d f0dVar = this.c;
        int baseline = f0dVar.getBaseline() + f0dVar.getTop();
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

    @Override // ptb
    public final void updateColors() {
        zi ziVar;
        f0d f0dVar = this.c;
        if (f0dVar != null) {
            try {
                int v0 = xtb.v0(this.a, this.F);
                f0dVar.setCursorColor(v0);
                f0dVar.setHandlesColor(v0);
                if (!this.G || (ziVar = this.h) == null) {
                    return;
                }
                ziVar.c.v(v0, false);
                ziVar.invalidate();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
