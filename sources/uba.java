// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uba extends qg0 {
    public final yi2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final jv9 y;

    public uba(Context context, ayb aybVar) {
        super(context, aybVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new jv9(this, (byte) 25);
        textPaint.setTextSize(bm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        yi2 yi2Var = new yi2(21, aybVar, context);
        this.s = yi2Var;
        yi2Var.b(eyb.v5, eyb.d7, eyb.w5);
        yi2Var.setDrawUnchecked(true);
        yi2Var.setDrawBackgroundAsArc(10);
        addView(yi2Var);
        yi2Var.a(false, false);
        yi2Var.setLayoutParams(j3f.d(24, 24.0f, (ii6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // qg0
    public final int a() {
        return 22;
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    @Override // qg0
    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.s;
        if (yi2Var.getVisibility() == 0) {
            yi2Var.a(z, z2);
        }
    }

    @Override // qg0
    public final void d() {
        boolean z = ii6.a0;
        this.d.setLayoutParams(j3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = ii6.a0;
        this.e.setLayoutParams(j3f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = ii6.a0;
        this.f.setLayoutParams(j3f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = ry3.p(ii6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new tba(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new tba(34), 0, 1, 0);
        }
        String i0 = ii6.i0(2131750475, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // qg0
    public int getFullHeight() {
        return 44;
    }
}
