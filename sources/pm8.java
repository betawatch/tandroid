// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
