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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u8b extends FrameLayout {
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
    public final ysb w;

    public u8b(Context context, boolean z, boolean z2, ysb ysbVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int p1;
        int i;
        wtb K;
        wtb K2;
        ViewGroup.LayoutParams d2;
        this.w = ysbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        aub.Y(textView, z3 ? aub.g(ctb.Nl, nr7.i2) : aub.M(ctb.Lf), ysbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            d = uxe.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = uxe.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = yo8.m(linearLayout, textView, uxe.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        aub.Y(m, z3 ? aub.g(ctb.Nl, nr7.i2) : aub.M(ctb.Lf), ysbVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(gl.o());
        m.setEllipsize(truncateAt);
        m.setPadding(gl.M(6.0f), 0, gl.M(6.33f), 0);
        int M = gl.M(9.0f);
        if (z3) {
            int i2 = ctb.Nl;
            i = yn2.o(ctb.v0(i2, ysbVar), 12);
            p1 = yn2.o(ctb.v0(i2, ysbVar), 20);
        } else {
            int i3 = ctb.Lf;
            int p12 = ctb.p1(0.1f, ctb.v0(i3, ysbVar));
            p1 = ctb.p1(0.24f, ctb.v0(i3, ysbVar));
            i = p12;
        }
        rf0 i0 = ctb.i0(M, M, M, M, i, p1, p1);
        if (z3) {
            int i4 = ctb.Nl;
            K = aub.g(i4, 12);
            K2 = aub.g(i4, 20);
        } else {
            int i5 = ctb.Lf;
            K = aub.K(0.1f, i5);
            K2 = aub.K(0.24f, i5);
        }
        m.setBackground(i0);
        aub.j(m, i0, K, K2, ysbVar);
        m.setGravity(17);
        m.setSingleLine(true);
        f4f.a(m);
        linearLayout.addView(m, uxe.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        aub.Y(textView2, z3 ? aub.g(ctb.Nl, nr7.i2) : aub.M(ctb.Lf), ysbVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? uxe.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : uxe.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        wtb g = z3 ? aub.g(ctb.Nl, nr7.i2) : aub.M(ctb.Nf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = g.a;
        int i7 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = aub.P(i6, i7, b, f, ysbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        aub.N(imageView, 5, i6, i7, b, f, ysbVar, P, porterDuffColorFilter).h = mode;
        int i8 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i8, ysbVar), 3, -1);
        wtb M2 = aub.M(i8);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M2, ysbVar);
        if (z2) {
            d2 = uxe.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = uxe.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        }
        imageView.setTranslationY(gl.M(4.0f));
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
                textView.setText(zw3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
            hq4 hq4Var = new hq4(ctb.Mf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(hq4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(zw3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        ysb ysbVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new t8b(ctb.Mf, ysbVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new t8b(ctb.Lf, ysbVar), this.s, this.r.length(), 33);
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
            i2 = mm9.v(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(27.0f), TLObject.FLAG_30));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(ve6.M0(2131751214, null));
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
