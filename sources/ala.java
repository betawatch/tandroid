// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ala extends zh0 {
    public final wk2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final yja y;

    public ala(Context context, krd krdVar) {
        super(context, krdVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new yja(this, (byte) 1);
        textPaint.setTextSize(an.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.s = wk2Var;
        wk2Var.b(ord.v5, ord.d7, ord.w5);
        wk2Var.setDrawUnchecked(true);
        wk2Var.setDrawBackgroundAsArc(10);
        addView(wk2Var);
        wk2Var.a(false, false);
        wk2Var.setLayoutParams(tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // zh0
    public final int a() {
        return 22;
    }

    @Override // zh0
    public final boolean b() {
        return true;
    }

    @Override // zh0
    public final void c(boolean z, boolean z2) {
        wk2 wk2Var = this.s;
        if (wk2Var.getVisibility() == 0) {
            wk2Var.a(z, z2);
        }
    }

    @Override // zh0
    public final void d() {
        boolean z = qo6.a0;
        this.d.setLayoutParams(tzg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = qo6.a0;
        this.e.setLayoutParams(tzg.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = qo6.a0;
        this.f.setLayoutParams(tzg.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = p24.p(qo6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new zka(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new zka(34), 0, 1, 0);
        }
        String i0 = qo6.i0(2131750439, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // zh0
    public int getFullHeight() {
        return 44;
    }
}
