// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pm8 extends fm8 {
    public final TLRPC.Document b;
    public final Object c;

    public pm8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        t87.H2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = t87.t4(document) || t87.M4(document);
        t87.K2(document, true);
        imageReceiver.c0(dr5.b(document), "38_38", mr3.f(document, xtb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // fm8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
