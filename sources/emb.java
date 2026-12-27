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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class emb extends FrameLayout {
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
    public final bqd w;

    public emb(Context context, boolean z, boolean z2, bqd bqdVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int q1;
        int i;
        drd K;
        drd K2;
        ViewGroup.LayoutParams d2;
        this.w = bqdVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        hrd.Y(textView, z3 ? hrd.g(fqd.Fl, q28.i2) : hrd.M(fqd.Ff), bqdVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            d = hyg.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = hyg.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView l = dd9.l(linearLayout, textView, hyg.p(-2, -2, 1.0f, 16), context);
        this.c = l;
        hrd.Y(l, z3 ? hrd.g(fqd.Fl, q28.i2) : hrd.M(fqd.Ff), bqdVar);
        l.setTextSize(1, 11.0f);
        l.setTypeface(an.o());
        l.setEllipsize(truncateAt);
        l.setPadding(an.M(6.0f), 0, an.M(6.33f), 0);
        int M = an.M(9.0f);
        if (z3) {
            int i2 = fqd.Fl;
            i = fr2.p(fqd.u0(i2, bqdVar), 12);
            q1 = fr2.p(fqd.u0(i2, bqdVar), 20);
        } else {
            int i3 = fqd.Ff;
            int q12 = fqd.q1(0.1f, fqd.u0(i3, bqdVar));
            q1 = fqd.q1(0.24f, fqd.u0(i3, bqdVar));
            i = q12;
        }
        f3a h0 = fqd.h0(M, M, M, M, i, q1, q1);
        if (z3) {
            int i4 = fqd.Fl;
            K = hrd.g(i4, 12);
            K2 = hrd.g(i4, 20);
        } else {
            int i5 = fqd.Ff;
            K = hrd.K(0.1f, i5);
            K2 = hrd.K(0.24f, i5);
        }
        l.setBackground(h0);
        hrd.j(l, h0, K, K2, bqdVar);
        l.setGravity(17);
        l.setSingleLine(true);
        y4h.a(l);
        linearLayout.addView(l, hyg.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        l.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        hrd.Y(textView2, z3 ? hrd.g(fqd.Fl, q28.i2) : hrd.M(fqd.Ff), bqdVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? hyg.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : hyg.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        drd g = z3 ? hrd.g(fqd.Fl, q28.i2) : hrd.M(fqd.Hf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = g.a;
        int i7 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = hrd.P(i6, i7, b, f, bqdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        hrd.N(imageView, 5, i6, i7, b, f, bqdVar, P, porterDuffColorFilter).h = mode;
        int i8 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i8, bqdVar), 3, -1);
        drd M2 = hrd.M(i8);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, M2, bqdVar);
        if (z2) {
            d2 = hyg.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = hyg.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        }
        imageView.setTranslationY(an.M(4.0f));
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
                textView.setText(o24.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
            yw4 yw4Var = new yw4(fqd.Gf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(yw4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(o24.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        bqd bqdVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new dmb(fqd.Gf, bqdVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new dmb(fqd.Ff, bqdVar), this.s, this.r.length(), 33);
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
            i2 = dd9.v(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(27.0f), TLObject.FLAG_30));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(oo6.M0(2131751180, null));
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
