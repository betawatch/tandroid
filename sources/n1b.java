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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n1b extends FrameLayout {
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
    public final ave w;

    public n1b(Context context, boolean z, boolean z2, ave aveVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int q1;
        int i;
        bwe K;
        bwe K2;
        ViewGroup.LayoutParams d2;
        this.w = aveVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        fwe.Y(textView, z3 ? fwe.g(eve.Fl, jq7.i2) : fwe.M(eve.Ff), aveVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            d = f2i.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = f2i.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView i2 = dja.i(linearLayout, textView, f2i.p(-2, -2, 1.0f, 16), context);
        this.c = i2;
        fwe.Y(i2, z3 ? fwe.g(eve.Fl, jq7.i2) : fwe.M(eve.Ff), aveVar);
        i2.setTextSize(1, 11.0f);
        i2.setTypeface(pm.o());
        i2.setEllipsize(truncateAt);
        i2.setPadding(pm.M(6.0f), 0, pm.M(6.33f), 0);
        int M = pm.M(9.0f);
        if (z3) {
            int i3 = eve.Fl;
            i = im2.p(eve.u0(i3, aveVar), 12);
            q1 = im2.p(eve.u0(i3, aveVar), 20);
        } else {
            int i4 = eve.Ff;
            int q12 = eve.q1(0.1f, eve.u0(i4, aveVar));
            q1 = eve.q1(0.24f, eve.u0(i4, aveVar));
            i = q12;
        }
        km9 h0 = eve.h0(M, M, M, M, i, q1, q1);
        if (z3) {
            int i5 = eve.Fl;
            K = fwe.g(i5, 12);
            K2 = fwe.g(i5, 20);
        } else {
            int i6 = eve.Ff;
            K = fwe.K(0.1f, i6);
            K2 = fwe.K(0.24f, i6);
        }
        i2.setBackground(h0);
        fwe.j(i2, h0, K, K2, aveVar);
        i2.setGravity(17);
        i2.setSingleLine(true);
        bai.a(i2);
        linearLayout.addView(i2, f2i.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        i2.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        fwe.Y(textView2, z3 ? fwe.g(eve.Fl, jq7.i2) : fwe.M(eve.Ff), aveVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? f2i.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : f2i.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe g = z3 ? fwe.g(eve.Fl, jq7.i2) : fwe.M(eve.Hf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i7 = g.a;
        int i8 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = fwe.P(i7, i8, b, f, aveVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        fwe.N(imageView, 5, i7, i8, b, f, aveVar, P, porterDuffColorFilter).h = mode;
        int i9 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i9, aveVar), 3, -1);
        bwe M2 = fwe.M(i9);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M2, aveVar);
        if (z2) {
            d2 = f2i.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = f2i.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        }
        imageView.setTranslationY(pm.M(4.0f));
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
                textView.setText(lw3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
            to4 to4Var = new to4(eve.Gf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(to4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(lw3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        ave aveVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new m1b(eve.Gf, aveVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new m1b(eve.Ff, aveVar), this.s, this.r.length(), 33);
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
            i2 = s98.u(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(27.0f), TLObject.FLAG_30));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(md6.M0(2131751180, null));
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
