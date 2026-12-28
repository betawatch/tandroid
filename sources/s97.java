// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s97 extends nn {
    public final /* synthetic */ t97 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s97(t97 t97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = t97Var;
    }

    @Override // nn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        t97 t97Var = this.a;
        int i6 = t97Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        t97Var.c.set((int) f, vs8.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
