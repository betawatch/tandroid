// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sca extends gh0 {
    public final ki2 s;
    public nbd w;
    public final TextPaint x;
    public final l8a y;

    public sca(Context context, ule uleVar) {
        super(context, uleVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new l8a(this, (byte) 6);
        textPaint.setTextSize(nm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.s = ki2Var;
        ki2Var.b(yle.v5, yle.d7, yle.w5);
        ki2Var.setDrawUnchecked(true);
        ki2Var.setDrawBackgroundAsArc(10);
        addView(ki2Var);
        ki2Var.a(false, false);
        ki2Var.setLayoutParams(euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // gh0
    public final int a() {
        return 22;
    }

    @Override // gh0
    public final boolean b() {
        return true;
    }

    @Override // gh0
    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.s;
        if (ki2Var.getVisibility() == 0) {
            ki2Var.a(z, z2);
        }
    }

    @Override // gh0
    public final void d() {
        boolean z = fj6.a0;
        this.d.setLayoutParams(euh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = fj6.a0;
        this.e.setLayoutParams(euh.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = fj6.a0;
        this.f.setLayoutParams(euh.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        nbd nbdVar = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = oz3.p(fj6.E0(nbdVar.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new rca(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new rca(34), 0, 1, 0);
        }
        String i0 = fj6.i0(2131750439, nbdVar.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = nbdVar.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public nbd getCountry() {
        return this.w;
    }

    @Override // gh0
    public int getFullHeight() {
        return 44;
    }
}
