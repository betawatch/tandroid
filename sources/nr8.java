// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nr8 extends dr8 {
    public final TLRPC.Document b;
    public final Object c;

    public nr8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        dc7.T2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = dc7.H4(document) || dc7.b5(document);
        dc7.W2(document, true);
        imageReceiver.a0(au5.b(document), "38_38", bt3.f(document, yle.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // dr8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
