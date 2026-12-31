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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class d3g extends FrameLayout implements tue {
    public static final t43 W = t43.h;
    public int H;
    public final wue I;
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
    public final z2g c;
    public final b1g d;
    public final FrameLayout e;
    public final TextView f;
    public final ek h;
    public ValueAnimator n;
    public ata r;
    public ata s;
    public boolean w;
    public boolean x;
    public boolean y;

    public d3g(int i, wue wueVar, Context context) {
        super(context);
        int i2 = ave.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = wueVar;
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
        addView(linearLayout, g2i.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(pm.M(1.0f));
        linearLayout.addView(frameLayout, g2i.r(59, 60, 16));
        this.H = pm.M(59.0f);
        b1g b1gVar = new b1g(60, context, true);
        this.d = b1gVar;
        b1gVar.g();
        frameLayout.addView(b1gVar, g2i.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = ave.t6;
        bwe.X(textView, i3, wueVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(pm.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, g2i.e(-2, 60, 19));
        z2g z2gVar = new z2g(this, context);
        this.c = z2gVar;
        bwe.X(z2gVar, ave.A6, wueVar);
        bwe.D(z2gVar, i3, wueVar);
        z2gVar.setHint("0");
        z2gVar.setTextSize(1, 44.0f);
        z2gVar.setTypeface(pm.r1("fonts/gram.ttf"));
        z2gVar.setIncludeFontPadding(false);
        z2gVar.setSingleLine(true);
        z2gVar.setGravity(21);
        z2gVar.setBackground(null);
        z2gVar.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        z2gVar.setMinWidth(pm.M(24.0f));
        z2gVar.setHorizontallyScrolling(true);
        z2gVar.setCursorWidth(3.0f);
        z2gVar.setCursorSize(pm.M(48.0f));
        ave.u0(i2, wueVar);
        bwe.l(z2gVar, 30, i2, wueVar);
        bwe.l(z2gVar, 36, i2, wueVar);
        xve K = bwe.K(0.3f, i2);
        bwe.n(z2gVar, 3, K.a, -1, 2, K.d, wueVar);
        z2gVar.setAllowDrawCursor(true);
        z2gVar.setInputType(8194);
        z2gVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        z2gVar.setImeOptions(33554438);
        linearLayout.addView(z2gVar, g2i.r(-2, 60, 16));
        ek ekVar = new ek(context, false, true, false, true, true);
        this.h = ekVar;
        ekVar.c.m(0.35f, 420L, 3.5f, t43.h);
        ekVar.setScaleProperty(0.2f);
        ekVar.setAllowCancel(true);
        ekVar.getDrawable().c0 = new tof(ekVar, (byte) 26);
        ekVar.setTextColor(ave.u0(this.a, wueVar));
        ekVar.setTextSize(pm.M(28.0f));
        ekVar.setTypeface(pm.r1("fonts/gram.ttf"));
        ekVar.setGravity(3);
        ekVar.getDrawable().T = false;
        ekVar.c(rf6.M0(2131749175, null), false, true);
        linearLayout.addView(ekVar, g2i.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new p4f(this, (byte) 9));
        z2gVar.addTextChangedListener(new t02(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        ata ataVar = this.r;
        if (ataVar != null) {
            ataVar.d();
        }
        ata ataVar2 = this.s;
        if (ataVar2 != null) {
            ataVar2.d();
        }
        TextView textView = this.f;
        b1g b1gVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            b1gVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            b1gVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            b1gVar.setEnabled(!this.x);
            b1gVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = b1gVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            b1gVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        b1gVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (b1gVar.getAlpha() < 0.01f) {
            b1gVar.setConversionWobble(f3);
        }
        ata ataVar3 = new ata(new dn4(b1gVar.getConversionWobble()));
        bta btaVar = new bta(0.0f);
        btaVar.a(0.3f);
        btaVar.b(180.0f);
        ataVar3.m = btaVar;
        ataVar3.f(0.1f);
        ataVar3.a = (-f3) * 10.0f;
        ataVar3.b(new e30(this, (byte) 21));
        ataVar3.h();
        this.s = ataVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        ata ataVar4 = new ata(textView, ata.s);
        bta btaVar2 = new bta(0.0f);
        btaVar2.a(0.3f);
        btaVar2.b(180.0f);
        ataVar4.m = btaVar2;
        ataVar4.a = (-f4) * 10.0f;
        ataVar4.h();
        this.r = ataVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new m47(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new jsf(this, (byte) 14));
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
        z2g z2gVar = this.c;
        Editable text = z2gVar.getText();
        boolean z = this.J;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(z2gVar.getHint(), charSequence)) {
                z2gVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            a3g a3gVar = (a3g) arrayList.get(i);
            a3gVar.d = f;
            f += a3gVar.a();
            if (text.getSpanStart(a3gVar) >= 0) {
                text.setSpan(a3gVar, text.getSpanStart(a3gVar), text.getSpanEnd(a3gVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.M >= 1.0f) {
            z2gVar.setMinWidth((!z || text.length() <= 0) ? pm.M(24.0f) : pm.M(3.0f) + z2gVar.getPaddingRight() + z2gVar.getPaddingLeft());
        } else {
            float measureText = z2gVar.getPaint().measureText("0");
            int M = pm.M(24.0f);
            float f2 = this.Q;
            z2gVar.setMinWidth(Math.max(M, z2gVar.getPaddingRight() + z2gVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        }
        z2gVar.requestLayout();
        z2gVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        mub mubVar;
        int i;
        mub mubVar2;
        String str;
        b53 b53Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.J;
        z2g z2gVar = this.c;
        ek ekVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? ave.Ul : ave.xi;
            this.a = i2;
            wue wueVar = this.I;
            int u0 = ave.u0(i2, wueVar);
            bwe.X(textView, z ? ave.Ul : ave.xi, wueVar);
            ekVar.c.v(u0, z2);
            ekVar.invalidate();
            bwe.v(z2gVar, this.a, wueVar);
            bwe.l(z2gVar, 36, this.a, wueVar);
            xve K = bwe.K(0.3f, z ? ave.Ul : ave.xi);
            bwe.n(z2gVar, 3, K.a, -1, 2, K.d, wueVar);
        }
        mub j = b53Var.j();
        String g = b53Var.g();
        boolean equals = TextUtils.equals(g, "USD");
        String str2 = (j == null || TextUtils.isEmpty(j.symbol)) ? equals ? "$" : g : j.symbol;
        boolean z4 = z && (j == null ? equals : j.symbolLeft);
        boolean z5 = j != null && j.spaceBetween;
        boolean z6 = (this.x == z && this.y == z4 && (!z4 || TextUtils.equals(textView.getText(), str2))) ? false : true;
        if (z4) {
            textView.setText(str2);
            mubVar = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str2));
            textView.requestLayout();
        } else {
            mubVar = j;
        }
        this.x = z;
        this.y = z4;
        if (!z) {
            i = pm.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? pm.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.H = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = rf6.M0(2131749175, null);
        } else if (!z4) {
            g = str2;
        }
        ekVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ekVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? pm.M(4.0f) : 0;
        ekVar.setLayoutParams(layoutParams);
        if (!z || mubVar == null) {
            mubVar2 = mubVar;
            str = ",";
        } else {
            mubVar2 = mubVar;
            str = mubVar2.thousandsSeparator;
            if (str == null) {
                str = "";
            }
        }
        String str3 = (!z || mubVar2 == null || TextUtils.isEmpty(mubVar2.decimalSeparator)) ? "." : mubVar2.decimalSeparator;
        if (TextUtils.equals(this.T, str) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str;
        this.U = str3;
        f(z2gVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        b1g b1gVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - b1gVar.getLeft()) - (b1gVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(loa.g(b1gVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - b1gVar.getTop(), f3) - (pm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ek ekVar = this.h;
        int visibility = ekVar.getVisibility();
        z2g z2gVar = this.c;
        float B = (1.0f - f2) * os2.B(z2gVar.getLeft(), visibility == 8 ? z2gVar.getRight() : ekVar.getRight(), 2.0f, width);
        z2gVar.setTranslationX(B);
        ekVar.setTranslationX(B);
        z2gVar.setAlpha(f2);
        ekVar.setAlpha(f2);
        b1gVar.setEnabled(z && !this.x);
        b1gVar.setIntroProgress(f);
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
        z2g z2gVar;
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
        c3g c3gVar = (arrayList4.isEmpty() && this.O.isEmpty() && obj.startsWith("0")) ? new c3g(this, 0.0f) : null;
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
            a3g a3gVar = (a3g) obj2;
            int i8 = length2;
            arrayList5.add(a3gVar.h.c());
            arrayList8.add(Integer.valueOf(a3gVar.a()));
            f2 += a3gVar.a();
            c3g c3gVar2 = a3gVar.n;
            if (c3gVar2 != null) {
                arrayList6.add(c3gVar2.c());
                arrayList7.add(a3gVar.b);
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
        Object[] objArr = (a3g[]) editable.getSpans(0, editable.length(), a3g.class);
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
        c3g c3gVar3 = c3gVar;
        if (this.T.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.N = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        z2g z2gVar2 = this.c;
        if (isAttachedToWindow) {
            z2gVar = z2gVar2;
            i = max;
            if (z2gVar.getSelectionStart() == z2gVar.getSelectionEnd()) {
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
                    a3g a3gVar2 = new a3g(this, valueOf, z6, z3);
                    float measureText = z6 ? z2gVar.getPaint().measureText(this.T) : 0.0f;
                    TextPaint paint = z2gVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (a3gVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(a3gVar2.b) + paint.measureText(a3gVar2.a);
                    paint.setTextSize(textSize);
                    a3gVar2.f = (int) Math.ceil(measureText2);
                    a3gVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && c3gVar3 != null) {
                        a3gVar2.e = a3gVar2.f;
                    }
                    if (this.J && i2 == 0 && this.O.isEmpty() && arrayList4.isEmpty()) {
                        a3gVar2.e = (int) Math.ceil(z2gVar.getPaint().measureText("0"));
                    }
                    i11 += a3gVar2.e;
                    a3gVar2.h = new c3g(this, z5 ? (c3g) arrayList5.get(i13) : i2 == 0 ? c3gVar3 : null, this.N + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        a3gVar2.n = new c3g(this, size2 >= 0 ? (c3g) arrayList6.get(size2) : null, this.N, false);
                        i12 = i15;
                    }
                    arrayList3.add(a3gVar2);
                    this.N += a3gVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(a3gVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    a3g a3gVar3 = (a3g) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    a3gVar3.e = Math.max(0, Math.round(f) - i11) + a3gVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((a3g) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            a3g a3gVar4 = (a3g) arrayList4.get(i17);
                            b3g b3gVar = new b3g(this, a3gVar4.a, a3gVar4.c, (c3g) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(b3gVar);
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
                            arrayList14.add(new b3g(this, (String) arrayList.get(i18), false, (c3g) arrayList6.get(i18)));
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
                    this.L.addUpdateListener(new m1g(this, (byte) 4));
                    this.L.start();
                }
                c();
            }
        } else {
            z2gVar = z2gVar2;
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

    public xo getCurrencyView() {
        return this.h;
    }

    public b1g getDiamondView() {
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
        z2g z2gVar = this.c;
        int baseline = z2gVar.getBaseline() + z2gVar.getTop();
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

    @Override // tue
    public final void updateColors() {
        ek ekVar;
        z2g z2gVar = this.c;
        if (z2gVar != null) {
            try {
                int u0 = ave.u0(this.a, this.I);
                z2gVar.setCursorColor(u0);
                z2gVar.setHandlesColor(u0);
                if (!this.J || (ekVar = this.h) == null) {
                    return;
                }
                ekVar.c.v(u0, false);
                ekVar.invalidate();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
