// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n6a extends if0 {
    public final yg2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final q0a y;

    public n6a(Context context, trb trbVar) {
        super(context, trbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new q0a(this, (byte) 10);
        textPaint.setTextSize(hl.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        yg2 yg2Var = new yg2(21, trbVar, context);
        this.s = yg2Var;
        yg2Var.b(xrb.B5, xrb.j7, xrb.C5);
        yg2Var.setDrawUnchecked(true);
        yg2Var.setDrawBackgroundAsArc(10);
        addView(yg2Var);
        yg2Var.a(false, false);
        yg2Var.setLayoutParams(rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // if0
    public final int a() {
        return 22;
    }

    @Override // if0
    public final boolean b() {
        return true;
    }

    @Override // if0
    public final void c(boolean z, boolean z2) {
        yg2 yg2Var = this.s;
        if (yg2Var.getVisibility() == 0) {
            yg2Var.a(z, z2);
        }
    }

    @Override // if0
    public final void d() {
        boolean z = xd6.a0;
        this.d.setLayoutParams(rwe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = xd6.a0;
        this.e.setLayoutParams(rwe.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = xd6.a0;
        this.f.setLayoutParams(rwe.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = bw3.o(xd6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new m6a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new m6a(34), 0, 1, 0);
        }
        String i0 = xd6.i0(2131750473, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // if0
    public int getFullHeight() {
        return 44;
    }
}
