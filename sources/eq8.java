// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class eq8 extends up8 {
    public final TLRPC.Document b;
    public final Object c;

    public eq8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        bb7.J2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = bb7.v4(document) || bb7.P4(document);
        bb7.M2(document, true);
        imageReceiver.c0(tt5.b(document), "38_38", ls3.f(document, eyb.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // up8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
