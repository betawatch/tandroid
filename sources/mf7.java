// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mf7 extends cn {
    public final /* synthetic */ of7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf7(of7 of7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = of7Var;
    }

    @Override // cn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        of7 of7Var = this.a;
        int i6 = of7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        of7Var.c.set((int) f, wz8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
