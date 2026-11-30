// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q23 implements ws4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((xa1) obj2).resumeWith(edcVar);
                break;
        }
        return edcVar;
    }
}
