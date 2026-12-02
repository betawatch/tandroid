// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class s67 extends gm {
    public final /* synthetic */ u67 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s67(u67 u67Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = u67Var;
    }

    @Override // gm, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        u67 u67Var = this.a;
        int i6 = u67Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        u67Var.c.set((int) f, zo8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
