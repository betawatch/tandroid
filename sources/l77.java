// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l77 extends om {
    public final /* synthetic */ n77 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l77(n77 n77Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = n77Var;
    }

    @Override // om, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        n77 n77Var = this.a;
        int i6 = n77Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        n77Var.c.set((int) f, np8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
