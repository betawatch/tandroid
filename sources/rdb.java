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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rdb extends FrameLayout {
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
    public final yxb w;

    public rdb(Context context, boolean z, boolean z2, yxb yxbVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int p1;
        int i;
        azb K;
        azb K2;
        ViewGroup.LayoutParams d2;
        this.w = yxbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        ezb.Y(textView, z3 ? ezb.g(cyb.Fl, rv7.i2) : ezb.M(cyb.Ff), yxbVar);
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
            d = h3f.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = h3f.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = ct8.m(linearLayout, textView, h3f.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        ezb.Y(m, z3 ? ezb.g(cyb.Fl, rv7.i2) : ezb.M(cyb.Ff), yxbVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(bm.o());
        m.setEllipsize(truncateAt);
        m.setPadding(bm.M(6.0f), 0, bm.M(6.33f), 0);
        int M = bm.M(9.0f);
        if (z3) {
            int i2 = cyb.Fl;
            i = hp2.o(cyb.u0(i2, yxbVar), 12);
            p1 = hp2.o(cyb.u0(i2, yxbVar), 20);
        } else {
            int i3 = cyb.Ff;
            int p12 = cyb.p1(0.1f, cyb.u0(i3, yxbVar));
            p1 = cyb.p1(0.24f, cyb.u0(i3, yxbVar));
            i = p12;
        }
        wv9 g0 = cyb.g0(M, M, M, M, i, p1, p1);
        if (z3) {
            int i4 = cyb.Fl;
            K = ezb.g(i4, 12);
            K2 = ezb.g(i4, 20);
        } else {
            int i5 = cyb.Ff;
            K = ezb.K(0.1f, i5);
            K2 = ezb.K(0.24f, i5);
        }
        m.setBackground(g0);
        ezb.j(m, g0, K, K2, yxbVar);
        m.setGravity(17);
        m.setSingleLine(true);
        r9f.a(m);
        linearLayout.addView(m, h3f.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        ezb.Y(textView2, z3 ? ezb.g(cyb.Fl, rv7.i2) : ezb.M(cyb.Ff), yxbVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? h3f.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : h3f.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        azb g = z3 ? ezb.g(cyb.Fl, rv7.i2) : ezb.M(cyb.Hf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = g.a;
        int i7 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = ezb.P(i6, i7, b, f, yxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        ezb.N(imageView, 5, i6, i7, b, f, yxbVar, P, porterDuffColorFilter).h = mode;
        int i8 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i8, yxbVar), 3, -1);
        azb M2 = ezb.M(i8);
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, M2, yxbVar);
        if (z2) {
            d2 = h3f.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = h3f.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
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
                textView.setText(qy3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
            es4 es4Var = new es4(cyb.Gf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(es4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(qy3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        yxb yxbVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new qdb(cyb.Gf, yxbVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new qdb(cyb.Ff, yxbVar), this.s, this.r.length(), 33);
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
            i2 = ps9.v(16.0f, this.a.getMeasuredWidth(), i2);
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
        textView.setText(hi6.M0(2131751216, null));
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
