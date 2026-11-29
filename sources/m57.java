// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m57 extends hn {
    public final /* synthetic */ o57 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m57(o57 o57Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = o57Var;
    }

    @Override // hn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        o57 o57Var = this.a;
        int i6 = o57Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        o57Var.c.set((int) f, um8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
