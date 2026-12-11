// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ap8 extends qo8 {
    public final TLRPC.Document b;
    public final Object c;

    public ap8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        ca7.I2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = ca7.u4(document) || ca7.N4(document);
        ca7.L2(document, true);
        imageReceiver.c0(vs5.b(document), "38_38", ur3.f(document, jwb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // qo8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
