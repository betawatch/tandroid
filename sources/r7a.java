// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class r7a extends sf0 {
    public final qh2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final n0a y;

    public r7a(Context context, atb atbVar) {
        super(context, atbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new n0a(this, (byte) 14);
        textPaint.setTextSize(gl.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        qh2 qh2Var = new qh2(21, atbVar, context);
        this.s = qh2Var;
        qh2Var.b(etb.B5, etb.j7, etb.C5);
        qh2Var.setDrawUnchecked(true);
        qh2Var.setDrawBackgroundAsArc(10);
        addView(qh2Var);
        qh2Var.a(false, false);
        qh2Var.setLayoutParams(vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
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
        boolean z = ue6.a0;
        this.d.setLayoutParams(vxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = ue6.a0;
        this.e.setLayoutParams(vxe.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = ue6.a0;
        this.f.setLayoutParams(vxe.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = yw3.o(ue6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new q7a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new q7a(34), 0, 1, 0);
        }
        String i0 = ue6.i0(2131750473, tL_help_country.iso2);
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
