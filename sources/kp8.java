// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kp8 extends ap8 {
    public final TLRPC.Document b;
    public final Object c;

    public kp8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        pa7.I2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = pa7.u4(document) || pa7.N4(document);
        pa7.L2(document, true);
        imageReceiver.c0(ws5.b(document), "38_38", vr3.f(document, nwb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // ap8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
