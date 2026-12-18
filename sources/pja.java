// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pja extends bh0 {
    public final ck2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final w0a y;

    public pja(Context context, f6c f6cVar) {
        super(context, f6cVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new w0a(this, (byte) 27);
        textPaint.setTextSize(cm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.s = ck2Var;
        ck2Var.b(j6c.v5, j6c.d7, j6c.w5);
        ck2Var.setDrawUnchecked(true);
        ck2Var.setDrawBackgroundAsArc(10);
        addView(ck2Var);
        ck2Var.a(false, false);
        ck2Var.setLayoutParams(zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // bh0
    public final int a() {
        return 22;
    }

    @Override // bh0
    public final boolean b() {
        return true;
    }

    @Override // bh0
    public final void c(boolean z, boolean z2) {
        ck2 ck2Var = this.s;
        if (ck2Var.getVisibility() == 0) {
            ck2Var.a(z, z2);
        }
    }

    @Override // bh0
    public final void d() {
        boolean z = on6.a0;
        this.d.setLayoutParams(zdf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = on6.a0;
        this.e.setLayoutParams(zdf.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = on6.a0;
        this.f.setLayoutParams(zdf.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = m14.p(on6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new oja(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new oja(34), 0, 1, 0);
        }
        String i0 = on6.i0(2131750475, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // bh0
    public int getFullHeight() {
        return 44;
    }
}
