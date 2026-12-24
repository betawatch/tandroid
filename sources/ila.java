// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ila extends ci0 {
    public final fl2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final fka y;

    public ila(Context context, h8c h8cVar) {
        super(context, h8cVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new fka(this, (byte) 1);
        textPaint.setTextSize(cn.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        fl2 fl2Var = new fl2(21, h8cVar, context);
        this.s = fl2Var;
        fl2Var.b(l8c.v5, l8c.d7, l8c.w5);
        fl2Var.setDrawUnchecked(true);
        fl2Var.setDrawBackgroundAsArc(10);
        addView(fl2Var);
        fl2Var.a(false, false);
        fl2Var.setLayoutParams(mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // ci0
    public final int a() {
        return 22;
    }

    @Override // ci0
    public final boolean b() {
        return true;
    }

    @Override // ci0
    public final void c(boolean z, boolean z2) {
        fl2 fl2Var = this.s;
        if (fl2Var.getVisibility() == 0) {
            fl2Var.a(z, z2);
        }
    }

    @Override // ci0
    public final void d() {
        boolean z = xo6.a0;
        this.d.setLayoutParams(mgf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = xo6.a0;
        this.e.setLayoutParams(mgf.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = xo6.a0;
        this.f.setLayoutParams(mgf.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = u24.p(xo6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new hla(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new hla(34), 0, 1, 0);
        }
        String i0 = xo6.i0(2131750439, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // ci0
    public int getFullHeight() {
        return 44;
    }
}
