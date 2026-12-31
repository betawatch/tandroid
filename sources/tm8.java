// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tm8 extends jm8 {
    public final TLRPC.Document b;
    public final Object c;

    public tm8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        z77.T2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = z77.H4(document) || z77.b5(document);
        z77.W2(document, true);
        imageReceiver.a0(tq5.c(document), "38_38", lr3.f(document, ave.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // jm8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
