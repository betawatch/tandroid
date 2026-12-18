// default package

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qg4 implements LineHeightSpan {
    public final int a;
    public final int b;

    public qg4(Paint.FontMetricsInt fontMetricsInt, int i) {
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
