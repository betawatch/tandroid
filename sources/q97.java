// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q97 extends bn {
    public final /* synthetic */ s97 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q97(s97 s97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = s97Var;
    }

    @Override // bn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        s97 s97Var = this.a;
        int i6 = s97Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        s97Var.c.set((int) f, zs8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
