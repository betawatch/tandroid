// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h97 extends bn {
    public final /* synthetic */ j97 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h97(j97 j97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = j97Var;
    }

    @Override // bn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        j97 j97Var = this.a;
        int i6 = j97Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        j97Var.c.set((int) f, js8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
