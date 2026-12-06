// default package

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jc4 implements LineHeightSpan {
    public final int a;
    public final int b;

    public jc4(Paint.FontMetricsInt fontMetricsInt, int i) {
        this.a = fontMetricsInt.ascent - i;
        this.b = fontMetricsInt.top - i;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (i4 == i3) {
            return;
        }
        int i5 = this.a;
        fontMetricsInt.ascent = i5;
        fontMetricsInt.top = Math.min(this.b, i5);
    }
}
