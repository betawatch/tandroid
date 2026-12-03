// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class n77 extends pm {
    public final /* synthetic */ p77 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n77(p77 p77Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = p77Var;
    }

    @Override // pm, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        p77 p77Var = this.a;
        int i6 = p77Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        p77Var.c.set((int) f, op8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
