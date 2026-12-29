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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ne4 extends ViewGroup implements ax7 {
    public static View S;
    public static final int T = nm.M(20.0f);
    public int H;
    public int I;
    public float J;
    public int K;
    public float L;
    public ValueAnimator M;
    public ValueAnimator N;
    public le4 O;
    public String P;
    public String Q;
    public boolean R;
    public final ule a;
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

    public ne4(int i, ule uleVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.J = 1.0f;
        this.K = -1;
        this.L = 1.0f;
        this.a = uleVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(nm.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        ane.X(textView, yle.A6, uleVar);
        addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Type inference failed for: r10v11, types: [an] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [an] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, ne4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(le4 le4Var) {
        float f;
        String str;
        kz3 kz3Var;
        ?? r11;
        kz3 kz3Var2;
        boolean z = le4Var.d;
        ArrayList arrayList = le4Var.l;
        this.R = z;
        int i = z ? 8 : 0;
        TextView textView = this.c;
        textView.setVisibility(i);
        textView.setText(le4Var.c);
        setSubtitle(null);
        if (!TextUtils.equals(this.Q, le4Var.g)) {
            this.Q = le4Var.g;
            ju7 ju7Var = le4Var.e;
            setArt(ju7Var != null ? (View) ju7Var.a(getContext()) : null);
        }
        setClose(le4Var.h);
        b();
        ArrayList arrayList2 = le4Var.i;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            je4 je4Var = (je4) obj;
            long j = je4Var.d;
            String str2 = je4Var.a;
            CharSequence charSequence = je4Var.b;
            String str3 = je4Var.c;
            if (j != 0) {
                ?? anVar = new an(nm.M(19.0f), null);
                anVar.y = Integer.valueOf(this.b);
                f = 19.0f;
                str = str2;
                anVar.j(je4Var.d, false);
                kz3Var = anVar;
            } else {
                f = 19.0f;
                str = str2;
                if (str3 != null) {
                    kz3 g = oz3.g(str3);
                    kz3 kz3Var3 = g;
                    if (g == null) {
                        kz3Var3 = oz3.g(str3.replace("️", ""));
                    }
                    r11 = 0;
                    kz3Var2 = kz3Var3;
                    if (kz3Var2 == null && str3 != null) {
                        charSequence = str3 + " " + ((Object) charSequence);
                    }
                    CharSequence m = oz3.m(charSequence, null, false, null, 0);
                    ie4 ie4Var = new ie4(this, getContext());
                    ie4Var.setTextSize(13.0f);
                    ie4Var.setTypeface(nm.o());
                    ie4Var.setIncludeFontPadding(false);
                    ie4Var.setGravity(17);
                    ie4Var.setText(m);
                    ie4Var.setPadding(nm.M(kz3Var2 == null ? 8.0f : 11.0f), 0, nm.M(11.0f), 0);
                    if (kz3Var2 != null) {
                        kz3Var2.setBounds(0, 0, nm.M(f), nm.M(f));
                        ie4Var.setCompoundDrawablesRelative(kz3Var2, null, null, null);
                        ie4Var.setCompoundDrawablePadding(nm.M(5.0f));
                    }
                    u0i.a(ie4Var);
                    ie4Var.setContentDescription(m);
                    this.d.add(ie4Var);
                    addView(ie4Var);
                    ie4Var.setTag(str);
                    if (r11 == 0) {
                        ie4Var.a = r11;
                        r11.l(ie4Var);
                        if (ie4Var.isAttachedToWindow()) {
                            r11.a();
                        }
                    }
                    ie4Var.a(le4Var.j.contains(str), false);
                    ie4Var.setOnClickListener(new vh3(this, je4Var, (byte) 12));
                } else {
                    kz3Var = null;
                }
            }
            r11 = kz3Var;
            kz3Var2 = kz3Var;
            if (kz3Var2 == null) {
                charSequence = str3 + " " + ((Object) charSequence);
            }
            CharSequence m2 = oz3.m(charSequence, null, false, null, 0);
            ie4 ie4Var2 = new ie4(this, getContext());
            ie4Var2.setTextSize(13.0f);
            ie4Var2.setTypeface(nm.o());
            ie4Var2.setIncludeFontPadding(false);
            ie4Var2.setGravity(17);
            ie4Var2.setText(m2);
            ie4Var2.setPadding(nm.M(kz3Var2 == null ? 8.0f : 11.0f), 0, nm.M(11.0f), 0);
            if (kz3Var2 != null) {
            }
            u0i.a(ie4Var2);
            ie4Var2.setContentDescription(m2);
            this.d.add(ie4Var2);
            addView(ie4Var2);
            ie4Var2.setTag(str);
            if (r11 == 0) {
            }
            ie4Var2.a(le4Var.j.contains(str), false);
            ie4Var2.setOnClickListener(new vh3(this, je4Var, (byte) 12));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            he4 he4Var = (he4) arrayList.get(i3);
            String str4 = he4Var.a;
            me4 me4Var = new me4(this, getContext(), he4Var.b);
            me4Var.setText(str4);
            me4Var.setContentDescription(str4);
            this.e.add(me4Var);
            addView(me4Var);
            me4Var.setEnabled(true);
            me4Var.setOnClickListener(new v0(this, i3, (byte) 8));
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
            removeView((ie4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((me4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((ie4) obj).invalidate();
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
        ex7.e().b(this, ex7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ex7.e().n(this, ex7.r4);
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
        canvas.drawLine(nm.M(14.0f), getHeight() - 1, getWidth() - nm.M(14.0f), getHeight() - 1, yle.h0);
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
            this.n.layout((width - nm.M(8.0f)) - nm.M(36.0f), nm.M(4.0f), width - nm.M(8.0f), nm.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M = nm.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 40.0f);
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
        int M2 = width - (z2 ? nm.M(14.0f) + i9 : nm.M(28.0f));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i10 = this.y;
        for (int i11 = 0; i11 < size; i11 = i5) {
            i5 = i11;
            int i12 = 0;
            while (i5 < size) {
                int measuredWidth2 = ((ie4) arrayList.get(i5)).getMeasuredWidth();
                if (i12 != 0) {
                    measuredWidth2 = y69.v(5.0f, i12, measuredWidth2);
                }
                if (i12 > 0 && measuredWidth2 > M2) {
                    break;
                }
                i5++;
                i12 = measuredWidth2;
            }
            int i13 = this.R ? fj6.a0 ? (width - i9) - i12 : i9 : (width - i12) / 2;
            int i14 = i11;
            while (i14 < i5) {
                View view3 = (View) arrayList.get(fj6.a0 ? ((i11 + i5) - 1) - i14 : i14);
                float f2 = f;
                view3.layout(i13, i10, view3.getMeasuredWidth() + i13, nm.M(f2) + i10);
                i13 = y69.v(5.0f, view3.getMeasuredWidth(), i13);
                i14++;
                f = f2;
            }
            i10 += nm.M(34.0f);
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
            i15 += ((me4) obj).getMeasuredWidth() + (i15 > 0 ? nm.M(8.0f) : 0);
        }
        int i17 = (width - i15) / 2;
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            View view4 = (View) arrayList2.get(fj6.a0 ? (arrayList2.size() - 1) - i18 : i18);
            view4.layout(i17, this.H, view4.getMeasuredWidth() + i17, view4.getMeasuredHeight() + this.H);
            i17 = y69.v(8.0f, view4.getMeasuredWidth(), i17);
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
        int M2 = size - (this.R ? nm.M(14.0f) + T : nm.M(28.0f));
        ImageView imageView = this.n;
        boolean z = true;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int M3 = size - (nm.M(z2 ? 40.0f : 14.0f) << 1);
        int M4 = nm.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i3 = layoutParams.width) <= 0) {
                i3 = M2;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            if (layoutParams == null || (M = layoutParams.height) <= 0) {
                M = nm.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
            int M5 = nm.M(15.0f);
            this.r = M5;
            M4 = nm.M(13.0f) + this.h.getMeasuredHeight() + M5;
        }
        if (z2) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        this.s = M4;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        int v = y69.v(5.0f, measuredHeight, M4);
        if (this.R) {
            this.w = 0;
            v = nm.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), 0);
            int M6 = v - nm.M(1.0f);
            this.x = M6;
            v = nm.M(9.0f) + this.f.getMeasuredHeight() + M6;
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
            ie4 ie4Var = (ie4) obj;
            ie4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(f3), TLObject.FLAG_30));
            if (i4 > 0 && ie4Var.getMeasuredWidth() + i4 > M2) {
                v = nm.M(34.0f) + v;
                i4 = 0;
            }
            i4 = y69.v(5.0f, ie4Var.getMeasuredWidth(), i4);
            f2 = f3;
        }
        float f4 = f2;
        if (!arrayList.isEmpty()) {
            v += nm.M(f4);
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            f = 8.0f;
        } else {
            int M7 = (!arrayList.isEmpty() ? nm.M(12.0f) : nm.M(2.0f)) + v;
            this.H = M7;
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                boolean z3 = z;
                me4 me4Var = (me4) obj2;
                me4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30));
                i6 += me4Var.getMeasuredWidth() + (i6 > 0 ? nm.M(8.0f) : 0);
                z = z3;
            }
            f = 8.0f;
            int size4 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                i8 = Math.max(i8, ((me4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i8, (M2 - ((arrayList2.size() - 1) * nm.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                ((me4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30));
            }
            v = nm.M(30.0f) + M7;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.R)) {
            v -= nm.M(this.h != null ? f : 5.0f);
        }
        int M8 = nm.M(this.R ? 14.0f : 13.0f) + v;
        this.I = M8;
        if (this.K >= 0) {
            M8 = Math.round(nm.Y1(this.L, r3, M8));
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
            this.n.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
            ane.s(this.n, yle.s6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(qle.c(null, qle.b(yle.v0(null, qle.a, false))));
            this.n.setContentDescription(fj6.M0(2131751964, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new ko3(runnable, (byte) 2));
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
            this.f.setLineSpacing(nm.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            ane.X(this.f, yle.s6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
