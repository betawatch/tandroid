// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pm8 extends fm8 {
    public final TLRPC.Document b;
    public final Object c;

    public pm8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        u87.I2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = u87.u4(document) || u87.N4(document);
        u87.L2(document, true);
        imageReceiver.c0(er5.b(document), "38_38", nr3.f(document, wtb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // fm8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
