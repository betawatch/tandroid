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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class shd extends FrameLayout implements e8c {
    public static final m93 W = m93.h;
    public int H;
    public final h8c I;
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
    public final ohd c;
    public final ofd d;
    public final FrameLayout e;
    public final TextView f;
    public final nk h;
    public ValueAnimator n;
    public g9b r;
    public g9b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public shd(int i, h8c h8cVar, Context context) {
        super(context);
        int i2 = l8c.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = h8cVar;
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
        addView(linearLayout, mgf.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(cn.M(1.0f));
        linearLayout.addView(frameLayout, mgf.r(59, 60, 16));
        this.H = cn.M(59.0f);
        ofd ofdVar = new ofd(60, context, true);
        this.d = ofdVar;
        ofdVar.g();
        frameLayout.addView(ofdVar, mgf.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = l8c.t6;
        n9c.X(textView, i3, h8cVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(cn.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, mgf.e(-2, 60, 19));
        ohd ohdVar = new ohd(this, context);
        this.c = ohdVar;
        n9c.X(ohdVar, l8c.A6, h8cVar);
        n9c.D(ohdVar, i3, h8cVar);
        ohdVar.setHint("0");
        ohdVar.setTextSize(1, 44.0f);
        ohdVar.setTypeface(cn.r1("fonts/gram.ttf"));
        ohdVar.setIncludeFontPadding(false);
        ohdVar.setSingleLine(true);
        ohdVar.setGravity(21);
        ohdVar.setBackground(null);
        ohdVar.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        ohdVar.setMinWidth(cn.M(24.0f));
        ohdVar.setHorizontallyScrolling(true);
        ohdVar.setCursorWidth(3.0f);
        ohdVar.setCursorSize(cn.M(48.0f));
        l8c.u0(i2, h8cVar);
        n9c.l(ohdVar, 30, i2, h8cVar);
        n9c.l(ohdVar, 36, i2, h8cVar);
        j9c K = n9c.K(0.3f, i2);
        n9c.n(ohdVar, 3, K.a, -1, 2, K.d, h8cVar);
        ohdVar.setAllowDrawCursor(true);
        ohdVar.setInputType(8194);
        ohdVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        ohdVar.setImeOptions(33554438);
        linearLayout.addView(ohdVar, mgf.r(-2, 60, 16));
        nk nkVar = new nk(context, false, true, false, true, true);
        this.h = nkVar;
        nkVar.c.m(0.35f, 420L, 3.5f, m93.h);
        nkVar.setScaleProperty(0.2f);
        nkVar.setAllowCancel(true);
        nkVar.getDrawable().c0 = new g8d(nkVar, (byte) 17);
        nkVar.setTextColor(l8c.u0(this.a, h8cVar));
        nkVar.setTextSize(cn.M(28.0f));
        nkVar.setTypeface(cn.r1("fonts/gram.ttf"));
        nkVar.setGravity(3);
        nkVar.getDrawable().T = false;
        nkVar.c(xo6.M0(2131749172, null), false, true);
        linearLayout.addView(nkVar, mgf.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new hpc(this, (byte) 6));
        ohdVar.addTextChangedListener(new y32(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        g9b g9bVar = this.r;
        if (g9bVar != null) {
            g9bVar.d();
        }
        g9b g9bVar2 = this.s;
        if (g9bVar2 != null) {
            g9bVar2.d();
        }
        TextView textView = this.f;
        ofd ofdVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            ofdVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            ofdVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            ofdVar.setEnabled(!this.x);
            ofdVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = ofdVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            ofdVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        ofdVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (ofdVar.getAlpha() < 0.01f) {
            ofdVar.setConversionWobble(f3);
        }
        g9b g9bVar3 = new g9b(new tt4(ofdVar.getConversionWobble()));
        h9b h9bVar = new h9b(0.0f);
        h9bVar.a(0.3f);
        h9bVar.b(180.0f);
        g9bVar3.m = h9bVar;
        g9bVar3.f(0.1f);
        g9bVar3.a = (-f3) * 10.0f;
        g9bVar3.b(new a40(this, (byte) 21));
        g9bVar3.h();
        this.s = g9bVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        g9b g9bVar4 = new g9b(textView, g9b.s);
        h9b h9bVar2 = new h9b(0.0f);
        h9bVar2.a(0.3f);
        h9bVar2.b(180.0f);
        g9bVar4.m = h9bVar2;
        g9bVar4.a = (-f4) * 10.0f;
        g9bVar4.h();
        this.r = g9bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new ke7(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new q9d(this, (byte) 11));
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
        ohd ohdVar = this.c;
        Editable text = ohdVar.getText();
        boolean z = this.J;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(ohdVar.getHint(), charSequence)) {
                ohdVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            phd phdVar = (phd) arrayList.get(i);
            phdVar.d = f;
            f += phdVar.a();
            if (text.getSpanStart(phdVar) >= 0) {
                text.setSpan(phdVar, text.getSpanStart(phdVar), text.getSpanEnd(phdVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.M >= 1.0f) {
            ohdVar.setMinWidth((!z || text.length() <= 0) ? cn.M(24.0f) : cn.M(3.0f) + ohdVar.getPaddingRight() + ohdVar.getPaddingLeft());
        } else {
            float measureText = ohdVar.getPaint().measureText("0");
            int M = cn.M(24.0f);
            float f2 = this.Q;
            ohdVar.setMinWidth(Math.max(M, ohdVar.getPaddingRight() + ohdVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        }
        ohdVar.requestLayout();
        ohdVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        u93 u93Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.J;
        ohd ohdVar = this.c;
        nk nkVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? l8c.Ul : l8c.xi;
            this.a = i2;
            h8c h8cVar = this.I;
            int u0 = l8c.u0(i2, h8cVar);
            n9c.X(textView, z ? l8c.Ul : l8c.xi, h8cVar);
            nkVar.c.v(u0, z2);
            nkVar.invalidate();
            n9c.v(ohdVar, this.a, h8cVar);
            n9c.l(ohdVar, 36, this.a, h8cVar);
            j9c K = n9c.K(0.3f, z ? l8c.Ul : l8c.xi);
            n9c.n(ohdVar, 3, K.a, -1, 2, K.d, h8cVar);
        }
        TL_wallet.currencyRate j = u93Var.j();
        String g = u93Var.g();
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
            i = cn.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? cn.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.H = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = xo6.M0(2131749172, null);
        } else if (!z4) {
            g = str2;
        }
        nkVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) nkVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? cn.M(4.0f) : 0;
        nkVar.setLayoutParams(layoutParams);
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
        f(ohdVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        ofd ofdVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - ofdVar.getLeft()) - (ofdVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(dg9.v(ofdVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - ofdVar.getTop(), f3) - (cn.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        nk nkVar = this.h;
        int visibility = nkVar.getVisibility();
        ohd ohdVar = this.c;
        float B = (1.0f - f2) * ax2.B(ohdVar.getLeft(), visibility == 8 ? ohdVar.getRight() : nkVar.getRight(), 2.0f, width);
        ohdVar.setTranslationX(B);
        nkVar.setTranslationX(B);
        ohdVar.setAlpha(f2);
        nkVar.setAlpha(f2);
        ofdVar.setEnabled(z && !this.x);
        ofdVar.setIntroProgress(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Editable editable) {
        byte b;
        float f;
        int max;
        ohd ohdVar;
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
        rhd rhdVar = (arrayList4.isEmpty() && this.O.isEmpty() && obj.startsWith("0")) ? new rhd(this, 0.0f) : null;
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
            phd phdVar = (phd) obj2;
            int i8 = length2;
            arrayList5.add(phdVar.h.c());
            arrayList8.add(Integer.valueOf(phdVar.a()));
            f2 += phdVar.a();
            rhd rhdVar2 = phdVar.n;
            if (rhdVar2 != null) {
                arrayList6.add(rhdVar2.c());
                arrayList7.add(phdVar.b);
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
        Object[] objArr = (phd[]) editable.getSpans(0, editable.length(), phd.class);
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
        rhd rhdVar3 = rhdVar;
        if (this.T.isEmpty()) {
            f = f2;
            max = 0;
            b = 3;
        } else {
            b = 3;
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.N = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        ohd ohdVar2 = this.c;
        if (isAttachedToWindow) {
            ohdVar = ohdVar2;
            i = max;
            if (ohdVar.getSelectionStart() == ohdVar.getSelectionEnd()) {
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
                    phd phdVar2 = new phd(this, valueOf, z6, z3);
                    float measureText = z6 ? ohdVar.getPaint().measureText(this.T) : 0.0f;
                    TextPaint paint = ohdVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (phdVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(phdVar2.b) + paint.measureText(phdVar2.a);
                    paint.setTextSize(textSize);
                    phdVar2.f = (int) Math.ceil(measureText2);
                    phdVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && rhdVar3 != null) {
                        phdVar2.e = phdVar2.f;
                    }
                    if (this.J && i2 == 0 && this.O.isEmpty() && arrayList4.isEmpty()) {
                        phdVar2.e = (int) Math.ceil(ohdVar.getPaint().measureText("0"));
                    }
                    i11 += phdVar2.e;
                    phdVar2.h = new rhd(this, z5 ? (rhd) arrayList5.get(i13) : i2 == 0 ? rhdVar3 : null, this.N + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        phdVar2.n = new rhd(this, size2 >= 0 ? (rhd) arrayList6.get(size2) : null, this.N, false);
                        i12 = i15;
                    }
                    arrayList3.add(phdVar2);
                    this.N += phdVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(phdVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    phd phdVar3 = (phd) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    phdVar3.e = Math.max(0, Math.round(f) - i11) + phdVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((phd) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            phd phdVar4 = (phd) arrayList4.get(i17);
                            qhd qhdVar = new qhd(this, phdVar4.a, phdVar4.c, (rhd) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(qhdVar);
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
                            arrayList14.add(new qhd(this, (String) arrayList.get(i18), false, (rhd) arrayList6.get(i18)));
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
                    this.L.addUpdateListener(new zgd(this, b));
                    this.L.start();
                }
                c();
            }
        } else {
            ohdVar = ohdVar2;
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

    public kp getCurrencyView() {
        return this.h;
    }

    public ofd getDiamondView() {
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
        ohd ohdVar = this.c;
        int baseline = ohdVar.getBaseline() + ohdVar.getTop();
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

    @Override // e8c
    public final void updateColors() {
        nk nkVar;
        ohd ohdVar = this.c;
        if (ohdVar != null) {
            try {
                int u0 = l8c.u0(this.a, this.I);
                ohdVar.setCursorColor(u0);
                ohdVar.setHandlesColor(u0);
                if (!this.J || (nkVar = this.h) == null) {
                    return;
                }
                nkVar.c.v(u0, false);
                nkVar.invalidate();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
