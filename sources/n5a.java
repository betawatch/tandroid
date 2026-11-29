// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n5a extends ig0 {
    public final vh2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final xy9 y;

    public n5a(Context context, wqb wqbVar) {
        super(context, wqbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new xy9(this, (byte) 11);
        textPaint.setTextSize(hm.L(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.s = vh2Var;
        vh2Var.b(brb.B5, brb.j7, brb.C5);
        vh2Var.setDrawUnchecked(true);
        vh2Var.setDrawBackgroundAsArc(10);
        addView(vh2Var);
        vh2Var.a(false, false);
        vh2Var.setLayoutParams(dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // ig0
    public final int a() {
        return 22;
    }

    @Override // ig0
    public final boolean b() {
        return true;
    }

    @Override // ig0
    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.s;
        if (vh2Var.getVisibility() == 0) {
            vh2Var.a(z, z2);
        }
    }

    @Override // ig0
    public final void d() {
        boolean z = nd6.a0;
        this.d.setLayoutParams(dve.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = nd6.a0;
        this.e.setLayoutParams(dve.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = nd6.a0;
        this.f.setLayoutParams(dve.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = uw3.o(nd6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new m5a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new m5a(34), 0, 1, 0);
        }
        String i0 = nd6.i0(2131750449, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // ig0
    public int getFullHeight() {
        return 44;
    }
}
