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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ixc extends FrameLayout implements tqb {
    public static final r53 T = r53.h;
    public int E;
    public final wqb F;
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
    public final exc c;
    public final evc d;
    public final FrameLayout e;
    public final TextView f;
    public final sj h;
    public ValueAnimator n;
    public qsa r;
    public qsa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ixc(Context context, wqb wqbVar) {
        super(context);
        int i = brb.Fi;
        this.a = i;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = wqbVar;
        byte b = 1;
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
        addView(linearLayout, dve.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(hm.L(1.0f));
        linearLayout.addView(frameLayout, dve.r(59, 60, 16));
        this.E = hm.L(59.0f);
        evc evcVar = new evc(60, context, true);
        this.d = evcVar;
        evcVar.g();
        frameLayout.addView(evcVar, dve.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i2 = brb.z6;
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(hm.n1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, dve.e(-2, 60, 19));
        exc excVar = new exc(this, context);
        this.c = excVar;
        asb.X(excVar, brb.G6, wqbVar);
        asb.D(excVar, i2, wqbVar);
        excVar.setHint("0");
        excVar.setTextSize(1, 44.0f);
        excVar.setTypeface(hm.n1("fonts/gram.ttf"));
        excVar.setIncludeFontPadding(false);
        excVar.setSingleLine(true);
        excVar.setGravity(21);
        excVar.setBackground(null);
        excVar.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        excVar.setMinWidth(hm.L(24.0f));
        excVar.setHorizontallyScrolling(true);
        excVar.setCursorWidth(3.0f);
        excVar.setCursorSize(hm.L(48.0f));
        brb.v0(i, wqbVar);
        asb.l(excVar, 30, i, wqbVar);
        asb.l(excVar, 36, i, wqbVar);
        wrb K = asb.K(0.3f, i);
        asb.n(excVar, 3, K.a, -1, 2, K.d, wqbVar);
        excVar.setAllowDrawCursor(true);
        excVar.setInputType(8194);
        excVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        excVar.setImeOptions(33554438);
        linearLayout.addView(excVar, dve.r(-2, 60, 16));
        sj sjVar = new sj(context, false, true, false, true, true);
        this.h = sjVar;
        sjVar.c.m(0.35f, 420L, 3.5f, r53.h);
        sjVar.setScaleProperty(0.2f);
        sjVar.setAllowCancel(true);
        sjVar.getDrawable().c0 = new boc(sjVar, (byte) 17);
        sjVar.setTextColor(brb.v0(this.a, wqbVar));
        sjVar.setTextSize(hm.L(28.0f));
        sjVar.setTypeface(hm.n1("fonts/gram.ttf"));
        sjVar.setGravity(3);
        sjVar.getDrawable().T = false;
        sjVar.c(nd6.M0(2131749255, null), false, true);
        linearLayout.addView(sjVar, dve.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new swc(this, b));
        excVar.addTextChangedListener(new r12(this, b));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        qsa qsaVar = this.r;
        if (qsaVar != null) {
            qsaVar.d();
        }
        qsa qsaVar2 = this.s;
        if (qsaVar2 != null) {
            qsaVar2.d();
        }
        TextView textView = this.f;
        evc evcVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            evcVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            evcVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            evcVar.setEnabled(!this.x);
            evcVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = evcVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            evcVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        evcVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (evcVar.getAlpha() < 0.01f) {
            evcVar.setConversionWobble(f3);
        }
        qsa qsaVar3 = new qsa(new bm4(evcVar.getConversionWobble()));
        rsa rsaVar = new rsa(0.0f);
        rsaVar.a(0.3f);
        rsaVar.b(180.0f);
        qsaVar3.m = rsaVar;
        qsaVar3.f(0.1f);
        qsaVar3.a = (-f3) * 10.0f;
        qsaVar3.b(new h20(this, (byte) 22));
        qsaVar3.h();
        this.s = qsaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        qsa qsaVar4 = new qsa(textView, qsa.s);
        rsa rsaVar2 = new rsa(0.0f);
        rsaVar2.a(0.3f);
        rsaVar2.b(180.0f);
        qsaVar4.m = rsaVar2;
        qsaVar4.a = (-f4) * 10.0f;
        qsaVar4.h();
        this.r = qsaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new w27(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new dvc(this, (byte) 2));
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
        exc excVar = this.c;
        Editable text = excVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(excVar.getHint(), charSequence)) {
                excVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            fxc fxcVar = (fxc) arrayList.get(i);
            fxcVar.d = f;
            f += fxcVar.a();
            if (text.getSpanStart(fxcVar) >= 0) {
                text.setSpan(fxcVar, text.getSpanStart(fxcVar), text.getSpanEnd(fxcVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            excVar.setMinWidth((!z || text.length() <= 0) ? hm.L(24.0f) : hm.L(3.0f) + excVar.getPaddingRight() + excVar.getPaddingLeft());
        } else {
            float measureText = excVar.getPaint().measureText("0");
            int L = hm.L(24.0f);
            float f2 = this.N;
            excVar.setMinWidth(Math.max(L, excVar.getPaddingRight() + excVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        excVar.requestLayout();
        excVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        z53 z53Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        exc excVar = this.c;
        sj sjVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? brb.cm : brb.Fi;
            this.a = i2;
            wqb wqbVar = this.F;
            int v0 = brb.v0(i2, wqbVar);
            asb.X(textView, z ? brb.cm : brb.Fi, wqbVar);
            sjVar.c.v(v0, z2);
            sjVar.invalidate();
            asb.v(excVar, this.a, wqbVar);
            asb.l(excVar, 36, this.a, wqbVar);
            wrb K = asb.K(0.3f, z ? brb.cm : brb.Fi);
            asb.n(excVar, 3, K.a, -1, 2, K.d, wqbVar);
        }
        TL_wallet.currencyRate j = z53Var.j();
        String g = z53Var.g();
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
            i = hm.L(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? hm.L(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = nd6.M0(2131749255, null);
        } else if (!z4) {
            g = str2;
        }
        sjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) sjVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? hm.L(4.0f) : 0;
        sjVar.setLayoutParams(layoutParams);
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
        f(excVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        evc evcVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - evcVar.getLeft()) - (evcVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(mk9.e(evcVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - evcVar.getTop(), f3) - (hm.L(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        sj sjVar = this.h;
        int visibility = sjVar.getVisibility();
        exc excVar = this.c;
        float left = (1.0f - f2) * (width - ((excVar.getLeft() + (visibility == 8 ? excVar.getRight() : sjVar.getRight())) / 2.0f));
        excVar.setTranslationX(left);
        sjVar.setTranslationX(left);
        excVar.setAlpha(f2);
        sjVar.setAlpha(f2);
        evcVar.setEnabled(z && !this.x);
        evcVar.setIntroProgress(f);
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
        exc excVar;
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
        hxc hxcVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new hxc(this, 0.0f) : null;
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
            fxc fxcVar = (fxc) obj2;
            int i8 = length2;
            arrayList5.add(fxcVar.h.c());
            arrayList8.add(Integer.valueOf(fxcVar.a()));
            f2 += fxcVar.a();
            hxc hxcVar2 = fxcVar.n;
            if (hxcVar2 != null) {
                arrayList6.add(hxcVar2.c());
                arrayList7.add(fxcVar.b);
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
        Object[] objArr = (fxc[]) editable.getSpans(0, editable.length(), fxc.class);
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
        hxc hxcVar3 = hxcVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        exc excVar2 = this.c;
        if (isAttachedToWindow) {
            excVar = excVar2;
            i = max;
            if (excVar.getSelectionStart() == excVar.getSelectionEnd()) {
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
                    fxc fxcVar2 = new fxc(this, valueOf, z6, z3);
                    float measureText = z6 ? excVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = excVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (fxcVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(fxcVar2.b) + paint.measureText(fxcVar2.a);
                    paint.setTextSize(textSize);
                    fxcVar2.f = (int) Math.ceil(measureText2);
                    fxcVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && hxcVar3 != null) {
                        fxcVar2.e = fxcVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        fxcVar2.e = (int) Math.ceil(excVar.getPaint().measureText("0"));
                    }
                    i11 += fxcVar2.e;
                    fxcVar2.h = new hxc(this, z5 ? (hxc) arrayList5.get(i13) : i2 == 0 ? hxcVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        fxcVar2.n = new hxc(this, size2 >= 0 ? (hxc) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(fxcVar2);
                    this.K += fxcVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(fxcVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    fxc fxcVar3 = (fxc) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    fxcVar3.e = Math.max(0, Math.round(f) - i11) + fxcVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((fxc) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            fxc fxcVar4 = (fxc) arrayList4.get(i17);
                            gxc gxcVar = new gxc(this, fxcVar4.a, fxcVar4.c, (hxc) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(gxcVar);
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
                            arrayList14.add(new gxc(this, (String) arrayList.get(i18), false, (hxc) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new w1c(this, (byte) 20));
                    this.I.start();
                }
                c();
            }
        } else {
            excVar = excVar2;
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

    public jo getCurrencyView() {
        return this.h;
    }

    public evc getDiamondView() {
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
        exc excVar = this.c;
        int baseline = excVar.getBaseline() + excVar.getTop();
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

    @Override // tqb
    public final void updateColors() {
        sj sjVar;
        exc excVar = this.c;
        if (excVar != null) {
            try {
                int v0 = brb.v0(this.a, this.F);
                excVar.setCursorColor(v0);
                excVar.setHandlesColor(v0);
                if (!this.G || (sjVar = this.h) == null) {
                    return;
                }
                sjVar.c.v(v0, false);
                sjVar.invalidate();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
