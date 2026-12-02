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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ozc extends FrameLayout implements xsb {
    public static final q53 T = q53.h;
    public int E;
    public final atb F;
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
    public final kzc c;
    public final jxc d;
    public final FrameLayout e;
    public final TextView f;
    public final ri h;
    public ValueAnimator n;
    public uua r;
    public uua s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ozc(int i, atb atbVar, Context context) {
        super(context);
        int i2 = etb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = atbVar;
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
        addView(linearLayout, vxe.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(gl.M(1.0f));
        linearLayout.addView(frameLayout, vxe.r(59, 60, 16));
        this.E = gl.M(59.0f);
        jxc jxcVar = new jxc(60, context, true);
        this.d = jxcVar;
        jxcVar.g();
        frameLayout.addView(jxcVar, vxe.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = etb.z6;
        cub.X(textView, i3, atbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(gl.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, vxe.e(-2, 60, 19));
        kzc kzcVar = new kzc(this, context);
        this.c = kzcVar;
        cub.X(kzcVar, etb.G6, atbVar);
        cub.D(kzcVar, i3, atbVar);
        kzcVar.setHint("0");
        kzcVar.setTextSize(1, 44.0f);
        kzcVar.setTypeface(gl.o1("fonts/gram.ttf"));
        kzcVar.setIncludeFontPadding(false);
        kzcVar.setSingleLine(true);
        kzcVar.setGravity(21);
        kzcVar.setBackground(null);
        kzcVar.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        kzcVar.setMinWidth(gl.M(24.0f));
        kzcVar.setHorizontallyScrolling(true);
        kzcVar.setCursorWidth(3.0f);
        kzcVar.setCursorSize(gl.M(48.0f));
        etb.v0(i2, atbVar);
        cub.l(kzcVar, 30, i2, atbVar);
        cub.l(kzcVar, 36, i2, atbVar);
        ytb K = cub.K(0.3f, i2);
        cub.n(kzcVar, 3, K.a, -1, 2, K.d, atbVar);
        kzcVar.setAllowDrawCursor(true);
        kzcVar.setInputType(8194);
        kzcVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        kzcVar.setImeOptions(33554438);
        linearLayout.addView(kzcVar, vxe.r(-2, 60, 16));
        ri riVar = new ri(context, false, true, false, true, true);
        this.h = riVar;
        riVar.c.m(0.35f, 420L, 3.5f, q53.h);
        riVar.setScaleProperty(0.2f);
        riVar.setAllowCancel(true);
        riVar.getDrawable().c0 = new lpc(riVar, (byte) 22);
        riVar.setTextColor(etb.v0(this.a, atbVar));
        riVar.setTextSize(gl.M(28.0f));
        riVar.setTypeface(gl.o1("fonts/gram.ttf"));
        riVar.setGravity(3);
        riVar.getDrawable().T = false;
        riVar.c(ue6.M0(2131749279, null), false, true);
        linearLayout.addView(riVar, vxe.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new nxa(this, (byte) 28));
        kzcVar.addTextChangedListener(new h12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        uua uuaVar = this.r;
        if (uuaVar != null) {
            uuaVar.d();
        }
        uua uuaVar2 = this.s;
        if (uuaVar2 != null) {
            uuaVar2.d();
        }
        TextView textView = this.f;
        jxc jxcVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            jxcVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            jxcVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            jxcVar.setEnabled(!this.x);
            jxcVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = jxcVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            jxcVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        jxcVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (jxcVar.getAlpha() < 0.01f) {
            jxcVar.setConversionWobble(f3);
        }
        uua uuaVar3 = new uua(new vm4(jxcVar.getConversionWobble()));
        vua vuaVar = new vua(0.0f);
        vuaVar.a(0.3f);
        vuaVar.b(180.0f);
        uuaVar3.m = vuaVar;
        uuaVar3.f(0.1f);
        uuaVar3.a = (-f3) * 10.0f;
        uuaVar3.b(new s10(this, (byte) 21));
        uuaVar3.h();
        this.s = uuaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        uua uuaVar4 = new uua(textView, uua.s);
        vua vuaVar2 = new vua(0.0f);
        vuaVar2.a(0.3f);
        vuaVar2.b(180.0f);
        uuaVar4.m = vuaVar2;
        uuaVar4.a = (-f4) * 10.0f;
        uuaVar4.h();
        this.r = uuaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new c47(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new ixc(this, (byte) 2));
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
        kzc kzcVar = this.c;
        Editable text = kzcVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(kzcVar.getHint(), charSequence)) {
                kzcVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            lzc lzcVar = (lzc) arrayList.get(i);
            lzcVar.d = f;
            f += lzcVar.a();
            if (text.getSpanStart(lzcVar) >= 0) {
                text.setSpan(lzcVar, text.getSpanStart(lzcVar), text.getSpanEnd(lzcVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            kzcVar.setMinWidth((!z || text.length() <= 0) ? gl.M(24.0f) : gl.M(3.0f) + kzcVar.getPaddingRight() + kzcVar.getPaddingLeft());
        } else {
            float measureText = kzcVar.getPaint().measureText("0");
            int M = gl.M(24.0f);
            float f2 = this.N;
            kzcVar.setMinWidth(Math.max(M, kzcVar.getPaddingRight() + kzcVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        kzcVar.requestLayout();
        kzcVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        y53 y53Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        kzc kzcVar = this.c;
        ri riVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? etb.cm : etb.Fi;
            this.a = i2;
            atb atbVar = this.F;
            int v0 = etb.v0(i2, atbVar);
            cub.X(textView, z ? etb.cm : etb.Fi, atbVar);
            riVar.c.v(v0, z2);
            riVar.invalidate();
            cub.v(kzcVar, this.a, atbVar);
            cub.l(kzcVar, 36, this.a, atbVar);
            ytb K = cub.K(0.3f, z ? etb.cm : etb.Fi);
            cub.n(kzcVar, 3, K.a, -1, 2, K.d, atbVar);
        }
        TL_wallet.currencyRate j = y53Var.j();
        String g = y53Var.g();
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
            i = gl.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? gl.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = ue6.M0(2131749279, null);
        } else if (!z4) {
            g = str2;
        }
        riVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) riVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? gl.M(4.0f) : 0;
        riVar.setLayoutParams(layoutParams);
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
        f(kzcVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        jxc jxcVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - jxcVar.getLeft()) - (jxcVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(nm9.e(jxcVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - jxcVar.getTop(), f3) - (gl.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ri riVar = this.h;
        int visibility = riVar.getVisibility();
        kzc kzcVar = this.c;
        float B = (1.0f - f2) * et2.B(kzcVar.getLeft(), visibility == 8 ? kzcVar.getRight() : riVar.getRight(), 2.0f, width);
        kzcVar.setTranslationX(B);
        riVar.setTranslationX(B);
        kzcVar.setAlpha(f2);
        riVar.setAlpha(f2);
        jxcVar.setEnabled(z && !this.x);
        jxcVar.setIntroProgress(f);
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
        kzc kzcVar;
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
        nzc nzcVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new nzc(this, 0.0f) : null;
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
            lzc lzcVar = (lzc) obj2;
            int i8 = length2;
            arrayList5.add(lzcVar.h.c());
            arrayList8.add(Integer.valueOf(lzcVar.a()));
            f2 += lzcVar.a();
            nzc nzcVar2 = lzcVar.n;
            if (nzcVar2 != null) {
                arrayList6.add(nzcVar2.c());
                arrayList7.add(lzcVar.b);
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
        Object[] objArr = (lzc[]) editable.getSpans(0, editable.length(), lzc.class);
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
        nzc nzcVar3 = nzcVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        kzc kzcVar2 = this.c;
        if (isAttachedToWindow) {
            kzcVar = kzcVar2;
            i = max;
            if (kzcVar.getSelectionStart() == kzcVar.getSelectionEnd()) {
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
                    lzc lzcVar2 = new lzc(this, valueOf, z6, z3);
                    float measureText = z6 ? kzcVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = kzcVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (lzcVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(lzcVar2.b) + paint.measureText(lzcVar2.a);
                    paint.setTextSize(textSize);
                    lzcVar2.f = (int) Math.ceil(measureText2);
                    lzcVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && nzcVar3 != null) {
                        lzcVar2.e = lzcVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        lzcVar2.e = (int) Math.ceil(kzcVar.getPaint().measureText("0"));
                    }
                    i11 += lzcVar2.e;
                    lzcVar2.h = new nzc(this, z5 ? (nzc) arrayList5.get(i13) : i2 == 0 ? nzcVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        lzcVar2.n = new nzc(this, size2 >= 0 ? (nzc) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(lzcVar2);
                    this.K += lzcVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(lzcVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    lzc lzcVar3 = (lzc) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    lzcVar3.e = Math.max(0, Math.round(f) - i11) + lzcVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((lzc) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            lzc lzcVar4 = (lzc) arrayList4.get(i17);
                            mzc mzcVar = new mzc(this, lzcVar4.a, lzcVar4.c, (nzc) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(mzcVar);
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
                            arrayList14.add(new mzc(this, (String) arrayList.get(i18), false, (nzc) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new a2c(this, (byte) 22));
                    this.I.start();
                }
                c();
            }
        } else {
            kzcVar = kzcVar2;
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

    public hn getCurrencyView() {
        return this.h;
    }

    public jxc getDiamondView() {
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
        kzc kzcVar = this.c;
        int baseline = kzcVar.getBaseline() + kzcVar.getTop();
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

    @Override // xsb
    public final void updateColors() {
        ri riVar;
        kzc kzcVar = this.c;
        if (kzcVar != null) {
            try {
                int v0 = etb.v0(this.a, this.F);
                kzcVar.setCursorColor(v0);
                kzcVar.setHandlesColor(v0);
                if (!this.G || (riVar = this.h) == null) {
                    return;
                }
                riVar.c.v(v0, false);
                riVar.invalidate();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
