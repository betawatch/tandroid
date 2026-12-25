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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jgd extends FrameLayout implements w6c {
    public static final k93 W = k93.h;
    public int H;
    public final z6c I;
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
    public final fgd c;
    public final ded d;
    public final FrameLayout e;
    public final TextView f;
    public final nk h;
    public ValueAnimator n;
    public h8b r;
    public h8b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jgd(int i, z6c z6cVar, Context context) {
        super(context);
        int i2 = d7c.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = z6cVar;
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
        addView(linearLayout, eff.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(cn.M(1.0f));
        linearLayout.addView(frameLayout, eff.r(59, 60, 16));
        this.H = cn.M(59.0f);
        ded dedVar = new ded(60, context, true);
        this.d = dedVar;
        dedVar.g();
        frameLayout.addView(dedVar, eff.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = d7c.t6;
        f8c.X(textView, i3, z6cVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(cn.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, eff.e(-2, 60, 19));
        fgd fgdVar = new fgd(this, context);
        this.c = fgdVar;
        f8c.X(fgdVar, d7c.A6, z6cVar);
        f8c.D(fgdVar, i3, z6cVar);
        fgdVar.setHint("0");
        fgdVar.setTextSize(1, 44.0f);
        fgdVar.setTypeface(cn.r1("fonts/gram.ttf"));
        fgdVar.setIncludeFontPadding(false);
        fgdVar.setSingleLine(true);
        fgdVar.setGravity(21);
        fgdVar.setBackground(null);
        fgdVar.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        fgdVar.setMinWidth(cn.M(24.0f));
        fgdVar.setHorizontallyScrolling(true);
        fgdVar.setCursorWidth(3.0f);
        fgdVar.setCursorSize(cn.M(48.0f));
        d7c.u0(i2, z6cVar);
        f8c.l(fgdVar, 30, i2, z6cVar);
        f8c.l(fgdVar, 36, i2, z6cVar);
        b8c K = f8c.K(0.3f, i2);
        f8c.n(fgdVar, 3, K.a, -1, 2, K.d, z6cVar);
        fgdVar.setAllowDrawCursor(true);
        fgdVar.setInputType(8194);
        fgdVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        fgdVar.setImeOptions(33554438);
        linearLayout.addView(fgdVar, eff.r(-2, 60, 16));
        nk nkVar = new nk(context, false, true, false, true, true);
        this.h = nkVar;
        nkVar.c.m(0.35f, 420L, 3.5f, k93.h);
        nkVar.setScaleProperty(0.2f);
        nkVar.setAllowCancel(true);
        nkVar.getDrawable().c0 = new z5d(nkVar, (byte) 20);
        nkVar.setTextColor(d7c.u0(this.a, z6cVar));
        nkVar.setTextSize(cn.M(28.0f));
        nkVar.setTypeface(cn.r1("fonts/gram.ttf"));
        nkVar.setGravity(3);
        nkVar.getDrawable().T = false;
        nkVar.c(uo6.M0(2131749175, null), false, true);
        linearLayout.addView(nkVar, eff.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new wmc(this, (byte) 7));
        fgdVar.addTextChangedListener(new w32(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        h8b h8bVar = this.r;
        if (h8bVar != null) {
            h8bVar.d();
        }
        h8b h8bVar2 = this.s;
        if (h8bVar2 != null) {
            h8bVar2.d();
        }
        TextView textView = this.f;
        ded dedVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            dedVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            dedVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            dedVar.setEnabled(!this.x);
            dedVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = dedVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            dedVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        dedVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (dedVar.getAlpha() < 0.01f) {
            dedVar.setConversionWobble(f3);
        }
        h8b h8bVar3 = new h8b(new rt4(dedVar.getConversionWobble()));
        i8b i8bVar = new i8b(0.0f);
        i8bVar.a(0.3f);
        i8bVar.b(180.0f);
        h8bVar3.m = i8bVar;
        h8bVar3.f(0.1f);
        h8bVar3.a = (-f3) * 10.0f;
        h8bVar3.b(new a40(this, (byte) 21));
        h8bVar3.h();
        this.s = h8bVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        h8b h8bVar4 = new h8b(textView, h8b.s);
        i8b i8bVar2 = new i8b(0.0f);
        i8bVar2.a(0.3f);
        i8bVar2.b(180.0f);
        h8bVar4.m = i8bVar2;
        h8bVar4.a = (-f4) * 10.0f;
        h8bVar4.h();
        this.r = h8bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new vd7(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new e8d(this, (byte) 11));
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
        fgd fgdVar = this.c;
        Editable text = fgdVar.getText();
        boolean z = this.J;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(fgdVar.getHint(), charSequence)) {
                fgdVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            ggd ggdVar = (ggd) arrayList.get(i);
            ggdVar.d = f;
            f += ggdVar.a();
            if (text.getSpanStart(ggdVar) >= 0) {
                text.setSpan(ggdVar, text.getSpanStart(ggdVar), text.getSpanEnd(ggdVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.M >= 1.0f) {
            fgdVar.setMinWidth((!z || text.length() <= 0) ? cn.M(24.0f) : cn.M(3.0f) + fgdVar.getPaddingRight() + fgdVar.getPaddingLeft());
        } else {
            float measureText = fgdVar.getPaint().measureText("0");
            int M = cn.M(24.0f);
            float f2 = this.Q;
            fgdVar.setMinWidth(Math.max(M, fgdVar.getPaddingRight() + fgdVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        }
        fgdVar.requestLayout();
        fgdVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        s93 s93Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.J;
        fgd fgdVar = this.c;
        nk nkVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? d7c.Ul : d7c.xi;
            this.a = i2;
            z6c z6cVar = this.I;
            int u0 = d7c.u0(i2, z6cVar);
            f8c.X(textView, z ? d7c.Ul : d7c.xi, z6cVar);
            nkVar.c.v(u0, z2);
            nkVar.invalidate();
            f8c.v(fgdVar, this.a, z6cVar);
            f8c.l(fgdVar, 36, this.a, z6cVar);
            b8c K = f8c.K(0.3f, z ? d7c.Ul : d7c.xi);
            f8c.n(fgdVar, 3, K.a, -1, 2, K.d, z6cVar);
        }
        TL_wallet.currencyRate j = s93Var.j();
        String g = s93Var.g();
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
            g = uo6.M0(2131749175, null);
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
        f(fgdVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        ded dedVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - dedVar.getLeft()) - (dedVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(hd9.u(dedVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - dedVar.getTop(), f3) - (cn.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        nk nkVar = this.h;
        int visibility = nkVar.getVisibility();
        fgd fgdVar = this.c;
        float B = (1.0f - f2) * yw2.B(fgdVar.getLeft(), visibility == 8 ? fgdVar.getRight() : nkVar.getRight(), 2.0f, width);
        fgdVar.setTranslationX(B);
        nkVar.setTranslationX(B);
        fgdVar.setAlpha(f2);
        nkVar.setAlpha(f2);
        dedVar.setEnabled(z && !this.x);
        dedVar.setIntroProgress(f);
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
        fgd fgdVar;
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
        igd igdVar = (arrayList4.isEmpty() && this.O.isEmpty() && obj.startsWith("0")) ? new igd(this, 0.0f) : null;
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
            ggd ggdVar = (ggd) obj2;
            int i8 = length2;
            arrayList5.add(ggdVar.h.c());
            arrayList8.add(Integer.valueOf(ggdVar.a()));
            f2 += ggdVar.a();
            igd igdVar2 = ggdVar.n;
            if (igdVar2 != null) {
                arrayList6.add(igdVar2.c());
                arrayList7.add(ggdVar.b);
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
        Object[] objArr = (ggd[]) editable.getSpans(0, editable.length(), ggd.class);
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
        igd igdVar3 = igdVar;
        if (this.T.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.N = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        fgd fgdVar2 = this.c;
        if (isAttachedToWindow) {
            fgdVar = fgdVar2;
            i = max;
            if (fgdVar.getSelectionStart() == fgdVar.getSelectionEnd()) {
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
                    ggd ggdVar2 = new ggd(this, valueOf, z6, z3);
                    float measureText = z6 ? fgdVar.getPaint().measureText(this.T) : 0.0f;
                    TextPaint paint = fgdVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (ggdVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(ggdVar2.b) + paint.measureText(ggdVar2.a);
                    paint.setTextSize(textSize);
                    ggdVar2.f = (int) Math.ceil(measureText2);
                    ggdVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && igdVar3 != null) {
                        ggdVar2.e = ggdVar2.f;
                    }
                    if (this.J && i2 == 0 && this.O.isEmpty() && arrayList4.isEmpty()) {
                        ggdVar2.e = (int) Math.ceil(fgdVar.getPaint().measureText("0"));
                    }
                    i11 += ggdVar2.e;
                    ggdVar2.h = new igd(this, z5 ? (igd) arrayList5.get(i13) : i2 == 0 ? igdVar3 : null, this.N + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        ggdVar2.n = new igd(this, size2 >= 0 ? (igd) arrayList6.get(size2) : null, this.N, false);
                        i12 = i15;
                    }
                    arrayList3.add(ggdVar2);
                    this.N += ggdVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(ggdVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    ggd ggdVar3 = (ggd) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    ggdVar3.e = Math.max(0, Math.round(f) - i11) + ggdVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((ggd) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            ggd ggdVar4 = (ggd) arrayList4.get(i17);
                            hgd hgdVar = new hgd(this, ggdVar4.a, ggdVar4.c, (igd) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(hgdVar);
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
                            arrayList14.add(new hgd(this, (String) arrayList.get(i18), false, (igd) arrayList6.get(i18)));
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
                    this.L.addUpdateListener(new oed(this, (byte) 4));
                    this.L.start();
                }
                c();
            }
        } else {
            fgdVar = fgdVar2;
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

    public ded getDiamondView() {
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
        fgd fgdVar = this.c;
        int baseline = fgdVar.getBaseline() + fgdVar.getTop();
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

    @Override // w6c
    public final void updateColors() {
        nk nkVar;
        fgd fgdVar = this.c;
        if (fgdVar != null) {
            try {
                int u0 = d7c.u0(this.a, this.I);
                fgdVar.setCursorColor(u0);
                fgdVar.setHandlesColor(u0);
                if (!this.J || (nkVar = this.h) == null) {
                    return;
                }
                nkVar.c.v(u0, false);
                nkVar.invalidate();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
