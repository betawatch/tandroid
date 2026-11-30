// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s47 extends gm {
    public final /* synthetic */ u47 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s47(u47 u47Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = u47Var;
    }

    @Override // gm, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        u47 u47Var = this.a;
        int i6 = u47Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        u47Var.c.set((int) f, km8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
