// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ug4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ yg4 h;

    public ug4(yg4 yg4Var, int i, CharSequence charSequence, boolean z) {
        this.h = yg4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        yg4 yg4Var = this.h;
        int ceil = (int) Math.ceil(yh5.h(charSequence, yg4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = yg4Var.N.y(this.a);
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
            i2 = pm.M(-2.0f) + pm.M(10.0f) + Math.max(pm.M(7.333f), (int) Math.ceil(yg4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && yg4Var.n) {
                i3 = pm.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(pm.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = lw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = n57.Q5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
