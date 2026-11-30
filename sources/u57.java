// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u57 extends hm {
    public final /* synthetic */ w57 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u57(w57 w57Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = w57Var;
    }

    @Override // hm, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        w57 w57Var = this.a;
        int i6 = w57Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        w57Var.c.set((int) f, tn8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
