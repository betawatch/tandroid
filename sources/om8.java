// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class om8 extends em8 {
    public final TLRPC.Document b;
    public final Object c;

    public om8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        s87.H2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = s87.t4(document) || s87.M4(document);
        s87.K2(document, true);
        imageReceiver.c0(cr5.b(document), "38_38", mr3.f(document, wtb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // em8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
