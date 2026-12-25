// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kg7 extends co {
    public final /* synthetic */ mg7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg7(mg7 mg7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = mg7Var;
    }

    @Override // co, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        mg7 mg7Var = this.a;
        int i6 = mg7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        mg7Var.c.set((int) f, k09.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
