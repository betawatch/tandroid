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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class b1f extends FrameLayout implements hrd {
    public static final d93 W = d93.h;
    public int H;
    public final krd I;
    public final boolean J;
    public final ArrayList K;
    public ValueAnimator L;
    public float M;
    public float N;
    public String O;
    public final ArrayList P;
    public float Q;
    public float R;
    public float S;
    public String T;
    public String U;
    public boolean V;
    public int a;
    public final LinearLayout b;
    public final x0f c;
    public final vye d;
    public final FrameLayout e;
    public final TextView f;
    public final mk h;
    public ValueAnimator n;
    public z8b r;
    public z8b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public b1f(int i, krd krdVar, Context context) {
        super(context);
        int i2 = ord.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = krdVar;
        this.J = true;
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, tzg.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(an.M(1.0f));
        linearLayout.addView(frameLayout, tzg.r(59, 60, 16));
        this.H = an.M(59.0f);
        vye vyeVar = new vye(60, context, true);
        this.d = vyeVar;
        vyeVar.g();
        frameLayout.addView(vyeVar, tzg.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = ord.t6;
        qsd.X(textView, i3, krdVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(an.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, tzg.e(-2, 60, 19));
        x0f x0fVar = new x0f(this, context);
        this.c = x0fVar;
        qsd.X(x0fVar, ord.A6, krdVar);
        qsd.D(x0fVar, i3, krdVar);
        x0fVar.setHint("0");
        x0fVar.setTextSize(1, 44.0f);
        x0fVar.setTypeface(an.r1("fonts/gram.ttf"));
        x0fVar.setIncludeFontPadding(false);
        x0fVar.setSingleLine(true);
        x0fVar.setGravity(21);
        x0fVar.setBackground(null);
        x0fVar.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        x0fVar.setMinWidth(an.M(24.0f));
        x0fVar.setHorizontallyScrolling(true);
        x0fVar.setCursorWidth(3.0f);
        x0fVar.setCursorSize(an.M(48.0f));
        ord.u0(i2, krdVar);
        qsd.l(x0fVar, 30, i2, krdVar);
        qsd.l(x0fVar, 36, i2, krdVar);
        msd K = qsd.K(0.3f, i2);
        qsd.n(x0fVar, 3, K.a, -1, 2, K.d, krdVar);
        x0fVar.setAllowDrawCursor(true);
        x0fVar.setInputType(8194);
        x0fVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        x0fVar.setImeOptions(33554438);
        linearLayout.addView(x0fVar, tzg.r(-2, 60, 16));
        mk mkVar = new mk(context, false, true, false, true, true);
        this.h = mkVar;
        mkVar.c.m(0.35f, 420L, 3.5f, d93.h);
        mkVar.setScaleProperty(0.2f);
        mkVar.setAllowCancel(true);
        mkVar.getDrawable().c0 = new mre(mkVar, (byte) 18);
        mkVar.setTextColor(ord.u0(this.a, krdVar));
        mkVar.setTextSize(an.M(28.0f));
        mkVar.setTypeface(an.r1("fonts/gram.ttf"));
        mkVar.setGravity(3);
        mkVar.getDrawable().T = false;
        mkVar.c(qo6.M0(2131749175, null), false, true);
        linearLayout.addView(mkVar, tzg.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new i7e(this, (byte) 7));
        x0fVar.addTextChangedListener(new r32(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        z8b z8bVar = this.r;
        if (z8bVar != null) {
            z8bVar.d();
        }
        z8b z8bVar2 = this.s;
        if (z8bVar2 != null) {
            z8bVar2.d();
        }
        TextView textView = this.f;
        vye vyeVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            vyeVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            vyeVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            vyeVar.setEnabled(!this.x);
            vyeVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = vyeVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            vyeVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        vyeVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (vyeVar.getAlpha() < 0.01f) {
            vyeVar.setConversionWobble(f3);
        }
        z8b z8bVar3 = new z8b(new mt4(vyeVar.getConversionWobble()));
        a9b a9bVar = new a9b(0.0f);
        a9bVar.a(0.3f);
        a9bVar.b(180.0f);
        z8bVar3.m = a9bVar;
        z8bVar3.f(0.1f);
        z8bVar3.a = (-f3) * 10.0f;
        z8bVar3.b(new y30(this, (byte) 21));
        z8bVar3.h();
        this.s = z8bVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        z8b z8bVar4 = new z8b(textView, z8b.s);
        a9b a9bVar2 = new a9b(0.0f);
        a9bVar2.a(0.3f);
        a9bVar2.b(180.0f);
        z8bVar4.m = a9bVar2;
        z8bVar4.a = (-f4) * 10.0f;
        z8bVar4.h();
        this.r = z8bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new ce7(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new dqe(this, (byte) 12));
        this.n.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.L = null;
            this.M = 1.0f;
            c();
        }
    }

    public final void c() {
        x0f x0fVar = this.c;
        Editable text = x0fVar.getText();
        boolean z = this.J;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(x0fVar.getHint(), charSequence)) {
                x0fVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            y0f y0fVar = (y0f) arrayList.get(i);
            y0fVar.d = f;
            f += y0fVar.a();
            if (text.getSpanStart(y0fVar) >= 0) {
                text.setSpan(y0fVar, text.getSpanStart(y0fVar), text.getSpanEnd(y0fVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.M >= 1.0f) {
            x0fVar.setMinWidth((!z || text.length() <= 0) ? an.M(24.0f) : an.M(3.0f) + x0fVar.getPaddingRight() + x0fVar.getPaddingLeft());
        } else {
            float measureText = x0fVar.getPaint().measureText("0");
            int M = an.M(24.0f);
            float f2 = this.Q;
            x0fVar.setMinWidth(Math.max(M, x0fVar.getPaddingRight() + x0fVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        }
        x0fVar.requestLayout();
        x0fVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        l93 l93Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.J;
        x0f x0fVar = this.c;
        mk mkVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? ord.Ul : ord.xi;
            this.a = i2;
            krd krdVar = this.I;
            int u0 = ord.u0(i2, krdVar);
            qsd.X(textView, z ? ord.Ul : ord.xi, krdVar);
            mkVar.c.v(u0, z2);
            mkVar.invalidate();
            qsd.v(x0fVar, this.a, krdVar);
            qsd.l(x0fVar, 36, this.a, krdVar);
            msd K = qsd.K(0.3f, z ? ord.Ul : ord.xi);
            qsd.n(x0fVar, 3, K.a, -1, 2, K.d, krdVar);
        }
        TL_wallet.currencyRate j = l93Var.j();
        String g = l93Var.g();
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
            i = an.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? an.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.H = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = qo6.M0(2131749175, null);
        } else if (!z4) {
            g = str2;
        }
        mkVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mkVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? an.M(4.0f) : 0;
        mkVar.setLayoutParams(layoutParams);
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
        if (TextUtils.equals(this.T, str) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str;
        this.U = str3;
        f(x0fVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        vye vyeVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - vyeVar.getLeft()) - (vyeVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(de9.u(vyeVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - vyeVar.getTop(), f3) - (an.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mk mkVar = this.h;
        int visibility = mkVar.getVisibility();
        x0f x0fVar = this.c;
        float B = (1.0f - f2) * sw2.B(x0fVar.getLeft(), visibility == 8 ? x0fVar.getRight() : mkVar.getRight(), 2.0f, width);
        x0fVar.setTranslationX(B);
        mkVar.setTranslationX(B);
        x0fVar.setAlpha(f2);
        mkVar.setAlpha(f2);
        vyeVar.setEnabled(z && !this.x);
        vyeVar.setIntroProgress(f);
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
        x0f x0fVar;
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
        while (i4 < Math.min(obj.length(), this.O.length()) && obj.charAt(i4) == this.O.charAt(i4)) {
            i4++;
        }
        int i5 = 0;
        while (i5 < Math.min(obj.length(), this.O.length()) - i4) {
            char charAt = obj.charAt((obj.length() - i5) - 1);
            String str = this.O;
            if (charAt != str.charAt((str.length() - i5) - 1)) {
                break;
            } else {
                i5++;
            }
        }
        int length = (this.O.length() - i4) - i5;
        int length2 = (obj.length() - i4) - i5;
        ArrayList arrayList3 = this.K;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        a1f a1fVar = (arrayList4.isEmpty() && this.O.isEmpty() && obj.startsWith("0")) ? new a1f(this, 0.0f) : null;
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
            y0f y0fVar = (y0f) obj2;
            int i8 = length2;
            arrayList5.add(y0fVar.h.c());
            arrayList8.add(Integer.valueOf(y0fVar.a()));
            f2 += y0fVar.a();
            a1f a1fVar2 = y0fVar.n;
            if (a1fVar2 != null) {
                arrayList6.add(a1fVar2.c());
                arrayList7.add(y0fVar.b);
            }
            length2 = i8;
            size = i7;
        }
        int i9 = length2;
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.L = null;
        }
        Object[] objArr = (y0f[]) editable.getSpans(0, editable.length(), y0f.class);
        int i10 = 0;
        for (int length3 = objArr.length; i10 < length3; length3 = length3) {
            editable.removeSpan(objArr[i10]);
            i10++;
        }
        arrayList3.clear();
        ArrayList arrayList9 = this.P;
        arrayList9.clear();
        int max2 = Math.max(obj.indexOf(46), obj.indexOf(44));
        int length4 = max2 < 0 ? obj.length() : max2;
        a1f a1fVar3 = a1fVar;
        if (this.T.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.N = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        x0f x0fVar2 = this.c;
        if (isAttachedToWindow) {
            x0fVar = x0fVar2;
            i = max;
            if (x0fVar.getSelectionStart() == x0fVar.getSelectionEnd()) {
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
                    boolean z6 = !this.T.isEmpty() && i2 > 0 && i2 < length4 && (length4 - i2) % 3 == 0;
                    int i14 = length4;
                    ArrayList arrayList11 = arrayList9;
                    String valueOf = i2 == max2 ? this.U : String.valueOf(obj.charAt(i2));
                    if (max2 < 0 || i2 < max2) {
                        i3 = max2;
                        z3 = false;
                    } else {
                        i3 = max2;
                        z3 = true;
                    }
                    y0f y0fVar2 = new y0f(this, valueOf, z6, z3);
                    float measureText = z6 ? x0fVar.getPaint().measureText(this.T) : 0.0f;
                    TextPaint paint = x0fVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (y0fVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(y0fVar2.b) + paint.measureText(y0fVar2.a);
                    paint.setTextSize(textSize);
                    y0fVar2.f = (int) Math.ceil(measureText2);
                    y0fVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && a1fVar3 != null) {
                        y0fVar2.e = y0fVar2.f;
                    }
                    if (this.J && i2 == 0 && this.O.isEmpty() && arrayList4.isEmpty()) {
                        y0fVar2.e = (int) Math.ceil(x0fVar.getPaint().measureText("0"));
                    }
                    i11 += y0fVar2.e;
                    y0fVar2.h = new a1f(this, z5 ? (a1f) arrayList5.get(i13) : i2 == 0 ? a1fVar3 : null, this.N + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        y0fVar2.n = new a1f(this, size2 >= 0 ? (a1f) arrayList6.get(size2) : null, this.N, false);
                        i12 = i15;
                    }
                    arrayList3.add(y0fVar2);
                    this.N += y0fVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(y0fVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    y0f y0fVar3 = (y0f) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    y0fVar3.e = Math.max(0, Math.round(f) - i11) + y0fVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((y0f) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            y0f y0fVar4 = (y0f) arrayList4.get(i17);
                            z0f z0fVar = new z0f(this, y0fVar4.a, y0fVar4.c, (a1f) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(z0fVar);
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
                            arrayList14.add(new z0f(this, (String) arrayList.get(i18), false, (a1f) arrayList6.get(i18)));
                        }
                        i18++;
                        arrayList13 = arrayList;
                    }
                    if (obj.isEmpty() && !arrayList4.isEmpty()) {
                        this.Q = f;
                    }
                }
                this.O = obj;
                this.M = !z2 ? 0.0f : 1.0f;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L = ofFloat;
                    ofFloat.setDuration(320L);
                    this.L.setInterpolator(new LinearInterpolator());
                    this.L.addUpdateListener(new gze(this, (byte) 4));
                    this.L.start();
                }
                c();
            }
        } else {
            x0fVar = x0fVar2;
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
        this.O = obj;
        this.M = !z2 ? 0.0f : 1.0f;
        if (z2) {
        }
        c();
    }

    public ip getCurrencyView() {
        return this.h;
    }

    public vye getDiamondView() {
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
        x0f x0fVar = this.c;
        int baseline = x0fVar.getBaseline() + x0fVar.getTop();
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
        this.V = true;
        try {
            this.c.setText(str);
        } finally {
            this.V = false;
        }
    }

    public void setScaleProperty(float f) {
        this.S = 1.0f - Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override // hrd
    public final void updateColors() {
        mk mkVar;
        x0f x0fVar = this.c;
        if (x0fVar != null) {
            try {
                int u0 = ord.u0(this.a, this.I);
                x0fVar.setCursorColor(u0);
                x0fVar.setHandlesColor(u0);
                if (!this.J || (mkVar = this.h) == null) {
                    return;
                }
                mkVar.c.v(u0, false);
                mkVar.invalidate();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
