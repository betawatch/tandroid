// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g5a extends if0 {
    public final xg2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final jz9 y;

    public g5a(Context context, kqb kqbVar) {
        super(context, kqbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new jz9(this, (byte) 10);
        textPaint.setTextSize(gl.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        xg2 xg2Var = new xg2(21, kqbVar, context);
        this.s = xg2Var;
        xg2Var.b(pqb.B5, pqb.j7, pqb.C5);
        xg2Var.setDrawUnchecked(true);
        xg2Var.setDrawBackgroundAsArc(10);
        addView(xg2Var);
        xg2Var.a(false, false);
        xg2Var.setLayoutParams(que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // if0
    public final int a() {
        return 22;
    }

    @Override // if0
    public final boolean b() {
        return true;
    }

    @Override // if0
    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.s;
        if (xg2Var.getVisibility() == 0) {
            xg2Var.a(z, z2);
        }
    }

    @Override // if0
    public final void d() {
        boolean z = sc6.a0;
        this.d.setLayoutParams(que.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = sc6.a0;
        this.e.setLayoutParams(que.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = sc6.a0;
        this.f.setLayoutParams(que.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = yv3.o(sc6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new f5a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new f5a(34), 0, 1, 0);
        }
        String i0 = sc6.i0(2131750473, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // if0
    public int getFullHeight() {
        return 44;
    }
}
