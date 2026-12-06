// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d87 extends um {
    public final /* synthetic */ f87 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d87(f87 f87Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = f87Var;
    }

    @Override // um, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        f87 f87Var = this.a;
        int i6 = f87Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        f87Var.c.set((int) f, er8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
