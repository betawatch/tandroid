// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qg7 extends ao {
    public final /* synthetic */ rg7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg7(rg7 rg7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = rg7Var;
    }

    @Override // ao, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        rg7 rg7Var = this.a;
        int i6 = rg7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        rg7Var.c.set((int) f, g19.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
