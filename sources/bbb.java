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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bbb extends FrameLayout {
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
    public final hvb w;

    public bbb(Context context, boolean z, boolean z2, hvb hvbVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int p1;
        int i;
        fwb K;
        fwb K2;
        ViewGroup.LayoutParams d2;
        this.w = hvbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        jwb.Y(textView, z3 ? jwb.g(lvb.Nl, rt7.i2) : jwb.M(lvb.Lf), hvbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            d = j0f.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = j0f.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = xq8.m(linearLayout, textView, j0f.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        jwb.Y(m, z3 ? jwb.g(lvb.Nl, rt7.i2) : jwb.M(lvb.Lf), hvbVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(pl.o());
        m.setEllipsize(truncateAt);
        m.setPadding(pl.M(6.0f), 0, pl.M(6.33f), 0);
        int M = pl.M(9.0f);
        if (z3) {
            int i2 = lvb.Nl;
            i = mo2.o(lvb.v0(i2, hvbVar), 12);
            p1 = mo2.o(lvb.v0(i2, hvbVar), 20);
        } else {
            int i3 = lvb.Lf;
            int p12 = lvb.p1(0.1f, lvb.v0(i3, hvbVar));
            p1 = lvb.p1(0.24f, lvb.v0(i3, hvbVar));
            i = p12;
        }
        fg0 i0 = lvb.i0(M, M, M, M, i, p1, p1);
        if (z3) {
            int i4 = lvb.Nl;
            K = jwb.g(i4, 12);
            K2 = jwb.g(i4, 20);
        } else {
            int i5 = lvb.Lf;
            K = jwb.K(0.1f, i5);
            K2 = jwb.K(0.24f, i5);
        }
        m.setBackground(i0);
        jwb.j(m, i0, K, K2, hvbVar);
        m.setGravity(17);
        m.setSingleLine(true);
        x6f.a(m);
        linearLayout.addView(m, j0f.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        jwb.Y(textView2, z3 ? jwb.g(lvb.Nl, rt7.i2) : jwb.M(lvb.Lf), hvbVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? j0f.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : j0f.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwb g = z3 ? jwb.g(lvb.Nl, rt7.i2) : jwb.M(lvb.Nf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = g.a;
        int i7 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = jwb.P(i6, i7, b, f, hvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        jwb.N(imageView, 5, i6, i7, b, f, hvbVar, P, porterDuffColorFilter).h = mode;
        int i8 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i8, hvbVar), 3, -1);
        fwb M2 = jwb.M(i8);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M2, hvbVar);
        if (z2) {
            d2 = j0f.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = j0f.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        }
        imageView.setTranslationY(pl.M(4.0f));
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
                textView.setText(ux3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
            jr4 jr4Var = new jr4(lvb.Mf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(jr4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(ux3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        hvb hvbVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new abb(lvb.Mf, hvbVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new abb(lvb.Lf, hvbVar), this.s, this.r.length(), 33);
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
            i2 = io9.v(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(27.0f), TLObject.FLAG_30));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(ag6.M0(2131751214, null));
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
