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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jyc extends FrameLayout implements qrb {
    public static final v43 T = v43.h;
    public int E;
    public final trb F;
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
    public final eyc c;
    public final ewc d;
    public final FrameLayout e;
    public final TextView f;
    public final si h;
    public ValueAnimator n;
    public pta r;
    public pta s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jyc(int i, trb trbVar, Context context) {
        super(context);
        int i2 = xrb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = trbVar;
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
        addView(linearLayout, rwe.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(hl.M(1.0f));
        linearLayout.addView(frameLayout, rwe.r(59, 60, 16));
        this.E = hl.M(59.0f);
        ewc ewcVar = new ewc(60, context, true);
        this.d = ewcVar;
        ewcVar.g();
        frameLayout.addView(ewcVar, rwe.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = xrb.z6;
        vsb.X(textView, i3, trbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(hl.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, rwe.e(-2, 60, 19));
        eyc eycVar = new eyc(this, context);
        this.c = eycVar;
        vsb.X(eycVar, xrb.G6, trbVar);
        vsb.D(eycVar, i3, trbVar);
        eycVar.setHint("0");
        eycVar.setTextSize(1, 44.0f);
        eycVar.setTypeface(hl.o1("fonts/gram.ttf"));
        eycVar.setIncludeFontPadding(false);
        eycVar.setSingleLine(true);
        eycVar.setGravity(21);
        eycVar.setBackground(null);
        eycVar.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        eycVar.setMinWidth(hl.M(24.0f));
        eycVar.setHorizontallyScrolling(true);
        eycVar.setCursorWidth(3.0f);
        eycVar.setCursorSize(hl.M(48.0f));
        xrb.v0(i2, trbVar);
        vsb.l(eycVar, 30, i2, trbVar);
        vsb.l(eycVar, 36, i2, trbVar);
        rsb K = vsb.K(0.3f, i2);
        vsb.n(eycVar, 3, K.a, -1, 2, K.d, trbVar);
        eycVar.setAllowDrawCursor(true);
        eycVar.setInputType(8194);
        eycVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        eycVar.setImeOptions(33554438);
        linearLayout.addView(eycVar, rwe.r(-2, 60, 16));
        si siVar = new si(context, false, true, false, true, true);
        this.h = siVar;
        siVar.c.m(0.35f, 420L, 3.5f, v43.h);
        siVar.setScaleProperty(0.2f);
        siVar.setAllowCancel(true);
        siVar.getDrawable().c0 = new zoc(siVar, (byte) 18);
        siVar.setTextColor(xrb.v0(this.a, trbVar));
        siVar.setTextSize(hl.M(28.0f));
        siVar.setTypeface(hl.o1("fonts/gram.ttf"));
        siVar.setGravity(3);
        siVar.getDrawable().T = false;
        siVar.c(xd6.M0(2131749279, null), false, true);
        linearLayout.addView(siVar, rwe.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new iwa(this, (byte) 28));
        eycVar.addTextChangedListener(new v02(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        pta ptaVar = this.r;
        if (ptaVar != null) {
            ptaVar.d();
        }
        pta ptaVar2 = this.s;
        if (ptaVar2 != null) {
            ptaVar2.d();
        }
        TextView textView = this.f;
        ewc ewcVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            ewcVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            ewcVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            ewcVar.setEnabled(!this.x);
            ewcVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? (byte) 0 : (byte) 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = ewcVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            ewcVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        ewcVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (ewcVar.getAlpha() < 0.01f) {
            ewcVar.setConversionWobble(f3);
        }
        pta ptaVar3 = new pta(new yl4(ewcVar.getConversionWobble()));
        qta qtaVar = new qta(0.0f);
        qtaVar.a(0.3f);
        qtaVar.b(180.0f);
        ptaVar3.m = qtaVar;
        ptaVar3.f(0.1f);
        ptaVar3.a = (-f3) * 10.0f;
        ptaVar3.b(new h10(this, (byte) 22));
        ptaVar3.h();
        this.s = ptaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        pta ptaVar4 = new pta(textView, pta.s);
        qta qtaVar2 = new qta(0.0f);
        qtaVar2.a(0.3f);
        qtaVar2.b(180.0f);
        ptaVar4.m = qtaVar2;
        ptaVar4.a = (-f4) * 10.0f;
        ptaVar4.h();
        this.r = ptaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new e37(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new fyc(this, r0));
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
        eyc eycVar = this.c;
        Editable text = eycVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(eycVar.getHint(), charSequence)) {
                eycVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            gyc gycVar = (gyc) arrayList.get(i);
            gycVar.d = f;
            f += gycVar.a();
            if (text.getSpanStart(gycVar) >= 0) {
                text.setSpan(gycVar, text.getSpanStart(gycVar), text.getSpanEnd(gycVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            eycVar.setMinWidth((!z || text.length() <= 0) ? hl.M(24.0f) : hl.M(3.0f) + eycVar.getPaddingRight() + eycVar.getPaddingLeft());
        } else {
            float measureText = eycVar.getPaint().measureText("0");
            int M = hl.M(24.0f);
            float f2 = this.N;
            eycVar.setMinWidth(Math.max(M, eycVar.getPaddingRight() + eycVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        eycVar.requestLayout();
        eycVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        d53 d53Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        eyc eycVar = this.c;
        si siVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? xrb.cm : xrb.Fi;
            this.a = i2;
            trb trbVar = this.F;
            int v0 = xrb.v0(i2, trbVar);
            vsb.X(textView, z ? xrb.cm : xrb.Fi, trbVar);
            siVar.c.v(v0, z2);
            siVar.invalidate();
            vsb.v(eycVar, this.a, trbVar);
            vsb.l(eycVar, 36, this.a, trbVar);
            rsb K = vsb.K(0.3f, z ? xrb.cm : xrb.Fi);
            vsb.n(eycVar, 3, K.a, -1, 2, K.d, trbVar);
        }
        TL_wallet.currencyRate j = d53Var.j();
        String g = d53Var.g();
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
            i = hl.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? hl.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = xd6.M0(2131749279, null);
        } else if (!z4) {
            g = str2;
        }
        siVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) siVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? hl.M(4.0f) : 0;
        siVar.setLayoutParams(layoutParams);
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
        f(eycVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        ewc ewcVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - ewcVar.getLeft()) - (ewcVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(jl9.e(ewcVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - ewcVar.getTop(), f3) - (hl.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        si siVar = this.h;
        int visibility = siVar.getVisibility();
        eyc eycVar = this.c;
        float B = (1.0f - f2) * ls2.B(eycVar.getLeft(), visibility == 8 ? eycVar.getRight() : siVar.getRight(), 2.0f, width);
        eycVar.setTranslationX(B);
        siVar.setTranslationX(B);
        eycVar.setAlpha(f2);
        siVar.setAlpha(f2);
        ewcVar.setEnabled(z && !this.x);
        ewcVar.setIntroProgress(f);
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
        eyc eycVar;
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
        iyc iycVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new iyc(this, 0.0f) : null;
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
            gyc gycVar = (gyc) obj2;
            int i8 = length2;
            arrayList5.add(gycVar.h.c());
            arrayList8.add(Integer.valueOf(gycVar.a()));
            f2 += gycVar.a();
            iyc iycVar2 = gycVar.n;
            if (iycVar2 != null) {
                arrayList6.add(iycVar2.c());
                arrayList7.add(gycVar.b);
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
        Object[] objArr = (gyc[]) editable.getSpans(0, editable.length(), gyc.class);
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
        iyc iycVar3 = iycVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        eyc eycVar2 = this.c;
        if (isAttachedToWindow) {
            eycVar = eycVar2;
            i = max;
            if (eycVar.getSelectionStart() == eycVar.getSelectionEnd()) {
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
                    gyc gycVar2 = new gyc(this, valueOf, z6, z3);
                    float measureText = z6 ? eycVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = eycVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (gycVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(gycVar2.b) + paint.measureText(gycVar2.a);
                    paint.setTextSize(textSize);
                    gycVar2.f = (int) Math.ceil(measureText2);
                    gycVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && iycVar3 != null) {
                        gycVar2.e = gycVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        gycVar2.e = (int) Math.ceil(eycVar.getPaint().measureText("0"));
                    }
                    i11 += gycVar2.e;
                    gycVar2.h = new iyc(this, z5 ? (iyc) arrayList5.get(i13) : i2 == 0 ? iycVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        gycVar2.n = new iyc(this, size2 >= 0 ? (iyc) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(gycVar2);
                    this.K += gycVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(gycVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    gyc gycVar3 = (gyc) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    gycVar3.e = Math.max(0, Math.round(f) - i11) + gycVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((gyc) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            gyc gycVar4 = (gyc) arrayList4.get(i17);
                            hyc hycVar = new hyc(this, gycVar4.a, gycVar4.c, (iyc) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(hycVar);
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
                            arrayList14.add(new hyc(this, (String) arrayList.get(i18), false, (iyc) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new o3c(this, (byte) 18));
                    this.I.start();
                }
                c();
            }
        } else {
            eycVar = eycVar2;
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

    public in getCurrencyView() {
        return this.h;
    }

    public ewc getDiamondView() {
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
        eyc eycVar = this.c;
        int baseline = eycVar.getBaseline() + eycVar.getTop();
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

    @Override // qrb
    public final void updateColors() {
        si siVar;
        eyc eycVar = this.c;
        if (eycVar != null) {
            try {
                int v0 = xrb.v0(this.a, this.F);
                eycVar.setCursorColor(v0);
                eycVar.setHandlesColor(v0);
                if (!this.G || (siVar = this.h) == null) {
                    return;
                }
                siVar.c.v(v0, false);
                siVar.invalidate();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
