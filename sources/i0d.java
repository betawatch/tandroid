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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class i0d extends FrameLayout implements otb {
    public static final j63 T = j63.h;
    public int E;
    public final rtb F;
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
    public final e0d c;
    public final eyc d;
    public final FrameLayout e;
    public final TextView f;
    public final zi h;
    public ValueAnimator n;
    public mva r;
    public mva s;
    public boolean w;
    public boolean x;
    public boolean y;

    public i0d(int i, rtb rtbVar, Context context) {
        super(context);
        int i2 = wtb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = rtbVar;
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
        addView(linearLayout, sye.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(ol.M(1.0f));
        linearLayout.addView(frameLayout, sye.r(59, 60, 16));
        this.E = ol.M(59.0f);
        eyc eycVar = new eyc(60, context, true);
        this.d = eycVar;
        eycVar.g();
        frameLayout.addView(eycVar, sye.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = wtb.z6;
        uub.X(textView, i3, rtbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(ol.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, sye.e(-2, 60, 19));
        e0d e0dVar = new e0d(this, context);
        this.c = e0dVar;
        uub.X(e0dVar, wtb.G6, rtbVar);
        uub.D(e0dVar, i3, rtbVar);
        e0dVar.setHint("0");
        e0dVar.setTextSize(1, 44.0f);
        e0dVar.setTypeface(ol.o1("fonts/gram.ttf"));
        e0dVar.setIncludeFontPadding(false);
        e0dVar.setSingleLine(true);
        e0dVar.setGravity(21);
        e0dVar.setBackground(null);
        e0dVar.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        e0dVar.setMinWidth(ol.M(24.0f));
        e0dVar.setHorizontallyScrolling(true);
        e0dVar.setCursorWidth(3.0f);
        e0dVar.setCursorSize(ol.M(48.0f));
        wtb.v0(i2, rtbVar);
        uub.l(e0dVar, 30, i2, rtbVar);
        uub.l(e0dVar, 36, i2, rtbVar);
        qub K = uub.K(0.3f, i2);
        uub.n(e0dVar, 3, K.a, -1, 2, K.d, rtbVar);
        e0dVar.setAllowDrawCursor(true);
        e0dVar.setInputType(8194);
        e0dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        e0dVar.setImeOptions(33554438);
        linearLayout.addView(e0dVar, sye.r(-2, 60, 16));
        zi ziVar = new zi(context, false, true, false, true, true);
        this.h = ziVar;
        ziVar.c.m(0.35f, 420L, 3.5f, j63.h);
        ziVar.setScaleProperty(0.2f);
        ziVar.setAllowCancel(true);
        ziVar.getDrawable().c0 = new hqc(ziVar, (byte) 20);
        ziVar.setTextColor(wtb.v0(this.a, rtbVar));
        ziVar.setTextSize(ol.M(28.0f));
        ziVar.setTypeface(ol.o1("fonts/gram.ttf"));
        ziVar.setGravity(3);
        ziVar.getDrawable().T = false;
        ziVar.c(of6.M0(2131749279, null), false, true);
        linearLayout.addView(ziVar, sye.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new fya(this, (byte) 28));
        e0dVar.addTextChangedListener(new u12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        mva mvaVar = this.r;
        if (mvaVar != null) {
            mvaVar.d();
        }
        mva mvaVar2 = this.s;
        if (mvaVar2 != null) {
            mvaVar2.d();
        }
        TextView textView = this.f;
        eyc eycVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            eycVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            eycVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            eycVar.setEnabled(!this.x);
            eycVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = eycVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            eycVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        eycVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (eycVar.getAlpha() < 0.01f) {
            eycVar.setConversionWobble(f3);
        }
        mva mvaVar3 = new mva(new on4(eycVar.getConversionWobble()));
        nva nvaVar = new nva(0.0f);
        nvaVar.a(0.3f);
        nvaVar.b(180.0f);
        mvaVar3.m = nvaVar;
        mvaVar3.f(0.1f);
        mvaVar3.a = (-f3) * 10.0f;
        mvaVar3.b(new f20(this, (byte) 21));
        mvaVar3.h();
        this.s = mvaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        mva mvaVar4 = new mva(textView, mva.s);
        nva nvaVar2 = new nva(0.0f);
        nvaVar2.a(0.3f);
        nvaVar2.b(180.0f);
        mvaVar4.m = nvaVar2;
        mvaVar4.a = (-f4) * 10.0f;
        mvaVar4.h();
        this.r = mvaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new v47(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new dyc(this, (byte) 2));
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
        e0d e0dVar = this.c;
        Editable text = e0dVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(e0dVar.getHint(), charSequence)) {
                e0dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            f0d f0dVar = (f0d) arrayList.get(i);
            f0dVar.d = f;
            f += f0dVar.a();
            if (text.getSpanStart(f0dVar) >= 0) {
                text.setSpan(f0dVar, text.getSpanStart(f0dVar), text.getSpanEnd(f0dVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            e0dVar.setMinWidth((!z || text.length() <= 0) ? ol.M(24.0f) : ol.M(3.0f) + e0dVar.getPaddingRight() + e0dVar.getPaddingLeft());
        } else {
            float measureText = e0dVar.getPaint().measureText("0");
            int M = ol.M(24.0f);
            float f2 = this.N;
            e0dVar.setMinWidth(Math.max(M, e0dVar.getPaddingRight() + e0dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        e0dVar.requestLayout();
        e0dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        r63 r63Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        e0d e0dVar = this.c;
        zi ziVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? wtb.cm : wtb.Fi;
            this.a = i2;
            rtb rtbVar = this.F;
            int v0 = wtb.v0(i2, rtbVar);
            uub.X(textView, z ? wtb.cm : wtb.Fi, rtbVar);
            ziVar.c.v(v0, z2);
            ziVar.invalidate();
            uub.v(e0dVar, this.a, rtbVar);
            uub.l(e0dVar, 36, this.a, rtbVar);
            qub K = uub.K(0.3f, z ? wtb.cm : wtb.Fi);
            uub.n(e0dVar, 3, K.a, -1, 2, K.d, rtbVar);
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
            g = of6.M0(2131749279, null);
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
        f(e0dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        eyc eycVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - eycVar.getLeft()) - (eycVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(cn9.e(eycVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - eycVar.getTop(), f3) - (ol.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        zi ziVar = this.h;
        int visibility = ziVar.getVisibility();
        e0d e0dVar = this.c;
        float B = (1.0f - f2) * wt2.B(e0dVar.getLeft(), visibility == 8 ? e0dVar.getRight() : ziVar.getRight(), 2.0f, width);
        e0dVar.setTranslationX(B);
        ziVar.setTranslationX(B);
        e0dVar.setAlpha(f2);
        ziVar.setAlpha(f2);
        eycVar.setEnabled(z && !this.x);
        eycVar.setIntroProgress(f);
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
        e0d e0dVar;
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
        h0d h0dVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new h0d(this, 0.0f) : null;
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
            f0d f0dVar = (f0d) obj2;
            int i8 = length2;
            arrayList5.add(f0dVar.h.c());
            arrayList8.add(Integer.valueOf(f0dVar.a()));
            f2 += f0dVar.a();
            h0d h0dVar2 = f0dVar.n;
            if (h0dVar2 != null) {
                arrayList6.add(h0dVar2.c());
                arrayList7.add(f0dVar.b);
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
        Object[] objArr = (f0d[]) editable.getSpans(0, editable.length(), f0d.class);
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
        h0d h0dVar3 = h0dVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        e0d e0dVar2 = this.c;
        if (isAttachedToWindow) {
            e0dVar = e0dVar2;
            i = max;
            if (e0dVar.getSelectionStart() == e0dVar.getSelectionEnd()) {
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
                    f0d f0dVar2 = new f0d(this, valueOf, z6, z3);
                    float measureText = z6 ? e0dVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = e0dVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (f0dVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(f0dVar2.b) + paint.measureText(f0dVar2.a);
                    paint.setTextSize(textSize);
                    f0dVar2.f = (int) Math.ceil(measureText2);
                    f0dVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && h0dVar3 != null) {
                        f0dVar2.e = f0dVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        f0dVar2.e = (int) Math.ceil(e0dVar.getPaint().measureText("0"));
                    }
                    i11 += f0dVar2.e;
                    f0dVar2.h = new h0d(this, z5 ? (h0d) arrayList5.get(i13) : i2 == 0 ? h0dVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        f0dVar2.n = new h0d(this, size2 >= 0 ? (h0d) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(f0dVar2);
                    this.K += f0dVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(f0dVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    f0d f0dVar3 = (f0d) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    f0dVar3.e = Math.max(0, Math.round(f) - i11) + f0dVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((f0d) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            f0d f0dVar4 = (f0d) arrayList4.get(i17);
                            g0d g0dVar = new g0d(this, f0dVar4.a, f0dVar4.c, (h0d) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(g0dVar);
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
                            arrayList14.add(new g0d(this, (String) arrayList.get(i18), false, (h0d) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new s2c(this, (byte) 22));
                    this.I.start();
                }
                c();
            }
        } else {
            e0dVar = e0dVar2;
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

    public eyc getDiamondView() {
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
        e0d e0dVar = this.c;
        int baseline = e0dVar.getBaseline() + e0dVar.getTop();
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

    @Override // otb
    public final void updateColors() {
        zi ziVar;
        e0d e0dVar = this.c;
        if (e0dVar != null) {
            try {
                int v0 = wtb.v0(this.a, this.F);
                e0dVar.setCursorColor(v0);
                e0dVar.setHandlesColor(v0);
                if (!this.G || (ziVar = this.h) == null) {
                    return;
                }
                ziVar.c.v(v0, false);
                ziVar.invalidate();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
