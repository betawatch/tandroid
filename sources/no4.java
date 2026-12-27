// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class no4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ ro4 h;

    public no4(ro4 ro4Var, int i, CharSequence charSequence, boolean z) {
        this.h = ro4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        ro4 ro4Var = this.h;
        int ceil = (int) Math.ceil(ls5.h(charSequence, ro4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = ro4Var.N.r(this.a);
            if (i < 0) {
                i = 0;
            }
            if (z) {
                this.d = i;
            }
        } else {
            i = this.d;
        }
        if (i > 0) {
            i2 = an.M(-2.0f) + an.M(10.0f) + Math.max(an.M(7.333f), (int) Math.ceil(ro4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && ro4Var.n) {
                i3 = an.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(an.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = o24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = hh7.O5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
