// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uk8 extends kk8 {
    public final TLRPC.Document b;
    public final Object c;

    public uk8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        a77.H2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = a77.t4(document) || a77.M4(document);
        a77.K2(document, true);
        imageReceiver.c0(mp5.b(document), "38_38", yp3.f(document, xrb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // kk8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
