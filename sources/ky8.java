// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ky8 extends ay8 {
    public final TLRPC.Document b;
    public final Object c;

    public ky8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        fi7.R2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = fi7.F4(document) || fi7.Z4(document);
        fi7.U2(document, true);
        imageReceiver.b0(xz5.b(document), "38_38", hw3.f(document, l8c.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // ay8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
