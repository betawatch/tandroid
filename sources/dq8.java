// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dq8 extends tp8 {
    public final TLRPC.Document b;
    public final Object c;

    public dq8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        ab7.J2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = ab7.v4(document) || ab7.P4(document);
        ab7.M2(document, true);
        imageReceiver.c0(st5.b(document), "38_38", ks3.f(document, cyb.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // tp8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
