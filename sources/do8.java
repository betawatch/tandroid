// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class do8 extends tn8 {
    public final TLRPC.Document b;
    public final Object c;

    public do8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        k97.I2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = k97.u4(document) || k97.N4(document);
        k97.L2(document, true);
        imageReceiver.c0(sr5.b(document), "38_38", sr3.f(document, svb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // tn8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
