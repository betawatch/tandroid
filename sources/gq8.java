// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gq8 extends wp8 {
    public final TLRPC.Document b;
    public final Object c;

    public gq8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        db7.J2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = db7.v4(document) || db7.P4(document);
        db7.M2(document, true);
        imageReceiver.c0(vt5.b(document), "38_38", ls3.f(document, gyb.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // wp8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
