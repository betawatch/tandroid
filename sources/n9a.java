// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n9a extends gg0 {
    public final di2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final ax9 y;

    public n9a(Context context, hvb hvbVar) {
        super(context, hvbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new ax9(this, (byte) 18);
        textPaint.setTextSize(pl.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        di2 di2Var = new di2(21, hvbVar, context);
        this.s = di2Var;
        di2Var.b(lvb.B5, lvb.j7, lvb.C5);
        di2Var.setDrawUnchecked(true);
        di2Var.setDrawBackgroundAsArc(10);
        addView(di2Var);
        di2Var.a(false, false);
        di2Var.setLayoutParams(j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // gg0
    public final int a() {
        return 22;
    }

    @Override // gg0
    public final boolean b() {
        return true;
    }

    @Override // gg0
    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.s;
        if (di2Var.getVisibility() == 0) {
            di2Var.a(z, z2);
        }
    }

    @Override // gg0
    public final void d() {
        boolean z = ag6.a0;
        this.d.setLayoutParams(j0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = ag6.a0;
        this.e.setLayoutParams(j0f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = ag6.a0;
        this.f.setLayoutParams(j0f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = ux3.o(ag6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new m9a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new m9a(34), 0, 1, 0);
        }
        String i0 = ag6.i0(2131750473, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // gg0
    public int getFullHeight() {
        return 44;
    }
}
