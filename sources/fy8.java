// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fy8 extends vx8 {
    public final TLRPC.Document b;
    public final Object c;

    public fy8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        vh7.R2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = vh7.F4(document) || vh7.Z4(document);
        vh7.U2(document, true);
        imageReceiver.b0(oz5.b(document), "38_38", bw3.f(document, ord.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // vx8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
