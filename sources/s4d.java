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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class s4d extends FrameLayout implements vxb {
    public static final f73 T = f73.h;
    public int E;
    public final yxb F;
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
    public final o4d c;
    public final o2d d;
    public final FrameLayout e;
    public final TextView f;
    public final mj h;
    public ValueAnimator n;
    public mza r;
    public mza s;
    public boolean w;
    public boolean x;
    public boolean y;

    public s4d(int i, yxb yxbVar, Context context) {
        super(context);
        int i2 = cyb.xi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = yxbVar;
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
        addView(linearLayout, h3f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(bm.M(1.0f));
        linearLayout.addView(frameLayout, h3f.r(59, 60, 16));
        this.E = bm.M(59.0f);
        o2d o2dVar = new o2d(60, context, true);
        this.d = o2dVar;
        o2dVar.g();
        frameLayout.addView(o2dVar, h3f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = cyb.t6;
        ezb.X(textView, i3, yxbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(bm.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, h3f.e(-2, 60, 19));
        o4d o4dVar = new o4d(this, context);
        this.c = o4dVar;
        ezb.X(o4dVar, cyb.A6, yxbVar);
        ezb.D(o4dVar, i3, yxbVar);
        o4dVar.setHint("0");
        o4dVar.setTextSize(1, 44.0f);
        o4dVar.setTypeface(bm.q1("fonts/gram.ttf"));
        o4dVar.setIncludeFontPadding(false);
        o4dVar.setSingleLine(true);
        o4dVar.setGravity(21);
        o4dVar.setBackground(null);
        o4dVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        o4dVar.setMinWidth(bm.M(24.0f));
        o4dVar.setHorizontallyScrolling(true);
        o4dVar.setCursorWidth(3.0f);
        o4dVar.setCursorSize(bm.M(48.0f));
        cyb.u0(i2, yxbVar);
        ezb.l(o4dVar, 30, i2, yxbVar);
        ezb.l(o4dVar, 36, i2, yxbVar);
        azb K = ezb.K(0.3f, i2);
        ezb.n(o4dVar, 3, K.a, -1, 2, K.d, yxbVar);
        o4dVar.setAllowDrawCursor(true);
        o4dVar.setInputType(8194);
        o4dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        o4dVar.setImeOptions(33554438);
        linearLayout.addView(o4dVar, h3f.r(-2, 60, 16));
        mj mjVar = new mj(context, false, true, false, true, true);
        this.h = mjVar;
        mjVar.c.m(0.35f, 420L, 3.5f, f73.h);
        mjVar.setScaleProperty(0.2f);
        mjVar.setAllowCancel(true);
        mjVar.getDrawable().c0 = new z2d(mjVar, (byte) 3);
        mjVar.setTextColor(cyb.u0(this.a, yxbVar));
        mjVar.setTextSize(bm.M(28.0f));
        mjVar.setTypeface(bm.q1("fonts/gram.ttf"));
        mjVar.setGravity(3);
        mjVar.getDrawable().T = false;
        mjVar.c(hi6.M0(2131749254, null), false, true);
        linearLayout.addView(mjVar, h3f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new l2d(this, (byte) 2));
        o4dVar.addTextChangedListener(new z12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        mza mzaVar = this.r;
        if (mzaVar != null) {
            mzaVar.d();
        }
        mza mzaVar2 = this.s;
        if (mzaVar2 != null) {
            mzaVar2.d();
        }
        TextView textView = this.f;
        o2d o2dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            o2dVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            o2dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            o2dVar.setEnabled(!this.x);
            o2dVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = o2dVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            o2dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        o2dVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (o2dVar.getAlpha() < 0.01f) {
            o2dVar.setConversionWobble(f3);
        }
        mza mzaVar3 = new mza(new uo4(o2dVar.getConversionWobble()));
        nza nzaVar = new nza(0.0f);
        nzaVar.a(0.3f);
        nzaVar.b(180.0f);
        mzaVar3.m = nzaVar;
        mzaVar3.f(0.1f);
        mzaVar3.a = (-f3) * 10.0f;
        mzaVar3.b(new p20(this, (byte) 21));
        mzaVar3.h();
        this.s = mzaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        mza mzaVar4 = new mza(textView, mza.s);
        nza nzaVar2 = new nza(0.0f);
        nzaVar2.a(0.3f);
        nzaVar2.b(180.0f);
        mzaVar4.m = nzaVar2;
        mzaVar4.a = (-f4) * 10.0f;
        mzaVar4.h();
        this.r = mzaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new d77(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new zwc(this, (byte) 9));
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
        o4d o4dVar = this.c;
        Editable text = o4dVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(o4dVar.getHint(), charSequence)) {
                o4dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            p4d p4dVar = (p4d) arrayList.get(i);
            p4dVar.d = f;
            f += p4dVar.a();
            if (text.getSpanStart(p4dVar) >= 0) {
                text.setSpan(p4dVar, text.getSpanStart(p4dVar), text.getSpanEnd(p4dVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            o4dVar.setMinWidth((!z || text.length() <= 0) ? bm.M(24.0f) : bm.M(3.0f) + o4dVar.getPaddingRight() + o4dVar.getPaddingLeft());
        } else {
            float measureText = o4dVar.getPaint().measureText("0");
            int M = bm.M(24.0f);
            float f2 = this.N;
            o4dVar.setMinWidth(Math.max(M, o4dVar.getPaddingRight() + o4dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        o4dVar.requestLayout();
        o4dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        n73 n73Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        o4d o4dVar = this.c;
        mj mjVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? cyb.Ul : cyb.xi;
            this.a = i2;
            yxb yxbVar = this.F;
            int u0 = cyb.u0(i2, yxbVar);
            ezb.X(textView, z ? cyb.Ul : cyb.xi, yxbVar);
            mjVar.c.v(u0, z2);
            mjVar.invalidate();
            ezb.v(o4dVar, this.a, yxbVar);
            ezb.l(o4dVar, 36, this.a, yxbVar);
            azb K = ezb.K(0.3f, z ? cyb.Ul : cyb.xi);
            ezb.n(o4dVar, 3, K.a, -1, 2, K.d, yxbVar);
        }
        TL_wallet.currencyRate j = n73Var.j();
        String g = n73Var.g();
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
            i = bm.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? bm.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = hi6.M0(2131749254, null);
        } else if (!z4) {
            g = str2;
        }
        mjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mjVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? bm.M(4.0f) : 0;
        mjVar.setLayoutParams(layoutParams);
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
        f(o4dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        o2d o2dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - o2dVar.getLeft()) - (o2dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(ps9.e(o2dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - o2dVar.getTop(), f3) - (bm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mj mjVar = this.h;
        int visibility = mjVar.getVisibility();
        o4d o4dVar = this.c;
        float A = (1.0f - f2) * zu2.A(o4dVar.getLeft(), visibility == 8 ? o4dVar.getRight() : mjVar.getRight(), 2.0f, width);
        o4dVar.setTranslationX(A);
        mjVar.setTranslationX(A);
        o4dVar.setAlpha(f2);
        mjVar.setAlpha(f2);
        o2dVar.setEnabled(z && !this.x);
        o2dVar.setIntroProgress(f);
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
        byte b;
        float f;
        int max;
        o4d o4dVar;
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
        while (true) {
            b = 1;
            if (i5 >= Math.min(obj.length(), this.L.length()) - i4) {
                break;
            }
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
        r4d r4dVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new r4d(this, 0.0f) : null;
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
            p4d p4dVar = (p4d) obj2;
            int i8 = length2;
            arrayList5.add(p4dVar.h.c());
            arrayList8.add(Integer.valueOf(p4dVar.a()));
            f2 += p4dVar.a();
            r4d r4dVar2 = p4dVar.n;
            if (r4dVar2 != null) {
                arrayList6.add(r4dVar2.c());
                arrayList7.add(p4dVar.b);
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
        Object[] objArr = (p4d[]) editable.getSpans(0, editable.length(), p4d.class);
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
        r4d r4dVar3 = r4dVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        o4d o4dVar2 = this.c;
        if (isAttachedToWindow) {
            o4dVar = o4dVar2;
            i = max;
            if (o4dVar.getSelectionStart() == o4dVar.getSelectionEnd()) {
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
                    p4d p4dVar2 = new p4d(this, valueOf, z6, z3);
                    float measureText = z6 ? o4dVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = o4dVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (p4dVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(p4dVar2.b) + paint.measureText(p4dVar2.a);
                    paint.setTextSize(textSize);
                    p4dVar2.f = (int) Math.ceil(measureText2);
                    p4dVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && r4dVar3 != null) {
                        p4dVar2.e = p4dVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        p4dVar2.e = (int) Math.ceil(o4dVar.getPaint().measureText("0"));
                    }
                    i11 += p4dVar2.e;
                    p4dVar2.h = new r4d(this, z5 ? (r4d) arrayList5.get(i13) : i2 == 0 ? r4dVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        p4dVar2.n = new r4d(this, size2 >= 0 ? (r4d) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(p4dVar2);
                    this.K += p4dVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(p4dVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    p4d p4dVar3 = (p4d) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    p4dVar3.e = Math.max(0, Math.round(f) - i11) + p4dVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((p4d) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            p4d p4dVar4 = (p4d) arrayList4.get(i17);
                            q4d q4dVar = new q4d(this, p4dVar4.a, p4dVar4.c, (r4d) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(q4dVar);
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
                            arrayList14.add(new q4d(this, (String) arrayList.get(i18), false, (r4d) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new f4d(this, b));
                    this.I.start();
                }
                c();
            }
        } else {
            o4dVar = o4dVar2;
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

    public o2d getDiamondView() {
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
        o4d o4dVar = this.c;
        int baseline = o4dVar.getBaseline() + o4dVar.getTop();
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

    @Override // vxb
    public final void updateColors() {
        mj mjVar;
        o4d o4dVar = this.c;
        if (o4dVar != null) {
            try {
                int u0 = cyb.u0(this.a, this.F);
                o4dVar.setCursorColor(u0);
                o4dVar.setHandlesColor(u0);
                if (!this.G || (mjVar = this.h) == null) {
                    return;
                }
                mjVar.c.v(u0, false);
                mjVar.invalidate();
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
