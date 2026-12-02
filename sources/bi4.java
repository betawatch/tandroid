// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bi4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ fi4 h;

    public bi4(fi4 fi4Var, int i, CharSequence charSequence, boolean z) {
        this.h = fi4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        fi4 fi4Var = this.h;
        int ceil = (int) Math.ceil(kj5.h(charSequence, fi4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = fi4Var.K.u(this.a);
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
            i2 = gl.M(-2.0f) + gl.M(10.0f) + Math.max(gl.M(7.333f), (int) Math.ceil(fi4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && fi4Var.n) {
                i3 = gl.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(gl.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = yw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = z77.A5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
