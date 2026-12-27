// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cg7 extends ao {
    public final /* synthetic */ dg7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg7(dg7 dg7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = dg7Var;
    }

    @Override // ao, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        dg7 dg7Var = this.a;
        int i6 = dg7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        dg7Var.c.set((int) f, g09.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
