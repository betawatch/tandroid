// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mlb extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public boolean e;
    public CharSequence f;
    public int h;
    public int n;
    public CharSequence r;
    public int s;
    public final f6c w;

    public mlb(Context context, boolean z, boolean z2, f6c f6cVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int p1;
        int i;
        i7c K;
        i7c K2;
        ViewGroup.LayoutParams d2;
        this.w = f6cVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.Y(textView, z3 ? m7c.g(j6c.Fl, v18.i2) : m7c.M(j6c.Ff), f6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            d = zdf.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = zdf.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = wz8.m(linearLayout, textView, zdf.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        m7c.Y(m, z3 ? m7c.g(j6c.Fl, v18.i2) : m7c.M(j6c.Ff), f6cVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(cm.o());
        m.setEllipsize(truncateAt);
        m.setPadding(cm.M(6.0f), 0, cm.M(6.33f), 0);
        int M = cm.M(9.0f);
        if (z3) {
            int i2 = j6c.Fl;
            i = lq2.o(j6c.u0(i2, f6cVar), 12);
            p1 = lq2.o(j6c.u0(i2, f6cVar), 20);
        } else {
            int i3 = j6c.Ff;
            int p12 = j6c.p1(0.1f, j6c.u0(i3, f6cVar));
            p1 = j6c.p1(0.24f, j6c.u0(i3, f6cVar));
            i = p12;
        }
        w2a g0 = j6c.g0(M, M, M, M, i, p1, p1);
        if (z3) {
            int i4 = j6c.Fl;
            K = m7c.g(i4, 12);
            K2 = m7c.g(i4, 20);
        } else {
            int i5 = j6c.Ff;
            K = m7c.K(0.1f, i5);
            K2 = m7c.K(0.24f, i5);
        }
        m.setBackground(g0);
        m7c.j(m, g0, K, K2, f6cVar);
        m.setGravity(17);
        m.setSingleLine(true);
        nkf.a(m);
        linearLayout.addView(m, zdf.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        m7c.Y(textView2, z3 ? m7c.g(j6c.Fl, v18.i2) : m7c.M(j6c.Ff), f6cVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? zdf.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : zdf.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        i7c g = z3 ? m7c.g(j6c.Fl, v18.i2) : m7c.M(j6c.Hf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = g.a;
        int i7 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = m7c.P(i6, i7, b, f, f6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        m7c.N(imageView, 5, i6, i7, b, f, f6cVar, P, porterDuffColorFilter).h = mode;
        int i8 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i8, f6cVar), 3, -1);
        i7c M2 = m7c.M(i8);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M2, f6cVar);
        if (z2) {
            d2 = zdf.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = zdf.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        }
        imageView.setTranslationY(cm.M(4.0f));
        addView(imageView, d2);
    }

    public final void a(int i, CharSequence charSequence) {
        b(charSequence, i, null, 0, 0);
    }

    public final void b(CharSequence charSequence, int i, String str, int i2, int i3) {
        this.f = charSequence;
        this.h = i2;
        this.n = i3;
        TextView textView = this.a;
        ImageView imageView = this.d;
        if (charSequence == null) {
            this.e = true;
            textView.setText("");
            imageView.setVisibility(4);
        } else {
            this.e = false;
            if (i3 != 0) {
                d();
            } else {
                textView.setText(m14.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
            }
            if (i != 0) {
                imageView.setImageResource(i);
                imageView.setContentDescription(str);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
        }
        this.c.setVisibility(8);
    }

    public final void c(int i, CharSequence charSequence) {
        this.r = charSequence;
        this.s = i;
        this.b.setVisibility(charSequence != null ? 0 : 8);
        e();
    }

    public final void d() {
        if (this.f == null || this.n <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f);
        try {
            bw4 bw4Var = new bw4(j6c.Gf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(bw4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(m14.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        f6c f6cVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new llb(j6c.Gf, f6cVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new llb(j6c.Ff, f6cVar), this.s, this.r.length(), 33);
            } catch (Exception unused) {
            }
            this.b.setText(spannableStringBuilder);
        }
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.a.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view == this.b) {
            i2 = le9.w(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(27.0f), TLObject.FLAG_30));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(on6.M0(2131751216, null));
        textView.setOnClickListener(onClickListener);
    }

    public void setHeaderOnClick(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public void setOnIconClickListener(View.OnClickListener onClickListener) {
        this.d.setOnClickListener(onClickListener);
    }

    public void setTitleColor(int i) {
        this.a.setTextColor(i);
    }
}
