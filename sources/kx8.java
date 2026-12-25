// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kx8 extends ax8 {
    public final TLRPC.Document b;
    public final Object c;

    public kx8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        qh7.R2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = qh7.F4(document) || qh7.Z4(document);
        qh7.U2(document, true);
        imageReceiver.b0(tz5.b(document), "38_38", fw3.f(document, d7c.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // ax8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
