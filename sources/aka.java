// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aka extends zh0 {
    public final vk2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final xia y;

    public aka(Context context, bqd bqdVar) {
        super(context, bqdVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new xia(this, (byte) 1);
        textPaint.setTextSize(an.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        vk2 vk2Var = new vk2(21, bqdVar, context);
        this.s = vk2Var;
        vk2Var.b(fqd.v5, fqd.d7, fqd.w5);
        vk2Var.setDrawUnchecked(true);
        vk2Var.setDrawBackgroundAsArc(10);
        addView(vk2Var);
        vk2Var.a(false, false);
        vk2Var.setLayoutParams(hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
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
        vk2 vk2Var = this.s;
        if (vk2Var.getVisibility() == 0) {
            vk2Var.a(z, z2);
        }
    }

    @Override // zh0
    public final void d() {
        boolean z = oo6.a0;
        this.d.setLayoutParams(hyg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = oo6.a0;
        this.e.setLayoutParams(hyg.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = oo6.a0;
        this.f.setLayoutParams(hyg.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = o24.p(oo6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new zja(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new zja(34), 0, 1, 0);
        }
        String i0 = oo6.i0(2131750439, tL_help_country.iso2);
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
