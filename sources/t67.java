// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t67 extends gm {
    public final /* synthetic */ v67 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t67(v67 v67Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = v67Var;
    }

    @Override // gm, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        v67 v67Var = this.a;
        int i6 = v67Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        v67Var.c.set((int) f, yo8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
