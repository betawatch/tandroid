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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class bd4 extends ViewGroup implements ut7 {
    public static View P;
    public static final int Q = ul.M(20.0f);
    public int E;
    public int F;
    public float G;
    public int H;
    public float I;
    public ValueAnimator J;
    public ValueAnimator K;
    public zc4 L;
    public String M;
    public String N;
    public boolean O;
    public final nvb a;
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

    public bd4(int i, nvb nvbVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.G = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.a = nvbVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(ul.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        qwb.X(textView, svb.G6, nvbVar);
        addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Type inference failed for: r10v11, types: [hm] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [hm] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, bd4, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(zc4 zc4Var) {
        float f;
        String str;
        ux3 ux3Var;
        ?? r11;
        ux3 ux3Var2;
        boolean z = zc4Var.d;
        ArrayList arrayList = zc4Var.l;
        this.O = z;
        int i = z ? 8 : 0;
        TextView textView = this.c;
        textView.setVisibility(i);
        textView.setText(zc4Var.c);
        setSubtitle(null);
        if (!TextUtils.equals(this.N, zc4Var.g)) {
            this.N = zc4Var.g;
            cr7 cr7Var = zc4Var.e;
            setArt(cr7Var != null ? (View) cr7Var.a(getContext()) : null);
        }
        setClose(zc4Var.h);
        b();
        ArrayList arrayList2 = zc4Var.i;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            xc4 xc4Var = (xc4) obj;
            long j = xc4Var.d;
            String str2 = xc4Var.a;
            CharSequence charSequence = xc4Var.b;
            String str3 = xc4Var.c;
            if (j != 0) {
                ?? hmVar = new hm(ul.M(19.0f), null);
                hmVar.y = Integer.valueOf(this.b);
                f = 19.0f;
                str = str2;
                hmVar.j(xc4Var.d, false);
                ux3Var = hmVar;
            } else {
                f = 19.0f;
                str = str2;
                if (str3 != null) {
                    ux3 g = yx3.g(str3);
                    ux3 ux3Var3 = g;
                    if (g == null) {
                        ux3Var3 = yx3.g(str3.replace("️", ""));
                    }
                    r11 = 0;
                    ux3Var2 = ux3Var3;
                    if (ux3Var2 == null && str3 != null) {
                        charSequence = str3 + " " + ((Object) charSequence);
                    }
                    CharSequence m = yx3.m(charSequence, null, false, null, 0);
                    wc4 wc4Var = new wc4(this, getContext());
                    wc4Var.setTextSize(13.0f);
                    wc4Var.setTypeface(ul.o());
                    wc4Var.setIncludeFontPadding(false);
                    wc4Var.setGravity(17);
                    wc4Var.setText(m);
                    wc4Var.setPadding(ul.M(ux3Var2 == null ? 8.0f : 11.0f), 0, ul.M(11.0f), 0);
                    if (ux3Var2 != null) {
                        ux3Var2.setBounds(0, 0, ul.M(f), ul.M(f));
                        wc4Var.setCompoundDrawablesRelative(ux3Var2, null, null, null);
                        wc4Var.setCompoundDrawablePadding(ul.M(5.0f));
                    }
                    b7f.a(wc4Var);
                    wc4Var.setContentDescription(m);
                    this.d.add(wc4Var);
                    addView(wc4Var);
                    wc4Var.setTag(str);
                    if (r11 == 0) {
                        wc4Var.a = r11;
                        r11.l(wc4Var);
                        if (wc4Var.isAttachedToWindow()) {
                            r11.a();
                        }
                    }
                    wc4Var.a(zc4Var.j.contains(str), false);
                    wc4Var.setOnClickListener(new og3(this, xc4Var, (byte) 12));
                } else {
                    ux3Var = null;
                }
            }
            r11 = ux3Var;
            ux3Var2 = ux3Var;
            if (ux3Var2 == null) {
                charSequence = str3 + " " + ((Object) charSequence);
            }
            CharSequence m2 = yx3.m(charSequence, null, false, null, 0);
            wc4 wc4Var2 = new wc4(this, getContext());
            wc4Var2.setTextSize(13.0f);
            wc4Var2.setTypeface(ul.o());
            wc4Var2.setIncludeFontPadding(false);
            wc4Var2.setGravity(17);
            wc4Var2.setText(m2);
            wc4Var2.setPadding(ul.M(ux3Var2 == null ? 8.0f : 11.0f), 0, ul.M(11.0f), 0);
            if (ux3Var2 != null) {
            }
            b7f.a(wc4Var2);
            wc4Var2.setContentDescription(m2);
            this.d.add(wc4Var2);
            addView(wc4Var2);
            wc4Var2.setTag(str);
            if (r11 == 0) {
            }
            wc4Var2.a(zc4Var.j.contains(str), false);
            wc4Var2.setOnClickListener(new og3(this, xc4Var, (byte) 12));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            vc4 vc4Var = (vc4) arrayList.get(i3);
            String str4 = vc4Var.a;
            ad4 ad4Var = new ad4(this, getContext(), vc4Var.b);
            ad4Var.setText(str4);
            ad4Var.setContentDescription(str4);
            this.e.add(ad4Var);
            addView(ad4Var);
            ad4Var.setEnabled(true);
            ad4Var.setOnClickListener(new w0(this, i3, (byte) 8));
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
            removeView((wc4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((ad4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((wc4) obj).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.G < 1.0f || this.H >= 0;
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
        yt7.e().b(this, yt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        yt7.e().n(this, yt7.n4);
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.O) {
            return;
        }
        canvas.drawLine(ul.M(14.0f), getHeight() - 1, getWidth() - ul.M(14.0f), getHeight() - 1, svb.j0);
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
            this.n.layout((width - ul.M(8.0f)) - ul.M(36.0f), ul.M(4.0f), width - ul.M(8.0f), ul.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M = ul.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 40.0f);
        int i6 = this.s;
        int i7 = width - M;
        this.c.layout(M, i6, i7, this.w + i6);
        TextView textView = this.f;
        if (textView != null && textView.getVisibility() == 0) {
            TextView textView2 = this.f;
            int i8 = this.x;
            textView2.layout(M, i8, i7, textView2.getMeasuredHeight() + i8);
        }
        boolean z2 = this.O;
        float f = 28.0f;
        int i9 = Q;
        int M2 = width - (z2 ? ul.M(14.0f) + i9 : ul.M(28.0f));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i10 = this.y;
        for (int i11 = 0; i11 < size; i11 = i5) {
            i5 = i11;
            int i12 = 0;
            while (i5 < size) {
                int measuredWidth2 = ((wc4) arrayList.get(i5)).getMeasuredWidth();
                if (i12 != 0) {
                    measuredWidth2 = to9.w(5.0f, i12, measuredWidth2);
                }
                if (i12 > 0 && measuredWidth2 > M2) {
                    break;
                }
                i5++;
                i12 = measuredWidth2;
            }
            int i13 = this.O ? fg6.a0 ? (width - i9) - i12 : i9 : (width - i12) / 2;
            int i14 = i11;
            while (i14 < i5) {
                View view3 = (View) arrayList.get(fg6.a0 ? ((i11 + i5) - 1) - i14 : i14);
                float f2 = f;
                view3.layout(i13, i10, view3.getMeasuredWidth() + i13, ul.M(f2) + i10);
                i13 = to9.w(5.0f, view3.getMeasuredWidth(), i13);
                i14++;
                f = f2;
            }
            i10 += ul.M(34.0f);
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
            i15 += ((ad4) obj).getMeasuredWidth() + (i15 > 0 ? ul.M(8.0f) : 0);
        }
        int i17 = (width - i15) / 2;
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            View view4 = (View) arrayList2.get(fg6.a0 ? (arrayList2.size() - 1) - i18 : i18);
            view4.layout(i17, this.E, view4.getMeasuredWidth() + i17, view4.getMeasuredHeight() + this.E);
            i17 = to9.w(8.0f, view4.getMeasuredWidth(), i17);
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
        int M2 = size - (this.O ? ul.M(14.0f) + Q : ul.M(28.0f));
        ImageView imageView = this.n;
        boolean z = true;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int M3 = size - (ul.M(z2 ? 40.0f : 14.0f) << 1);
        int M4 = ul.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i3 = layoutParams.width) <= 0) {
                i3 = M2;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            if (layoutParams == null || (M = layoutParams.height) <= 0) {
                M = ul.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
            int M5 = ul.M(15.0f);
            this.r = M5;
            M4 = ul.M(13.0f) + this.h.getMeasuredHeight() + M5;
        }
        if (z2) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), TLObject.FLAG_30));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        }
        this.s = M4;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        int w = to9.w(5.0f, measuredHeight, M4);
        if (this.O) {
            this.w = 0;
            w = ul.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), 0);
            int M6 = w - ul.M(1.0f);
            this.x = M6;
            w = ul.M(9.0f) + this.f.getMeasuredHeight() + M6;
        }
        this.y = w;
        ArrayList arrayList = this.d;
        int size2 = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            float f3 = f2;
            wc4 wc4Var = (wc4) obj;
            wc4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(f3), TLObject.FLAG_30));
            if (i4 > 0 && wc4Var.getMeasuredWidth() + i4 > M2) {
                w = ul.M(34.0f) + w;
                i4 = 0;
            }
            i4 = to9.w(5.0f, wc4Var.getMeasuredWidth(), i4);
            f2 = f3;
        }
        float f4 = f2;
        if (!arrayList.isEmpty()) {
            w += ul.M(f4);
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            f = 8.0f;
        } else {
            int M7 = (!arrayList.isEmpty() ? ul.M(12.0f) : ul.M(2.0f)) + w;
            this.E = M7;
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                boolean z3 = z;
                ad4 ad4Var = (ad4) obj2;
                ad4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), TLObject.FLAG_30));
                i6 += ad4Var.getMeasuredWidth() + (i6 > 0 ? ul.M(8.0f) : 0);
                z = z3;
            }
            f = 8.0f;
            int size4 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                i8 = Math.max(i8, ((ad4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i8, (M2 - ((arrayList2.size() - 1) * ul.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                ((ad4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), TLObject.FLAG_30));
            }
            w = ul.M(30.0f) + M7;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.O)) {
            w -= ul.M(this.h != null ? f : 5.0f);
        }
        int M8 = ul.M(this.O ? 14.0f : 13.0f) + w;
        this.F = M8;
        if (this.H >= 0) {
            M8 = Math.round(ul.W1(this.I, r3, M8));
        }
        setMeasuredDimension(size, Math.round(M8 * this.G));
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
            this.n.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
            qwb.s(this.n, svb.y6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(jvb.c(null, jvb.b(svb.x0(null, jvb.a, false))));
            this.n.setContentDescription(fg6.M0(2131751999, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new hn3(runnable, (byte) 2));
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
            this.f.setLineSpacing(ul.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            qwb.X(this.f, svb.y6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
