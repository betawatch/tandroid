// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class laa extends qg0 {
    public final mi2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final mw9 y;

    public laa(Context context, ewb ewbVar) {
        super(context, ewbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new mw9(this, (byte) 22);
        textPaint.setTextSize(am.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        mi2 mi2Var = new mi2(21, ewbVar, context);
        this.s = mi2Var;
        mi2Var.b(jwb.B5, jwb.j7, jwb.C5);
        mi2Var.setDrawUnchecked(true);
        mi2Var.setDrawBackgroundAsArc(10);
        addView(mi2Var);
        mi2Var.a(false, false);
        mi2Var.setLayoutParams(b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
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
        mi2 mi2Var = this.s;
        if (mi2Var.getVisibility() == 0) {
            mi2Var.a(z, z2);
        }
    }

    @Override // qg0
    public final void d() {
        boolean z = jh6.a0;
        this.d.setLayoutParams(b1f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = jh6.a0;
        this.e.setLayoutParams(b1f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = jh6.a0;
        this.f.setLayoutParams(b1f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = ay3.o(jh6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new kaa(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new kaa(34), 0, 1, 0);
        }
        String i0 = jh6.i0(2131750475, tL_help_country.iso2);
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
