// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ei4 extends ViewGroup implements m28 {
    public static View S;
    public static final int T = an.M(20.0f);
    public int H;
    public int I;
    public float J;
    public int K;
    public float L;
    public ValueAnimator M;
    public ValueAnimator N;
    public ci4 O;
    public String P;
    public String Q;
    public boolean R;
    public final bqd a;
    public final int b;
    public final TextView c;
    public final ArrayList d;
    public final ArrayList e;
    public TextView f;
    public View h;
    public ImageView n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ei4(int i, bqd bqdVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.J = 1.0f;
        this.K = -1;
        this.L = 1.0f;
        this.a = bqdVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(an.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        hrd.X(textView, fqd.A6, bqdVar);
        addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Type inference failed for: r10v11, types: [nn] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [nn] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, ei4, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ci4 ci4Var) {
        float f;
        String str;
        k24 k24Var;
        ?? r11;
        k24 k24Var2;
        boolean z = ci4Var.d;
        ArrayList arrayList = ci4Var.l;
        this.R = z;
        int i = z ? 8 : 0;
        TextView textView = this.c;
        textView.setVisibility(i);
        textView.setText(ci4Var.c);
        setSubtitle(null);
        if (!TextUtils.equals(this.Q, ci4Var.g)) {
            this.Q = ci4Var.g;
            wz7 wz7Var = ci4Var.e;
            setArt(wz7Var != null ? (View) wz7Var.a(getContext()) : null);
        }
        setClose(ci4Var.h);
        b();
        ArrayList arrayList2 = ci4Var.i;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ai4 ai4Var = (ai4) obj;
            long j = ai4Var.d;
            String str2 = ai4Var.a;
            CharSequence charSequence = ai4Var.b;
            String str3 = ai4Var.c;
            if (j != 0) {
                ?? nnVar = new nn(an.M(19.0f), null);
                nnVar.y = Integer.valueOf(this.b);
                f = 19.0f;
                str = str2;
                nnVar.j(ai4Var.d, false);
                k24Var = nnVar;
            } else {
                f = 19.0f;
                str = str2;
                if (str3 != null) {
                    k24 g = o24.g(str3);
                    k24 k24Var3 = g;
                    if (g == null) {
                        k24Var3 = o24.g(str3.replace("️", ""));
                    }
                    r11 = 0;
                    k24Var2 = k24Var3;
                    if (k24Var2 == null && str3 != null) {
                        charSequence = str3 + " " + ((Object) charSequence);
                    }
                    CharSequence m = o24.m(charSequence, null, false, null, 0);
                    zh4 zh4Var = new zh4(this, getContext());
                    zh4Var.setTextSize(13.0f);
                    zh4Var.setTypeface(an.o());
                    zh4Var.setIncludeFontPadding(false);
                    zh4Var.setGravity(17);
                    zh4Var.setText(m);
                    zh4Var.setPadding(an.M(k24Var2 == null ? 8.0f : 11.0f), 0, an.M(11.0f), 0);
                    if (k24Var2 != null) {
                        k24Var2.setBounds(0, 0, an.M(f), an.M(f));
                        zh4Var.setCompoundDrawablesRelative(k24Var2, null, null, null);
                        zh4Var.setCompoundDrawablePadding(an.M(5.0f));
                    }
                    y4h.a(zh4Var);
                    zh4Var.setContentDescription(m);
                    this.d.add(zh4Var);
                    addView(zh4Var);
                    zh4Var.setTag(str);
                    if (r11 == 0) {
                        zh4Var.a = r11;
                        r11.l(zh4Var);
                        if (zh4Var.isAttachedToWindow()) {
                            r11.a();
                        }
                    }
                    zh4Var.a(ci4Var.j.contains(str), false);
                    zh4Var.setOnClickListener(new pk3(this, ai4Var, (byte) 12));
                } else {
                    k24Var = null;
                }
            }
            r11 = k24Var;
            k24Var2 = k24Var;
            if (k24Var2 == null) {
                charSequence = str3 + " " + ((Object) charSequence);
            }
            CharSequence m2 = o24.m(charSequence, null, false, null, 0);
            zh4 zh4Var2 = new zh4(this, getContext());
            zh4Var2.setTextSize(13.0f);
            zh4Var2.setTypeface(an.o());
            zh4Var2.setIncludeFontPadding(false);
            zh4Var2.setGravity(17);
            zh4Var2.setText(m2);
            zh4Var2.setPadding(an.M(k24Var2 == null ? 8.0f : 11.0f), 0, an.M(11.0f), 0);
            if (k24Var2 != null) {
            }
            y4h.a(zh4Var2);
            zh4Var2.setContentDescription(m2);
            this.d.add(zh4Var2);
            addView(zh4Var2);
            zh4Var2.setTag(str);
            if (r11 == 0) {
            }
            zh4Var2.a(ci4Var.j.contains(str), false);
            zh4Var2.setOnClickListener(new pk3(this, ai4Var, (byte) 12));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            yh4 yh4Var = (yh4) arrayList.get(i3);
            String str4 = yh4Var.a;
            di4 di4Var = new di4(this, getContext(), yh4Var.b);
            di4Var.setText(str4);
            di4Var.setContentDescription(str4);
            this.e.add(di4Var);
            addView(di4Var);
            di4Var.setEnabled(true);
            di4Var.setOnClickListener(new v0(this, i3, (byte) 8));
        }
        requestLayout();
    }

    public final void b() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            removeView((zh4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((di4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((zh4) obj).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.J < 1.0f || this.K >= 0;
        if (z) {
            canvas.save();
            canvas.clipRect(0, 0, getWidth(), getHeight() - 1);
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        q28.e().n(this, q28.r4);
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.R) {
            return;
        }
        canvas.drawLine(an.M(14.0f), getHeight() - 1, getWidth() - an.M(14.0f), getHeight() - 1, fqd.h0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int width = getWidth();
        View view = this.h;
        if (view != null) {
            int measuredWidth = (width - view.getMeasuredWidth()) / 2;
            View view2 = this.h;
            view2.layout(measuredWidth, this.r, view2.getMeasuredWidth() + measuredWidth, this.h.getMeasuredHeight() + this.r);
        }
        ImageView imageView = this.n;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.n.layout((width - an.M(8.0f)) - an.M(36.0f), an.M(4.0f), width - an.M(8.0f), an.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M = an.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 40.0f);
        int i6 = this.s;
        int i7 = width - M;
        this.c.layout(M, i6, i7, this.w + i6);
        TextView textView = this.f;
        if (textView != null && textView.getVisibility() == 0) {
            TextView textView2 = this.f;
            int i8 = this.x;
            textView2.layout(M, i8, i7, textView2.getMeasuredHeight() + i8);
        }
        boolean z2 = this.R;
        float f = 28.0f;
        int i9 = T;
        int M2 = width - (z2 ? an.M(14.0f) + i9 : an.M(28.0f));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i10 = this.y;
        for (int i11 = 0; i11 < size; i11 = i5) {
            i5 = i11;
            int i12 = 0;
            while (i5 < size) {
                int measuredWidth2 = ((zh4) arrayList.get(i5)).getMeasuredWidth();
                if (i12 != 0) {
                    measuredWidth2 = dd9.v(5.0f, i12, measuredWidth2);
                }
                if (i12 > 0 && measuredWidth2 > M2) {
                    break;
                }
                i5++;
                i12 = measuredWidth2;
            }
            int i13 = this.R ? oo6.a0 ? (width - i9) - i12 : i9 : (width - i12) / 2;
            int i14 = i11;
            while (i14 < i5) {
                View view3 = (View) arrayList.get(oo6.a0 ? ((i11 + i5) - 1) - i14 : i14);
                float f2 = f;
                view3.layout(i13, i10, view3.getMeasuredWidth() + i13, an.M(f2) + i10);
                i13 = dd9.v(5.0f, view3.getMeasuredWidth(), i13);
                i14++;
                f = f2;
            }
            i10 += an.M(34.0f);
            f = f;
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size2 = arrayList2.size();
        int i15 = 0;
        int i16 = 0;
        while (i16 < size2) {
            Object obj = arrayList2.get(i16);
            i16++;
            i15 += ((di4) obj).getMeasuredWidth() + (i15 > 0 ? an.M(8.0f) : 0);
        }
        int i17 = (width - i15) / 2;
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            View view4 = (View) arrayList2.get(oo6.a0 ? (arrayList2.size() - 1) - i18 : i18);
            view4.layout(i17, this.H, view4.getMeasuredWidth() + i17, view4.getMeasuredHeight() + this.H);
            i17 = dd9.v(8.0f, view4.getMeasuredWidth(), i17);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        TextView textView;
        int i3;
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f2 = 28.0f;
        int M2 = size - (this.R ? an.M(14.0f) + T : an.M(28.0f));
        ImageView imageView = this.n;
        boolean z = true;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int M3 = size - (an.M(z2 ? 40.0f : 14.0f) << 1);
        int M4 = an.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i3 = layoutParams.width) <= 0) {
                i3 = M2;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            if (layoutParams == null || (M = layoutParams.height) <= 0) {
                M = an.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
            int M5 = an.M(15.0f);
            this.r = M5;
            M4 = an.M(13.0f) + this.h.getMeasuredHeight() + M5;
        }
        if (z2) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        }
        this.s = M4;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        int v = dd9.v(5.0f, measuredHeight, M4);
        if (this.R) {
            this.w = 0;
            v = an.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), 0);
            int M6 = v - an.M(1.0f);
            this.x = M6;
            v = an.M(9.0f) + this.f.getMeasuredHeight() + M6;
        }
        this.y = v;
        ArrayList arrayList = this.d;
        int size2 = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            float f3 = f2;
            zh4 zh4Var = (zh4) obj;
            zh4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(f3), TLObject.FLAG_30));
            if (i4 > 0 && zh4Var.getMeasuredWidth() + i4 > M2) {
                v = an.M(34.0f) + v;
                i4 = 0;
            }
            i4 = dd9.v(5.0f, zh4Var.getMeasuredWidth(), i4);
            f2 = f3;
        }
        float f4 = f2;
        if (!arrayList.isEmpty()) {
            v += an.M(f4);
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            f = 8.0f;
        } else {
            int M7 = (!arrayList.isEmpty() ? an.M(12.0f) : an.M(2.0f)) + v;
            this.H = M7;
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                boolean z3 = z;
                di4 di4Var = (di4) obj2;
                di4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
                i6 += di4Var.getMeasuredWidth() + (i6 > 0 ? an.M(8.0f) : 0);
                z = z3;
            }
            f = 8.0f;
            int size4 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                i8 = Math.max(i8, ((di4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i8, (M2 - ((arrayList2.size() - 1) * an.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                ((di4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
            }
            v = an.M(30.0f) + M7;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.R)) {
            v -= an.M(this.h != null ? f : 5.0f);
        }
        int M8 = an.M(this.R ? 14.0f : 13.0f) + v;
        this.I = M8;
        if (this.K >= 0) {
            M8 = Math.round(an.Y1(this.L, r3, M8));
        }
        setMeasuredDimension(size, Math.round(M8 * this.J));
    }

    public void setArt(View view) {
        View view2 = this.h;
        if (view2 != view) {
            if (view2 != null) {
                removeView(view2);
            }
            this.h = view;
            if (view != null) {
                addView(view);
            }
        }
    }

    public void setClose(Runnable runnable) {
        ImageView imageView = this.n;
        if (runnable == null) {
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.n = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.n.setImageResource(R.drawable.msg_close);
            this.n.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
            hrd.s(this.n, fqd.s6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(xpd.c(null, xpd.b(fqd.v0(null, xpd.a, false))));
            this.n.setContentDescription(oo6.M0(2131751964, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new ir3(runnable, (byte) 2));
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f;
        if (isEmpty) {
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            this.f = textView2;
            textView2.setTextSize(13.0f);
            this.f.setGravity(1);
            this.f.setLineSpacing(an.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            hrd.X(this.f, fqd.s6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
