// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m77 extends om {
    public final /* synthetic */ o77 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m77(o77 o77Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = o77Var;
    }

    @Override // om, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        o77 o77Var = this.a;
        int i6 = o77Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        o77Var.c.set((int) f, op8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
