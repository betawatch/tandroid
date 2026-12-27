// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fx8 extends vw8 {
    public final TLRPC.Document b;
    public final Object c;

    public fx8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        hh7.R2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = hh7.F4(document) || hh7.Z4(document);
        hh7.U2(document, true);
        imageReceiver.b0(mz5.b(document), "38_38", aw3.f(document, fqd.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // vw8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
