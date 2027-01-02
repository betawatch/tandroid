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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ta4 extends ViewGroup implements fq7 {
    public static View S;
    public static final int T = pm.M(20.0f);
    public int H;
    public int I;
    public float J;
    public int K;
    public float L;
    public ValueAnimator M;
    public ValueAnimator N;
    public ra4 O;
    public String P;
    public String Q;
    public boolean R;
    public final ave a;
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

    public ta4(int i, ave aveVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.J = 1.0f;
        this.K = -1;
        this.L = 1.0f;
        this.a = aveVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(pm.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        fwe.X(textView, eve.A6, aveVar);
        addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Type inference failed for: r10v11, types: [cn] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [cn] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, ta4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ra4 ra4Var) {
        float f;
        String str;
        hw3 hw3Var;
        ?? r11;
        hw3 hw3Var2;
        boolean z = ra4Var.d;
        ArrayList arrayList = ra4Var.l;
        this.R = z;
        int i = z ? 8 : 0;
        TextView textView = this.c;
        textView.setVisibility(i);
        textView.setText(ra4Var.c);
        setSubtitle(null);
        if (!TextUtils.equals(this.Q, ra4Var.g)) {
            this.Q = ra4Var.g;
            qn7 qn7Var = ra4Var.e;
            setArt(qn7Var != null ? (View) qn7Var.a(getContext()) : null);
        }
        setClose(ra4Var.h);
        b();
        ArrayList arrayList2 = ra4Var.i;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            pa4 pa4Var = (pa4) obj;
            long j = pa4Var.d;
            String str2 = pa4Var.a;
            CharSequence charSequence = pa4Var.b;
            String str3 = pa4Var.c;
            if (j != 0) {
                ?? cnVar = new cn(pm.M(19.0f), null);
                cnVar.y = Integer.valueOf(this.b);
                f = 19.0f;
                str = str2;
                cnVar.j(pa4Var.d, false);
                hw3Var = cnVar;
            } else {
                f = 19.0f;
                str = str2;
                if (str3 != null) {
                    hw3 g = lw3.g(str3);
                    hw3 hw3Var3 = g;
                    if (g == null) {
                        hw3Var3 = lw3.g(str3.replace("️", ""));
                    }
                    r11 = 0;
                    hw3Var2 = hw3Var3;
                    if (hw3Var2 == null && str3 != null) {
                        charSequence = str3 + " " + ((Object) charSequence);
                    }
                    CharSequence m = lw3.m(charSequence, null, false, null, 0);
                    oa4 oa4Var = new oa4(this, getContext());
                    oa4Var.setTextSize(13.0f);
                    oa4Var.setTypeface(pm.o());
                    oa4Var.setIncludeFontPadding(false);
                    oa4Var.setGravity(17);
                    oa4Var.setText(m);
                    oa4Var.setPadding(pm.M(hw3Var2 == null ? 8.0f : 11.0f), 0, pm.M(11.0f), 0);
                    if (hw3Var2 != null) {
                        hw3Var2.setBounds(0, 0, pm.M(f), pm.M(f));
                        oa4Var.setCompoundDrawablesRelative(hw3Var2, null, null, null);
                        oa4Var.setCompoundDrawablePadding(pm.M(5.0f));
                    }
                    bai.a(oa4Var);
                    oa4Var.setContentDescription(m);
                    this.d.add(oa4Var);
                    addView(oa4Var);
                    oa4Var.setTag(str);
                    if (r11 == 0) {
                        oa4Var.a = r11;
                        r11.l(oa4Var);
                        if (oa4Var.isAttachedToWindow()) {
                            r11.a();
                        }
                    }
                    oa4Var.a(ra4Var.j.contains(str), false);
                    oa4Var.setOnClickListener(new sf3(this, pa4Var, (byte) 11));
                } else {
                    hw3Var = null;
                }
            }
            r11 = hw3Var;
            hw3Var2 = hw3Var;
            if (hw3Var2 == null) {
                charSequence = str3 + " " + ((Object) charSequence);
            }
            CharSequence m2 = lw3.m(charSequence, null, false, null, 0);
            oa4 oa4Var2 = new oa4(this, getContext());
            oa4Var2.setTextSize(13.0f);
            oa4Var2.setTypeface(pm.o());
            oa4Var2.setIncludeFontPadding(false);
            oa4Var2.setGravity(17);
            oa4Var2.setText(m2);
            oa4Var2.setPadding(pm.M(hw3Var2 == null ? 8.0f : 11.0f), 0, pm.M(11.0f), 0);
            if (hw3Var2 != null) {
            }
            bai.a(oa4Var2);
            oa4Var2.setContentDescription(m2);
            this.d.add(oa4Var2);
            addView(oa4Var2);
            oa4Var2.setTag(str);
            if (r11 == 0) {
            }
            oa4Var2.a(ra4Var.j.contains(str), false);
            oa4Var2.setOnClickListener(new sf3(this, pa4Var, (byte) 11));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            na4 na4Var = (na4) arrayList.get(i3);
            String str4 = na4Var.a;
            sa4 sa4Var = new sa4(this, getContext(), na4Var.b);
            sa4Var.setText(str4);
            sa4Var.setContentDescription(str4);
            this.e.add(sa4Var);
            addView(sa4Var);
            sa4Var.setEnabled(true);
            sa4Var.setOnClickListener(new v0(this, i3, (byte) 8));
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
            removeView((oa4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((sa4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((oa4) obj).invalidate();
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
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        jq7.e().n(this, jq7.r4);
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
        canvas.drawLine(pm.M(14.0f), getHeight() - 1, getWidth() - pm.M(14.0f), getHeight() - 1, eve.h0);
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
            this.n.layout((width - pm.M(8.0f)) - pm.M(36.0f), pm.M(4.0f), width - pm.M(8.0f), pm.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M = pm.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 40.0f);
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
        int M2 = width - (z2 ? pm.M(14.0f) + i9 : pm.M(28.0f));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i10 = this.y;
        for (int i11 = 0; i11 < size; i11 = i5) {
            i5 = i11;
            int i12 = 0;
            while (i5 < size) {
                int measuredWidth2 = ((oa4) arrayList.get(i5)).getMeasuredWidth();
                if (i12 != 0) {
                    measuredWidth2 = s98.u(5.0f, i12, measuredWidth2);
                }
                if (i12 > 0 && measuredWidth2 > M2) {
                    break;
                }
                i5++;
                i12 = measuredWidth2;
            }
            int i13 = this.R ? md6.a0 ? (width - i9) - i12 : i9 : (width - i12) / 2;
            int i14 = i11;
            while (i14 < i5) {
                View view3 = (View) arrayList.get(md6.a0 ? ((i11 + i5) - 1) - i14 : i14);
                float f2 = f;
                view3.layout(i13, i10, view3.getMeasuredWidth() + i13, pm.M(f2) + i10);
                i13 = s98.u(5.0f, view3.getMeasuredWidth(), i13);
                i14++;
                f = f2;
            }
            i10 += pm.M(34.0f);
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
            i15 += ((sa4) obj).getMeasuredWidth() + (i15 > 0 ? pm.M(8.0f) : 0);
        }
        int i17 = (width - i15) / 2;
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            View view4 = (View) arrayList2.get(md6.a0 ? (arrayList2.size() - 1) - i18 : i18);
            view4.layout(i17, this.H, view4.getMeasuredWidth() + i17, view4.getMeasuredHeight() + this.H);
            i17 = s98.u(8.0f, view4.getMeasuredWidth(), i17);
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
        int M2 = size - (this.R ? pm.M(14.0f) + T : pm.M(28.0f));
        ImageView imageView = this.n;
        boolean z = true;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int M3 = size - (pm.M(z2 ? 40.0f : 14.0f) << 1);
        int M4 = pm.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i3 = layoutParams.width) <= 0) {
                i3 = M2;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            if (layoutParams == null || (M = layoutParams.height) <= 0) {
                M = pm.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
            int M5 = pm.M(15.0f);
            this.r = M5;
            M4 = pm.M(13.0f) + this.h.getMeasuredHeight() + M5;
        }
        if (z2) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        this.s = M4;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        int u = s98.u(5.0f, measuredHeight, M4);
        if (this.R) {
            this.w = 0;
            u = pm.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), 0);
            int M6 = u - pm.M(1.0f);
            this.x = M6;
            u = pm.M(9.0f) + this.f.getMeasuredHeight() + M6;
        }
        this.y = u;
        ArrayList arrayList = this.d;
        int size2 = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            float f3 = f2;
            oa4 oa4Var = (oa4) obj;
            oa4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(f3), TLObject.FLAG_30));
            if (i4 > 0 && oa4Var.getMeasuredWidth() + i4 > M2) {
                u = pm.M(34.0f) + u;
                i4 = 0;
            }
            i4 = s98.u(5.0f, oa4Var.getMeasuredWidth(), i4);
            f2 = f3;
        }
        float f4 = f2;
        if (!arrayList.isEmpty()) {
            u += pm.M(f4);
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            f = 8.0f;
        } else {
            int M7 = (!arrayList.isEmpty() ? pm.M(12.0f) : pm.M(2.0f)) + u;
            this.H = M7;
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                boolean z3 = z;
                sa4 sa4Var = (sa4) obj2;
                sa4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
                i6 += sa4Var.getMeasuredWidth() + (i6 > 0 ? pm.M(8.0f) : 0);
                z = z3;
            }
            f = 8.0f;
            int size4 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                i8 = Math.max(i8, ((sa4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i8, (M2 - ((arrayList2.size() - 1) * pm.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                ((sa4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
            }
            u = pm.M(30.0f) + M7;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.R)) {
            u -= pm.M(this.h != null ? f : 5.0f);
        }
        int M8 = pm.M(this.R ? 14.0f : 13.0f) + u;
        this.I = M8;
        if (this.K >= 0) {
            M8 = Math.round(pm.Y1(this.L, r3, M8));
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
            this.n.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
            fwe.s(this.n, eve.s6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(wue.c(null, wue.b(eve.v0(null, wue.a, false))));
            this.n.setContentDescription(md6.M0(2131751964, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new ll3(runnable, (byte) 2));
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
            this.f.setLineSpacing(pm.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            fwe.X(this.f, eve.s6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
