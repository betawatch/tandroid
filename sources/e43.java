// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class e43 implements nu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((wb1) obj2).resumeWith(gfcVar);
                break;
        }
        return gfcVar;
    }
}
