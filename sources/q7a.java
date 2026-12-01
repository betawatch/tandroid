// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q7a extends sf0 {
    public final qh2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final w0a y;

    public q7a(Context context, ysb ysbVar) {
        super(context, ysbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new w0a(this, (byte) 12);
        textPaint.setTextSize(gl.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        qh2 qh2Var = new qh2(21, ysbVar, context);
        this.s = qh2Var;
        qh2Var.b(ctb.B5, ctb.j7, ctb.C5);
        qh2Var.setDrawUnchecked(true);
        qh2Var.setDrawBackgroundAsArc(10);
        addView(qh2Var);
        qh2Var.a(false, false);
        qh2Var.setLayoutParams(uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // sf0
    public final int a() {
        return 22;
    }

    @Override // sf0
    public final boolean b() {
        return true;
    }

    @Override // sf0
    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.s;
        if (qh2Var.getVisibility() == 0) {
            qh2Var.a(z, z2);
        }
    }

    @Override // sf0
    public final void d() {
        boolean z = ve6.a0;
        this.d.setLayoutParams(uxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = ve6.a0;
        this.e.setLayoutParams(uxe.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = ve6.a0;
        this.f.setLayoutParams(uxe.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = zw3.o(ve6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new p7a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new p7a(34), 0, 1, 0);
        }
        String i0 = ve6.i0(2131750473, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // sf0
    public int getFullHeight() {
        return 44;
    }
}
