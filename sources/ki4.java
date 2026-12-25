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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ki4 extends ViewGroup implements r28 {
    public static View S;
    public static final int T = cn.M(20.0f);
    public int H;
    public int I;
    public float J;
    public int K;
    public float L;
    public ValueAnimator M;
    public ValueAnimator N;
    public ii4 O;
    public String P;
    public String Q;
    public boolean R;
    public final z6c a;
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

    public ki4(int i, z6c z6cVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.J = 1.0f;
        this.K = -1;
        this.L = 1.0f;
        this.a = z6cVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(cn.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        f8c.X(textView, d7c.A6, z6cVar);
        addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Type inference failed for: r10v11, types: [pn] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [pn] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, ki4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ii4 ii4Var) {
        float f;
        String str;
        o24 o24Var;
        ?? r11;
        o24 o24Var2;
        boolean z = ii4Var.d;
        ArrayList arrayList = ii4Var.l;
        this.R = z;
        int i = z ? 8 : 0;
        TextView textView = this.c;
        textView.setVisibility(i);
        textView.setText(ii4Var.c);
        setSubtitle(null);
        if (!TextUtils.equals(this.Q, ii4Var.g)) {
            this.Q = ii4Var.g;
            a08 a08Var = ii4Var.e;
            setArt(a08Var != null ? (View) a08Var.a(getContext()) : null);
        }
        setClose(ii4Var.h);
        b();
        ArrayList arrayList2 = ii4Var.i;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            gi4 gi4Var = (gi4) obj;
            long j = gi4Var.d;
            String str2 = gi4Var.a;
            CharSequence charSequence = gi4Var.b;
            String str3 = gi4Var.c;
            if (j != 0) {
                ?? pnVar = new pn(cn.M(19.0f), null);
                pnVar.y = Integer.valueOf(this.b);
                f = 19.0f;
                str = str2;
                pnVar.j(gi4Var.d, false);
                o24Var = pnVar;
            } else {
                f = 19.0f;
                str = str2;
                if (str3 != null) {
                    o24 g = s24.g(str3);
                    o24 o24Var3 = g;
                    if (g == null) {
                        o24Var3 = s24.g(str3.replace("️", ""));
                    }
                    r11 = 0;
                    o24Var2 = o24Var3;
                    if (o24Var2 == null && str3 != null) {
                        charSequence = str3 + " " + ((Object) charSequence);
                    }
                    CharSequence m = s24.m(charSequence, null, false, null, 0);
                    fi4 fi4Var = new fi4(this, getContext());
                    fi4Var.setTextSize(13.0f);
                    fi4Var.setTypeface(cn.o());
                    fi4Var.setIncludeFontPadding(false);
                    fi4Var.setGravity(17);
                    fi4Var.setText(m);
                    fi4Var.setPadding(cn.M(o24Var2 == null ? 8.0f : 11.0f), 0, cn.M(11.0f), 0);
                    if (o24Var2 != null) {
                        o24Var2.setBounds(0, 0, cn.M(f), cn.M(f));
                        fi4Var.setCompoundDrawablesRelative(o24Var2, null, null, null);
                        fi4Var.setCompoundDrawablePadding(cn.M(5.0f));
                    }
                    slf.a(fi4Var);
                    fi4Var.setContentDescription(m);
                    this.d.add(fi4Var);
                    addView(fi4Var);
                    fi4Var.setTag(str);
                    if (r11 == 0) {
                        fi4Var.a = r11;
                        r11.l(fi4Var);
                        if (fi4Var.isAttachedToWindow()) {
                            r11.a();
                        }
                    }
                    fi4Var.a(ii4Var.j.contains(str), false);
                    fi4Var.setOnClickListener(new wk3(this, gi4Var, (byte) 12));
                } else {
                    o24Var = null;
                }
            }
            r11 = o24Var;
            o24Var2 = o24Var;
            if (o24Var2 == null) {
                charSequence = str3 + " " + ((Object) charSequence);
            }
            CharSequence m2 = s24.m(charSequence, null, false, null, 0);
            fi4 fi4Var2 = new fi4(this, getContext());
            fi4Var2.setTextSize(13.0f);
            fi4Var2.setTypeface(cn.o());
            fi4Var2.setIncludeFontPadding(false);
            fi4Var2.setGravity(17);
            fi4Var2.setText(m2);
            fi4Var2.setPadding(cn.M(o24Var2 == null ? 8.0f : 11.0f), 0, cn.M(11.0f), 0);
            if (o24Var2 != null) {
            }
            slf.a(fi4Var2);
            fi4Var2.setContentDescription(m2);
            this.d.add(fi4Var2);
            addView(fi4Var2);
            fi4Var2.setTag(str);
            if (r11 == 0) {
            }
            fi4Var2.a(ii4Var.j.contains(str), false);
            fi4Var2.setOnClickListener(new wk3(this, gi4Var, (byte) 12));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ei4 ei4Var = (ei4) arrayList.get(i3);
            String str4 = ei4Var.a;
            ji4 ji4Var = new ji4(this, getContext(), ei4Var.b);
            ji4Var.setText(str4);
            ji4Var.setContentDescription(str4);
            this.e.add(ji4Var);
            addView(ji4Var);
            ji4Var.setEnabled(true);
            ji4Var.setOnClickListener(new v0(this, i3, (byte) 8));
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
            removeView((fi4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((ji4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((fi4) obj).invalidate();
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
        v28.e().b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        v28.e().n(this, v28.r4);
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
        canvas.drawLine(cn.M(14.0f), getHeight() - 1, getWidth() - cn.M(14.0f), getHeight() - 1, d7c.h0);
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
            this.n.layout((width - cn.M(8.0f)) - cn.M(36.0f), cn.M(4.0f), width - cn.M(8.0f), cn.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M = cn.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 40.0f);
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
        int M2 = width - (z2 ? cn.M(14.0f) + i9 : cn.M(28.0f));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i10 = this.y;
        for (int i11 = 0; i11 < size; i11 = i5) {
            i5 = i11;
            int i12 = 0;
            while (i5 < size) {
                int measuredWidth2 = ((fi4) arrayList.get(i5)).getMeasuredWidth();
                if (i12 != 0) {
                    measuredWidth2 = hd9.v(5.0f, i12, measuredWidth2);
                }
                if (i12 > 0 && measuredWidth2 > M2) {
                    break;
                }
                i5++;
                i12 = measuredWidth2;
            }
            int i13 = this.R ? uo6.a0 ? (width - i9) - i12 : i9 : (width - i12) / 2;
            int i14 = i11;
            while (i14 < i5) {
                View view3 = (View) arrayList.get(uo6.a0 ? ((i11 + i5) - 1) - i14 : i14);
                float f2 = f;
                view3.layout(i13, i10, view3.getMeasuredWidth() + i13, cn.M(f2) + i10);
                i13 = hd9.v(5.0f, view3.getMeasuredWidth(), i13);
                i14++;
                f = f2;
            }
            i10 += cn.M(34.0f);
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
            i15 += ((ji4) obj).getMeasuredWidth() + (i15 > 0 ? cn.M(8.0f) : 0);
        }
        int i17 = (width - i15) / 2;
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            View view4 = (View) arrayList2.get(uo6.a0 ? (arrayList2.size() - 1) - i18 : i18);
            view4.layout(i17, this.H, view4.getMeasuredWidth() + i17, view4.getMeasuredHeight() + this.H);
            i17 = hd9.v(8.0f, view4.getMeasuredWidth(), i17);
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
        int M2 = size - (this.R ? cn.M(14.0f) + T : cn.M(28.0f));
        ImageView imageView = this.n;
        boolean z = true;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int M3 = size - (cn.M(z2 ? 40.0f : 14.0f) << 1);
        int M4 = cn.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i3 = layoutParams.width) <= 0) {
                i3 = M2;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            if (layoutParams == null || (M = layoutParams.height) <= 0) {
                M = cn.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
            int M5 = cn.M(15.0f);
            this.r = M5;
            M4 = cn.M(13.0f) + this.h.getMeasuredHeight() + M5;
        }
        if (z2) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), TLObject.FLAG_30));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        }
        this.s = M4;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        int v = hd9.v(5.0f, measuredHeight, M4);
        if (this.R) {
            this.w = 0;
            v = cn.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), 0);
            int M6 = v - cn.M(1.0f);
            this.x = M6;
            v = cn.M(9.0f) + this.f.getMeasuredHeight() + M6;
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
            fi4 fi4Var = (fi4) obj;
            fi4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(f3), TLObject.FLAG_30));
            if (i4 > 0 && fi4Var.getMeasuredWidth() + i4 > M2) {
                v = cn.M(34.0f) + v;
                i4 = 0;
            }
            i4 = hd9.v(5.0f, fi4Var.getMeasuredWidth(), i4);
            f2 = f3;
        }
        float f4 = f2;
        if (!arrayList.isEmpty()) {
            v += cn.M(f4);
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            f = 8.0f;
        } else {
            int M7 = (!arrayList.isEmpty() ? cn.M(12.0f) : cn.M(2.0f)) + v;
            this.H = M7;
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                boolean z3 = z;
                ji4 ji4Var = (ji4) obj2;
                ji4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
                i6 += ji4Var.getMeasuredWidth() + (i6 > 0 ? cn.M(8.0f) : 0);
                z = z3;
            }
            f = 8.0f;
            int size4 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                i8 = Math.max(i8, ((ji4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i8, (M2 - ((arrayList2.size() - 1) * cn.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                ((ji4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
            }
            v = cn.M(30.0f) + M7;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.R)) {
            v -= cn.M(this.h != null ? f : 5.0f);
        }
        int M8 = cn.M(this.R ? 14.0f : 13.0f) + v;
        this.I = M8;
        if (this.K >= 0) {
            M8 = Math.round(cn.Y1(this.L, r3, M8));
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
            this.n.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
            f8c.s(this.n, d7c.s6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(v6c.c(null, v6c.b(d7c.v0(null, v6c.a, false))));
            this.n.setContentDescription(uo6.M0(2131751964, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new or3(runnable, (byte) 2));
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
            this.f.setLineSpacing(cn.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            f8c.X(this.f, d7c.s6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
