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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a3g extends FrameLayout implements xue {
    public static final q33 W = q33.h;
    public int H;
    public final ave I;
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
    public final w2g c;
    public final x0g d;
    public final FrameLayout e;
    public final TextView f;
    public final ek h;
    public ValueAnimator n;
    public eoa r;
    public eoa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public a3g(int i, ave aveVar, Context context) {
        super(context);
        int i2 = eve.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = aveVar;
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
        addView(linearLayout, f2i.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(pm.M(1.0f));
        linearLayout.addView(frameLayout, f2i.r(59, 60, 16));
        this.H = pm.M(59.0f);
        x0g x0gVar = new x0g(60, context, true);
        this.d = x0gVar;
        x0gVar.g();
        frameLayout.addView(x0gVar, f2i.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = eve.t6;
        fwe.X(textView, i3, aveVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(pm.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, f2i.e(-2, 60, 19));
        w2g w2gVar = new w2g(this, context);
        this.c = w2gVar;
        fwe.X(w2gVar, eve.A6, aveVar);
        fwe.D(w2gVar, i3, aveVar);
        w2gVar.setHint("0");
        w2gVar.setTextSize(1, 44.0f);
        w2gVar.setTypeface(pm.r1("fonts/gram.ttf"));
        w2gVar.setIncludeFontPadding(false);
        w2gVar.setSingleLine(true);
        w2gVar.setGravity(21);
        w2gVar.setBackground(null);
        w2gVar.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        w2gVar.setMinWidth(pm.M(24.0f));
        w2gVar.setHorizontallyScrolling(true);
        w2gVar.setCursorWidth(3.0f);
        w2gVar.setCursorSize(pm.M(48.0f));
        eve.u0(i2, aveVar);
        fwe.l(w2gVar, 30, i2, aveVar);
        fwe.l(w2gVar, 36, i2, aveVar);
        bwe K = fwe.K(0.3f, i2);
        fwe.n(w2gVar, 3, K.a, -1, 2, K.d, aveVar);
        w2gVar.setAllowDrawCursor(true);
        w2gVar.setInputType(8194);
        w2gVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        w2gVar.setImeOptions(33554438);
        linearLayout.addView(w2gVar, f2i.r(-2, 60, 16));
        ek ekVar = new ek(context, false, true, false, true, true);
        this.h = ekVar;
        ekVar.c.m(0.35f, 420L, 3.5f, q33.h);
        ekVar.setScaleProperty(0.2f);
        ekVar.setAllowCancel(true);
        ekVar.getDrawable().c0 = new fpf(ekVar, (byte) 25);
        ekVar.setTextColor(eve.u0(this.a, aveVar));
        ekVar.setTextSize(pm.M(28.0f));
        ekVar.setTypeface(pm.r1("fonts/gram.ttf"));
        ekVar.setGravity(3);
        ekVar.getDrawable().T = false;
        ekVar.c(md6.M0(2131749175, null), false, true);
        linearLayout.addView(ekVar, f2i.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new t4f(this, (byte) 9));
        w2gVar.addTextChangedListener(new g02(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        eoa eoaVar = this.r;
        if (eoaVar != null) {
            eoaVar.d();
        }
        eoa eoaVar2 = this.s;
        if (eoaVar2 != null) {
            eoaVar2.d();
        }
        TextView textView = this.f;
        x0g x0gVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            x0gVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            x0gVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            x0gVar.setEnabled(!this.x);
            x0gVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = x0gVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            x0gVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        x0gVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (x0gVar.getAlpha() < 0.01f) {
            x0gVar.setConversionWobble(f3);
        }
        eoa eoaVar3 = new eoa(new jl4(x0gVar.getConversionWobble()));
        foa foaVar = new foa(0.0f);
        foaVar.a(0.3f);
        foaVar.b(180.0f);
        eoaVar3.m = foaVar;
        eoaVar3.f(0.1f);
        eoaVar3.a = (-f3) * 10.0f;
        eoaVar3.b(new d30(this, (byte) 21));
        eoaVar3.h();
        this.s = eoaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        eoa eoaVar4 = new eoa(textView, eoa.s);
        foa foaVar2 = new foa(0.0f);
        foaVar2.a(0.3f);
        foaVar2.b(180.0f);
        eoaVar4.m = foaVar2;
        eoaVar4.a = (-f4) * 10.0f;
        eoaVar4.h();
        this.r = eoaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new e27(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new hsf(this, (byte) 14));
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
        w2g w2gVar = this.c;
        Editable text = w2gVar.getText();
        boolean z = this.J;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(w2gVar.getHint(), charSequence)) {
                w2gVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            x2g x2gVar = (x2g) arrayList.get(i);
            x2gVar.d = f;
            f += x2gVar.a();
            if (text.getSpanStart(x2gVar) >= 0) {
                text.setSpan(x2gVar, text.getSpanStart(x2gVar), text.getSpanEnd(x2gVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.M >= 1.0f) {
            w2gVar.setMinWidth((!z || text.length() <= 0) ? pm.M(24.0f) : pm.M(3.0f) + w2gVar.getPaddingRight() + w2gVar.getPaddingLeft());
        } else {
            float measureText = w2gVar.getPaint().measureText("0");
            int M = pm.M(24.0f);
            float f2 = this.Q;
            w2gVar.setMinWidth(Math.max(M, w2gVar.getPaddingRight() + w2gVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        }
        w2gVar.requestLayout();
        w2gVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        upb upbVar;
        int i;
        upb upbVar2;
        String str;
        y33 y33Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.J;
        w2g w2gVar = this.c;
        ek ekVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? eve.Ul : eve.xi;
            this.a = i2;
            ave aveVar = this.I;
            int u0 = eve.u0(i2, aveVar);
            fwe.X(textView, z ? eve.Ul : eve.xi, aveVar);
            ekVar.c.v(u0, z2);
            ekVar.invalidate();
            fwe.v(w2gVar, this.a, aveVar);
            fwe.l(w2gVar, 36, this.a, aveVar);
            bwe K = fwe.K(0.3f, z ? eve.Ul : eve.xi);
            fwe.n(w2gVar, 3, K.a, -1, 2, K.d, aveVar);
        }
        upb j = y33Var.j();
        String g = y33Var.g();
        boolean equals = TextUtils.equals(g, "USD");
        String str2 = (j == null || TextUtils.isEmpty(j.symbol)) ? equals ? "$" : g : j.symbol;
        boolean z4 = z && (j == null ? equals : j.symbolLeft);
        boolean z5 = j != null && j.spaceBetween;
        boolean z6 = (this.x == z && this.y == z4 && (!z4 || TextUtils.equals(textView.getText(), str2))) ? false : true;
        if (z4) {
            textView.setText(str2);
            upbVar = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str2));
            textView.requestLayout();
        } else {
            upbVar = j;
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
            g = md6.M0(2131749175, null);
        } else if (!z4) {
            g = str2;
        }
        ekVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ekVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? pm.M(4.0f) : 0;
        ekVar.setLayoutParams(layoutParams);
        if (!z || upbVar == null) {
            upbVar2 = upbVar;
            str = ",";
        } else {
            upbVar2 = upbVar;
            str = upbVar2.thousandsSeparator;
            if (str == null) {
                str = "";
            }
        }
        String str3 = (!z || upbVar2 == null || TextUtils.isEmpty(upbVar2.decimalSeparator)) ? "." : upbVar2.decimalSeparator;
        if (TextUtils.equals(this.T, str) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str;
        this.U = str3;
        f(w2gVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        x0g x0gVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - x0gVar.getLeft()) - (x0gVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(dja.e(x0gVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - x0gVar.getTop(), f3) - (pm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ek ekVar = this.h;
        int visibility = ekVar.getVisibility();
        w2g w2gVar = this.c;
        float B = (1.0f - f2) * sr2.B(w2gVar.getLeft(), visibility == 8 ? w2gVar.getRight() : ekVar.getRight(), 2.0f, width);
        w2gVar.setTranslationX(B);
        ekVar.setTranslationX(B);
        w2gVar.setAlpha(f2);
        ekVar.setAlpha(f2);
        x0gVar.setEnabled(z && !this.x);
        x0gVar.setIntroProgress(f);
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
        w2g w2gVar;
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
        z2g z2gVar = (arrayList4.isEmpty() && this.O.isEmpty() && obj.startsWith("0")) ? new z2g(this, 0.0f) : null;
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
            x2g x2gVar = (x2g) obj2;
            int i8 = length2;
            arrayList5.add(x2gVar.h.c());
            arrayList8.add(Integer.valueOf(x2gVar.a()));
            f2 += x2gVar.a();
            z2g z2gVar2 = x2gVar.n;
            if (z2gVar2 != null) {
                arrayList6.add(z2gVar2.c());
                arrayList7.add(x2gVar.b);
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
        Object[] objArr = (x2g[]) editable.getSpans(0, editable.length(), x2g.class);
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
        z2g z2gVar3 = z2gVar;
        if (this.T.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.N = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        w2g w2gVar2 = this.c;
        if (isAttachedToWindow) {
            w2gVar = w2gVar2;
            i = max;
            if (w2gVar.getSelectionStart() == w2gVar.getSelectionEnd()) {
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
                    x2g x2gVar2 = new x2g(this, valueOf, z6, z3);
                    float measureText = z6 ? w2gVar.getPaint().measureText(this.T) : 0.0f;
                    TextPaint paint = w2gVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (x2gVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(x2gVar2.b) + paint.measureText(x2gVar2.a);
                    paint.setTextSize(textSize);
                    x2gVar2.f = (int) Math.ceil(measureText2);
                    x2gVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && z2gVar3 != null) {
                        x2gVar2.e = x2gVar2.f;
                    }
                    if (this.J && i2 == 0 && this.O.isEmpty() && arrayList4.isEmpty()) {
                        x2gVar2.e = (int) Math.ceil(w2gVar.getPaint().measureText("0"));
                    }
                    i11 += x2gVar2.e;
                    x2gVar2.h = new z2g(this, z5 ? (z2g) arrayList5.get(i13) : i2 == 0 ? z2gVar3 : null, this.N + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        x2gVar2.n = new z2g(this, size2 >= 0 ? (z2g) arrayList6.get(size2) : null, this.N, false);
                        i12 = i15;
                    }
                    arrayList3.add(x2gVar2);
                    this.N += x2gVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(x2gVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    x2g x2gVar3 = (x2g) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    x2gVar3.e = Math.max(0, Math.round(f) - i11) + x2gVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((x2g) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            x2g x2gVar4 = (x2g) arrayList4.get(i17);
                            y2g y2gVar = new y2g(this, x2gVar4.a, x2gVar4.c, (z2g) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(y2gVar);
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
                            arrayList14.add(new y2g(this, (String) arrayList.get(i18), false, (z2g) arrayList6.get(i18)));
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
                    this.L.addUpdateListener(new i1g(this, (byte) 4));
                    this.L.start();
                }
                c();
            }
        } else {
            w2gVar = w2gVar2;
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

    public x0g getDiamondView() {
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
        w2g w2gVar = this.c;
        int baseline = w2gVar.getBaseline() + w2gVar.getTop();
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

    @Override // xue
    public final void updateColors() {
        ek ekVar;
        w2g w2gVar = this.c;
        if (w2gVar != null) {
            try {
                int u0 = eve.u0(this.a, this.I);
                w2gVar.setCursorColor(u0);
                w2gVar.setHandlesColor(u0);
                if (!this.J || (ekVar = this.h) == null) {
                    return;
                }
                ekVar.c.v(u0, false);
                ekVar.invalidate();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
