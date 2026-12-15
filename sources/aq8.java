// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aq8 extends qp8 {
    public final TLRPC.Document b;
    public final Object c;

    public aq8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        xa7.J2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = xa7.v4(document) || xa7.P4(document);
        xa7.M2(document, true);
        imageReceiver.c0(qt5.b(document), "38_38", is3.f(document, vxb.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // qp8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
