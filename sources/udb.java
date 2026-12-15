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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class udb extends FrameLayout {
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
    public final cyb w;

    public udb(Context context, boolean z, boolean z2, cyb cybVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int p1;
        int i;
        ezb K;
        ezb K2;
        ViewGroup.LayoutParams d2;
        this.w = cybVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        izb.Y(textView, z3 ? izb.g(gyb.Fl, uv7.i2) : izb.M(gyb.Ff), cybVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            d = l3f.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = l3f.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = ft8.m(linearLayout, textView, l3f.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        izb.Y(m, z3 ? izb.g(gyb.Fl, uv7.i2) : izb.M(gyb.Ff), cybVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(bm.o());
        m.setEllipsize(truncateAt);
        m.setPadding(bm.M(6.0f), 0, bm.M(6.33f), 0);
        int M = bm.M(9.0f);
        if (z3) {
            int i2 = gyb.Fl;
            i = hp2.o(gyb.u0(i2, cybVar), 12);
            p1 = hp2.o(gyb.u0(i2, cybVar), 20);
        } else {
            int i3 = gyb.Ff;
            int p12 = gyb.p1(0.1f, gyb.u0(i3, cybVar));
            p1 = gyb.p1(0.24f, gyb.u0(i3, cybVar));
            i = p12;
        }
        zv9 g0 = gyb.g0(M, M, M, M, i, p1, p1);
        if (z3) {
            int i4 = gyb.Fl;
            K = izb.g(i4, 12);
            K2 = izb.g(i4, 20);
        } else {
            int i5 = gyb.Ff;
            K = izb.K(0.1f, i5);
            K2 = izb.K(0.24f, i5);
        }
        m.setBackground(g0);
        izb.j(m, g0, K, K2, cybVar);
        m.setGravity(17);
        m.setSingleLine(true);
        v9f.a(m);
        linearLayout.addView(m, l3f.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        izb.Y(textView2, z3 ? izb.g(gyb.Fl, uv7.i2) : izb.M(gyb.Ff), cybVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? l3f.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : l3f.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb g = z3 ? izb.g(gyb.Fl, uv7.i2) : izb.M(gyb.Hf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = g.a;
        int i7 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = izb.P(i6, i7, b, f, cybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        izb.N(imageView, 5, i6, i7, b, f, cybVar, P, porterDuffColorFilter).h = mode;
        int i8 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i8, cybVar), 3, -1);
        ezb M2 = izb.M(i8);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M2, cybVar);
        if (z2) {
            d2 = l3f.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = l3f.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        }
        imageView.setTranslationY(bm.M(4.0f));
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
                textView.setText(ry3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
            fs4 fs4Var = new fs4(gyb.Gf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(fs4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(ry3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        cyb cybVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new tdb(gyb.Gf, cybVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new tdb(gyb.Ff, cybVar), this.s, this.r.length(), 33);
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
            i2 = ss9.v(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(27.0f), TLObject.FLAG_30));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(ki6.M0(2131751216, null));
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
