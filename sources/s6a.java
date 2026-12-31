// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s6a extends ah0 {
    public final xg2 s;
    public qjd w;
    public final TextPaint x;
    public final d5a y;

    public s6a(Context context, wue wueVar) {
        super(context, wueVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new d5a(this, (byte) 3);
        textPaint.setTextSize(pm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.s = xg2Var;
        xg2Var.b(ave.v5, ave.d7, ave.w5);
        xg2Var.setDrawUnchecked(true);
        xg2Var.setDrawBackgroundAsArc(10);
        addView(xg2Var);
        xg2Var.a(false, false);
        xg2Var.setLayoutParams(g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // ah0
    public final int a() {
        return 22;
    }

    @Override // ah0
    public final boolean b() {
        return true;
    }

    @Override // ah0
    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.s;
        if (xg2Var.getVisibility() == 0) {
            xg2Var.a(z, z2);
        }
    }

    @Override // ah0
    public final void d() {
        boolean z = rf6.a0;
        this.d.setLayoutParams(g2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = rf6.a0;
        this.e.setLayoutParams(g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = rf6.a0;
        this.f.setLayoutParams(g2i.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        qjd qjdVar = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = wx3.p(rf6.E0(qjdVar.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new r6a(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new r6a(34), 0, 1, 0);
        }
        String i0 = rf6.i0(2131750439, qjdVar.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = qjdVar.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public qjd getCountry() {
        return this.w;
    }

    @Override // ah0
    public int getFullHeight() {
        return 44;
    }
}
