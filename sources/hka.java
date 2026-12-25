// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hka extends ci0 {
    public final dl2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final kia y;

    public hka(Context context, z6c z6cVar) {
        super(context, z6cVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new kia(this, (byte) 3);
        textPaint.setTextSize(cn.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.s = dl2Var;
        dl2Var.b(d7c.v5, d7c.d7, d7c.w5);
        dl2Var.setDrawUnchecked(true);
        dl2Var.setDrawBackgroundAsArc(10);
        addView(dl2Var);
        dl2Var.a(false, false);
        dl2Var.setLayoutParams(eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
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
        dl2 dl2Var = this.s;
        if (dl2Var.getVisibility() == 0) {
            dl2Var.a(z, z2);
        }
    }

    @Override // ci0
    public final void d() {
        boolean z = uo6.a0;
        this.d.setLayoutParams(eff.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = uo6.a0;
        this.e.setLayoutParams(eff.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = uo6.a0;
        this.f.setLayoutParams(eff.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = s24.p(uo6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new gka(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new gka(34), 0, 1, 0);
        }
        String i0 = uo6.i0(2131750439, tL_help_country.iso2);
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
