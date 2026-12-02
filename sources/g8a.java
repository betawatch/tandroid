// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g8a extends fg0 {
    public final di2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final f1a y;

    public g8a(Context context, stb stbVar) {
        super(context, stbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new f1a(this, (byte) 13);
        textPaint.setTextSize(ol.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        di2 di2Var = new di2(21, stbVar, context);
        this.s = di2Var;
        di2Var.b(xtb.B5, xtb.j7, xtb.C5);
        di2Var.setDrawUnchecked(true);
        di2Var.setDrawBackgroundAsArc(10);
        addView(di2Var);
        di2Var.a(false, false);
        di2Var.setLayoutParams(tye.d(24, 24.0f, (pf6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // fg0
    public final int a() {
        return 22;
    }

    @Override // fg0
    public final boolean b() {
        return true;
    }

    @Override // fg0
    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.s;
        if (di2Var.getVisibility() == 0) {
            di2Var.a(z, z2);
        }
    }

    @Override // fg0
    public final void d() {
        boolean z = pf6.a0;
        this.d.setLayoutParams(tye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = pf6.a0;
        this.e.setLayoutParams(tye.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = pf6.a0;
        this.f.setLayoutParams(tye.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = sx3.o(pf6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new f8a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new f8a(34), 0, 1, 0);
        }
        String i0 = pf6.i0(2131750473, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // fg0
    public int getFullHeight() {
        return 44;
    }
}
