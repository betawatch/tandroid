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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class o2d extends FrameLayout implements bwb {
    public static final r63 T = r63.h;
    public int E;
    public final ewb F;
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
    public final k2d c;
    public final m0d d;
    public final FrameLayout e;
    public final TextView f;
    public final lj h;
    public ValueAnimator n;
    public zxa r;
    public zxa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public o2d(int i, ewb ewbVar, Context context) {
        super(context);
        int i2 = jwb.Di;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = ewbVar;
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
        addView(linearLayout, b1f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(am.M(1.0f));
        linearLayout.addView(frameLayout, b1f.r(59, 60, 16));
        this.E = am.M(59.0f);
        m0d m0dVar = new m0d(60, context, true);
        this.d = m0dVar;
        m0dVar.g();
        frameLayout.addView(m0dVar, b1f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = jwb.z6;
        hxb.X(textView, i3, ewbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(am.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, b1f.e(-2, 60, 19));
        k2d k2dVar = new k2d(this, context);
        this.c = k2dVar;
        hxb.X(k2dVar, jwb.G6, ewbVar);
        hxb.D(k2dVar, i3, ewbVar);
        k2dVar.setHint("0");
        k2dVar.setTextSize(1, 44.0f);
        k2dVar.setTypeface(am.q1("fonts/gram.ttf"));
        k2dVar.setIncludeFontPadding(false);
        k2dVar.setSingleLine(true);
        k2dVar.setGravity(21);
        k2dVar.setBackground(null);
        k2dVar.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
        k2dVar.setMinWidth(am.M(24.0f));
        k2dVar.setHorizontallyScrolling(true);
        k2dVar.setCursorWidth(3.0f);
        k2dVar.setCursorSize(am.M(48.0f));
        jwb.w0(i2, ewbVar);
        hxb.l(k2dVar, 30, i2, ewbVar);
        hxb.l(k2dVar, 36, i2, ewbVar);
        dxb K = hxb.K(0.3f, i2);
        hxb.n(k2dVar, 3, K.a, -1, 2, K.d, ewbVar);
        k2dVar.setAllowDrawCursor(true);
        k2dVar.setInputType(8194);
        k2dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        k2dVar.setImeOptions(33554438);
        linearLayout.addView(k2dVar, b1f.r(-2, 60, 16));
        lj ljVar = new lj(context, false, true, false, true, true);
        this.h = ljVar;
        ljVar.c.m(0.35f, 420L, 3.5f, r63.h);
        ljVar.setScaleProperty(0.2f);
        ljVar.setAllowCancel(true);
        ljVar.getDrawable().c0 = new j2d(ljVar, (byte) 0);
        ljVar.setTextColor(jwb.w0(this.a, ewbVar));
        ljVar.setTextSize(am.M(28.0f));
        ljVar.setTypeface(am.q1("fonts/gram.ttf"));
        ljVar.setGravity(3);
        ljVar.getDrawable().T = false;
        ljVar.c(jh6.M0(2131749263, null), false, true);
        linearLayout.addView(ljVar, b1f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new sxc(this, (byte) 4));
        k2dVar.addTextChangedListener(new z12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        zxa zxaVar = this.r;
        if (zxaVar != null) {
            zxaVar.d();
        }
        zxa zxaVar2 = this.s;
        if (zxaVar2 != null) {
            zxaVar2.d();
        }
        TextView textView = this.f;
        m0d m0dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            m0dVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            m0dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            m0dVar.setEnabled(!this.x);
            m0dVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = m0dVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            m0dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        m0dVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (m0dVar.getAlpha() < 0.01f) {
            m0dVar.setConversionWobble(f3);
        }
        zxa zxaVar3 = new zxa(new eo4(m0dVar.getConversionWobble()));
        aya ayaVar = new aya(0.0f);
        ayaVar.a(0.3f);
        ayaVar.b(180.0f);
        zxaVar3.m = ayaVar;
        zxaVar3.f(0.1f);
        zxaVar3.a = (-f3) * 10.0f;
        zxaVar3.b(new p20(this, (byte) 21));
        zxaVar3.h();
        this.s = zxaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        zxa zxaVar4 = new zxa(textView, zxa.s);
        aya ayaVar2 = new aya(0.0f);
        ayaVar2.a(0.3f);
        ayaVar2.b(180.0f);
        zxaVar4.m = ayaVar2;
        zxaVar4.a = (-f4) * 10.0f;
        zxaVar4.h();
        this.r = zxaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new f67(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new ivc(this, (byte) 7));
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
        k2d k2dVar = this.c;
        Editable text = k2dVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(k2dVar.getHint(), charSequence)) {
                k2dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            l2d l2dVar = (l2d) arrayList.get(i);
            l2dVar.d = f;
            f += l2dVar.a();
            if (text.getSpanStart(l2dVar) >= 0) {
                text.setSpan(l2dVar, text.getSpanStart(l2dVar), text.getSpanEnd(l2dVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            k2dVar.setMinWidth((!z || text.length() <= 0) ? am.M(24.0f) : am.M(3.0f) + k2dVar.getPaddingRight() + k2dVar.getPaddingLeft());
        } else {
            float measureText = k2dVar.getPaint().measureText("0");
            int M = am.M(24.0f);
            float f2 = this.N;
            k2dVar.setMinWidth(Math.max(M, k2dVar.getPaddingRight() + k2dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        k2dVar.requestLayout();
        k2dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        z63 z63Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        k2d k2dVar = this.c;
        lj ljVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? jwb.am : jwb.Di;
            this.a = i2;
            ewb ewbVar = this.F;
            int w0 = jwb.w0(i2, ewbVar);
            hxb.X(textView, z ? jwb.am : jwb.Di, ewbVar);
            ljVar.c.v(w0, z2);
            ljVar.invalidate();
            hxb.v(k2dVar, this.a, ewbVar);
            hxb.l(k2dVar, 36, this.a, ewbVar);
            dxb K = hxb.K(0.3f, z ? jwb.am : jwb.Di);
            hxb.n(k2dVar, 3, K.a, -1, 2, K.d, ewbVar);
        }
        TL_wallet.currencyRate j = z63Var.j();
        String g = z63Var.g();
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
            i = am.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? am.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = jh6.M0(2131749263, null);
        } else if (!z4) {
            g = str2;
        }
        ljVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ljVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? am.M(4.0f) : 0;
        ljVar.setLayoutParams(layoutParams);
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
        f(k2dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        m0d m0dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - m0dVar.getLeft()) - (m0dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(gp9.e(m0dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - m0dVar.getTop(), f3) - (am.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        lj ljVar = this.h;
        int visibility = ljVar.getVisibility();
        k2d k2dVar = this.c;
        float A = (1.0f - f2) * ku2.A(k2dVar.getLeft(), visibility == 8 ? k2dVar.getRight() : ljVar.getRight(), 2.0f, width);
        k2dVar.setTranslationX(A);
        ljVar.setTranslationX(A);
        k2dVar.setAlpha(f2);
        ljVar.setAlpha(f2);
        m0dVar.setEnabled(z && !this.x);
        m0dVar.setIntroProgress(f);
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
        k2d k2dVar;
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
        n2d n2dVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new n2d(this, 0.0f) : null;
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
            l2d l2dVar = (l2d) obj2;
            int i8 = length2;
            arrayList5.add(l2dVar.h.c());
            arrayList8.add(Integer.valueOf(l2dVar.a()));
            f2 += l2dVar.a();
            n2d n2dVar2 = l2dVar.n;
            if (n2dVar2 != null) {
                arrayList6.add(n2dVar2.c());
                arrayList7.add(l2dVar.b);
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
        Object[] objArr = (l2d[]) editable.getSpans(0, editable.length(), l2d.class);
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
        n2d n2dVar3 = n2dVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        k2d k2dVar2 = this.c;
        if (isAttachedToWindow) {
            k2dVar = k2dVar2;
            i = max;
            if (k2dVar.getSelectionStart() == k2dVar.getSelectionEnd()) {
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
                    l2d l2dVar2 = new l2d(this, valueOf, z6, z3);
                    float measureText = z6 ? k2dVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = k2dVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (l2dVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(l2dVar2.b) + paint.measureText(l2dVar2.a);
                    paint.setTextSize(textSize);
                    l2dVar2.f = (int) Math.ceil(measureText2);
                    l2dVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && n2dVar3 != null) {
                        l2dVar2.e = l2dVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        l2dVar2.e = (int) Math.ceil(k2dVar.getPaint().measureText("0"));
                    }
                    i11 += l2dVar2.e;
                    l2dVar2.h = new n2d(this, z5 ? (n2d) arrayList5.get(i13) : i2 == 0 ? n2dVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        l2dVar2.n = new n2d(this, size2 >= 0 ? (n2d) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(l2dVar2);
                    this.K += l2dVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(l2dVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    l2d l2dVar3 = (l2d) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    l2dVar3.e = Math.max(0, Math.round(f) - i11) + l2dVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((l2d) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            l2d l2dVar4 = (l2d) arrayList4.get(i17);
                            m2d m2dVar = new m2d(this, l2dVar4.a, l2dVar4.c, (n2d) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(m2dVar);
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
                            arrayList14.add(new m2d(this, (String) arrayList.get(i18), false, (n2d) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new pmb(this, (byte) 29));
                    this.I.start();
                }
                c();
            }
        } else {
            k2dVar = k2dVar2;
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

    public io getCurrencyView() {
        return this.h;
    }

    public m0d getDiamondView() {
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
        k2d k2dVar = this.c;
        int baseline = k2dVar.getBaseline() + k2dVar.getTop();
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

    @Override // bwb
    public final void updateColors() {
        lj ljVar;
        k2d k2dVar = this.c;
        if (k2dVar != null) {
            try {
                int w0 = jwb.w0(this.a, this.F);
                k2dVar.setCursorColor(w0);
                k2dVar.setHandlesColor(w0);
                if (!this.G || (ljVar = this.h) == null) {
                    return;
                }
                ljVar.c.v(w0, false);
                ljVar.invalidate();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
