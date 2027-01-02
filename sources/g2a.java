// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g2a extends zg0 {
    public final cg2 s;
    public ujd w;
    public final TextPaint x;
    public final j1a y;

    public g2a(Context context, ave aveVar) {
        super(context, aveVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new j1a(this, (byte) 2);
        textPaint.setTextSize(pm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        cg2 cg2Var = new cg2(21, aveVar, context);
        this.s = cg2Var;
        cg2Var.b(eve.v5, eve.d7, eve.w5);
        cg2Var.setDrawUnchecked(true);
        cg2Var.setDrawBackgroundAsArc(10);
        addView(cg2Var);
        cg2Var.a(false, false);
        cg2Var.setLayoutParams(f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // zg0
    public final int a() {
        return 22;
    }

    @Override // zg0
    public final boolean b() {
        return true;
    }

    @Override // zg0
    public final void c(boolean z, boolean z2) {
        cg2 cg2Var = this.s;
        if (cg2Var.getVisibility() == 0) {
            cg2Var.a(z, z2);
        }
    }

    @Override // zg0
    public final void d() {
        boolean z = md6.a0;
        this.d.setLayoutParams(f2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = md6.a0;
        this.e.setLayoutParams(f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = md6.a0;
        this.f.setLayoutParams(f2i.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        ujd ujdVar = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = lw3.p(md6.E0(ujdVar.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new f2a(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new f2a(34), 0, 1, 0);
        }
        String i0 = md6.i0(2131750439, ujdVar.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = ujdVar.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public ujd getCountry() {
        return this.w;
    }

    @Override // zg0
    public int getFullHeight() {
        return 44;
    }
}
