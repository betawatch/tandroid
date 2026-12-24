// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h73 implements c15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c15
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((zd1) obj2).resumeWith(nucVar);
                break;
        }
        return nucVar;
    }
}
