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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fvf extends FrameLayout implements rle {
    public static final i63 W = i63.h;
    public int H;
    public final ule I;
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
    public final bvf c;
    public final btf d;
    public final FrameLayout e;
    public final TextView f;
    public final ck h;
    public ValueAnimator n;
    public sza r;
    public sza s;
    public boolean w;
    public boolean x;
    public boolean y;

    public fvf(int i, ule uleVar, Context context) {
        super(context);
        int i2 = yle.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = uleVar;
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
        addView(linearLayout, euh.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(nm.M(1.0f));
        linearLayout.addView(frameLayout, euh.r(59, 60, 16));
        this.H = nm.M(59.0f);
        btf btfVar = new btf(60, context, true);
        this.d = btfVar;
        btfVar.g();
        frameLayout.addView(btfVar, euh.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = yle.t6;
        ane.X(textView, i3, uleVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(nm.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, euh.e(-2, 60, 19));
        bvf bvfVar = new bvf(this, context);
        this.c = bvfVar;
        ane.X(bvfVar, yle.A6, uleVar);
        ane.D(bvfVar, i3, uleVar);
        bvfVar.setHint("0");
        bvfVar.setTextSize(1, 44.0f);
        bvfVar.setTypeface(nm.r1("fonts/gram.ttf"));
        bvfVar.setIncludeFontPadding(false);
        bvfVar.setSingleLine(true);
        bvfVar.setGravity(21);
        bvfVar.setBackground(null);
        bvfVar.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        bvfVar.setMinWidth(nm.M(24.0f));
        bvfVar.setHorizontallyScrolling(true);
        bvfVar.setCursorWidth(3.0f);
        bvfVar.setCursorSize(nm.M(48.0f));
        yle.u0(i2, uleVar);
        ane.l(bvfVar, 30, i2, uleVar);
        ane.l(bvfVar, 36, i2, uleVar);
        wme K = ane.K(0.3f, i2);
        ane.n(bvfVar, 3, K.a, -1, 2, K.d, uleVar);
        bvfVar.setAllowDrawCursor(true);
        bvfVar.setInputType(8194);
        bvfVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        bvfVar.setImeOptions(33554438);
        linearLayout.addView(bvfVar, euh.r(-2, 60, 16));
        ck ckVar = new ck(context, false, true, false, true, true);
        this.h = ckVar;
        ckVar.c.m(0.35f, 420L, 3.5f, i63.h);
        ckVar.setScaleProperty(0.2f);
        ckVar.setAllowCancel(true);
        ckVar.getDrawable().c0 = new zff(ckVar, (byte) 29);
        ckVar.setTextColor(yle.u0(this.a, uleVar));
        ckVar.setTextSize(nm.M(28.0f));
        ckVar.setTypeface(nm.r1("fonts/gram.ttf"));
        ckVar.setGravity(3);
        ckVar.getDrawable().T = false;
        ckVar.c(fj6.M0(2131749175, null), false, true);
        linearLayout.addView(ckVar, euh.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new tve(this, (byte) 9));
        bvfVar.addTextChangedListener(new x12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        sza szaVar = this.r;
        if (szaVar != null) {
            szaVar.d();
        }
        sza szaVar2 = this.s;
        if (szaVar2 != null) {
            szaVar2.d();
        }
        TextView textView = this.f;
        btf btfVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            btfVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            btfVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            btfVar.setEnabled(!this.x);
            btfVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = btfVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            btfVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        btfVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (btfVar.getAlpha() < 0.01f) {
            btfVar.setConversionWobble(f3);
        }
        sza szaVar3 = new sza(new pp4(btfVar.getConversionWobble()));
        tza tzaVar = new tza(0.0f);
        tzaVar.a(0.3f);
        tzaVar.b(180.0f);
        szaVar3.m = tzaVar;
        szaVar3.f(0.1f);
        szaVar3.a = (-f3) * 10.0f;
        szaVar3.b(new j30(this, (byte) 21));
        szaVar3.h();
        this.s = szaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        sza szaVar4 = new sza(textView, sza.s);
        tza tzaVar2 = new tza(0.0f);
        tzaVar2.a(0.3f);
        tzaVar2.b(180.0f);
        szaVar4.m = tzaVar2;
        szaVar4.a = (-f4) * 10.0f;
        szaVar4.h();
        this.r = szaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new k87(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new fkf(this, (byte) 14));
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
        bvf bvfVar = this.c;
        Editable text = bvfVar.getText();
        boolean z = this.J;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(bvfVar.getHint(), charSequence)) {
                bvfVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            cvf cvfVar = (cvf) arrayList.get(i);
            cvfVar.d = f;
            f += cvfVar.a();
            if (text.getSpanStart(cvfVar) >= 0) {
                text.setSpan(cvfVar, text.getSpanStart(cvfVar), text.getSpanEnd(cvfVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.M >= 1.0f) {
            bvfVar.setMinWidth((!z || text.length() <= 0) ? nm.M(24.0f) : nm.M(3.0f) + bvfVar.getPaddingRight() + bvfVar.getPaddingLeft());
        } else {
            float measureText = bvfVar.getPaint().measureText("0");
            int M = nm.M(24.0f);
            float f2 = this.Q;
            bvfVar.setMinWidth(Math.max(M, bvfVar.getPaddingRight() + bvfVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        }
        bvfVar.requestLayout();
        bvfVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        c0c c0cVar;
        int i;
        c0c c0cVar2;
        String str;
        q63 q63Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.J;
        bvf bvfVar = this.c;
        ck ckVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? yle.Ul : yle.xi;
            this.a = i2;
            ule uleVar = this.I;
            int u0 = yle.u0(i2, uleVar);
            ane.X(textView, z ? yle.Ul : yle.xi, uleVar);
            ckVar.c.v(u0, z2);
            ckVar.invalidate();
            ane.v(bvfVar, this.a, uleVar);
            ane.l(bvfVar, 36, this.a, uleVar);
            wme K = ane.K(0.3f, z ? yle.Ul : yle.xi);
            ane.n(bvfVar, 3, K.a, -1, 2, K.d, uleVar);
        }
        c0c j = q63Var.j();
        String g = q63Var.g();
        boolean equals = TextUtils.equals(g, "USD");
        String str2 = (j == null || TextUtils.isEmpty(j.symbol)) ? equals ? "$" : g : j.symbol;
        boolean z4 = z && (j == null ? equals : j.symbolLeft);
        boolean z5 = j != null && j.spaceBetween;
        boolean z6 = (this.x == z && this.y == z4 && (!z4 || TextUtils.equals(textView.getText(), str2))) ? false : true;
        if (z4) {
            textView.setText(str2);
            c0cVar = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str2));
            textView.requestLayout();
        } else {
            c0cVar = j;
        }
        this.x = z;
        this.y = z4;
        if (!z) {
            i = nm.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? nm.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.H = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = fj6.M0(2131749175, null);
        } else if (!z4) {
            g = str2;
        }
        ckVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ckVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? nm.M(4.0f) : 0;
        ckVar.setLayoutParams(layoutParams);
        if (!z || c0cVar == null) {
            c0cVar2 = c0cVar;
            str = ",";
        } else {
            c0cVar2 = c0cVar;
            str = c0cVar2.thousandsSeparator;
            if (str == null) {
                str = "";
            }
        }
        String str3 = (!z || c0cVar2 == null || TextUtils.isEmpty(c0cVar2.decimalSeparator)) ? "." : c0cVar2.decimalSeparator;
        if (TextUtils.equals(this.T, str) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str;
        this.U = str3;
        f(bvfVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        btf btfVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - btfVar.getLeft()) - (btfVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(y69.u(btfVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - btfVar.getTop(), f3) - (nm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ck ckVar = this.h;
        int visibility = ckVar.getVisibility();
        bvf bvfVar = this.c;
        float B = (1.0f - f2) * eu2.B(bvfVar.getLeft(), visibility == 8 ? bvfVar.getRight() : ckVar.getRight(), 2.0f, width);
        bvfVar.setTranslationX(B);
        ckVar.setTranslationX(B);
        bvfVar.setAlpha(f2);
        ckVar.setAlpha(f2);
        btfVar.setEnabled(z && !this.x);
        btfVar.setIntroProgress(f);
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
        bvf bvfVar;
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
        evf evfVar = (arrayList4.isEmpty() && this.O.isEmpty() && obj.startsWith("0")) ? new evf(this, 0.0f) : null;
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
            cvf cvfVar = (cvf) obj2;
            int i8 = length2;
            arrayList5.add(cvfVar.h.c());
            arrayList8.add(Integer.valueOf(cvfVar.a()));
            f2 += cvfVar.a();
            evf evfVar2 = cvfVar.n;
            if (evfVar2 != null) {
                arrayList6.add(evfVar2.c());
                arrayList7.add(cvfVar.b);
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
        Object[] objArr = (cvf[]) editable.getSpans(0, editable.length(), cvf.class);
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
        evf evfVar3 = evfVar;
        if (this.T.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.N = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        bvf bvfVar2 = this.c;
        if (isAttachedToWindow) {
            bvfVar = bvfVar2;
            i = max;
            if (bvfVar.getSelectionStart() == bvfVar.getSelectionEnd()) {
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
                    cvf cvfVar2 = new cvf(this, valueOf, z6, z3);
                    float measureText = z6 ? bvfVar.getPaint().measureText(this.T) : 0.0f;
                    TextPaint paint = bvfVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (cvfVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(cvfVar2.b) + paint.measureText(cvfVar2.a);
                    paint.setTextSize(textSize);
                    cvfVar2.f = (int) Math.ceil(measureText2);
                    cvfVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && evfVar3 != null) {
                        cvfVar2.e = cvfVar2.f;
                    }
                    if (this.J && i2 == 0 && this.O.isEmpty() && arrayList4.isEmpty()) {
                        cvfVar2.e = (int) Math.ceil(bvfVar.getPaint().measureText("0"));
                    }
                    i11 += cvfVar2.e;
                    cvfVar2.h = new evf(this, z5 ? (evf) arrayList5.get(i13) : i2 == 0 ? evfVar3 : null, this.N + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        cvfVar2.n = new evf(this, size2 >= 0 ? (evf) arrayList6.get(size2) : null, this.N, false);
                        i12 = i15;
                    }
                    arrayList3.add(cvfVar2);
                    this.N += cvfVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(cvfVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    cvf cvfVar3 = (cvf) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    cvfVar3.e = Math.max(0, Math.round(f) - i11) + cvfVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((cvf) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            cvf cvfVar4 = (cvf) arrayList4.get(i17);
                            dvf dvfVar = new dvf(this, cvfVar4.a, cvfVar4.c, (evf) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(dvfVar);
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
                            arrayList14.add(new dvf(this, (String) arrayList.get(i18), false, (evf) arrayList6.get(i18)));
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
                    this.L.addUpdateListener(new mtf(this, (byte) 4));
                    this.L.start();
                }
                c();
            }
        } else {
            bvfVar = bvfVar2;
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

    public vo getCurrencyView() {
        return this.h;
    }

    public btf getDiamondView() {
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
        bvf bvfVar = this.c;
        int baseline = bvfVar.getBaseline() + bvfVar.getTop();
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

    @Override // rle
    public final void updateColors() {
        ck ckVar;
        bvf bvfVar = this.c;
        if (bvfVar != null) {
            try {
                int u0 = yle.u0(this.a, this.I);
                bvfVar.setCursorColor(u0);
                bvfVar.setHandlesColor(u0);
                if (!this.J || (ckVar = this.h) == null) {
                    return;
                }
                ckVar.c.v(u0, false);
                ckVar.invalidate();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
