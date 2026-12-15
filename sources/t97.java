// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t97 extends bn {
    public final /* synthetic */ v97 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t97(v97 v97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = v97Var;
    }

    @Override // bn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        v97 v97Var = this.a;
        int i6 = v97Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        v97Var.c.set((int) f, ct8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
