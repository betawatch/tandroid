// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lj8 extends bj8 {
    public final TLRPC.Document b;
    public final Object c;

    public lj8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        y57.H2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = y57.t4(document) || y57.M4(document);
        y57.K2(document, true);
        imageReceiver.c0(io5.b(document), "38_38", vp3.f(document, pqb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // bj8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
