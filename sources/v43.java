// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class v43 implements aw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((gc1) obj2).resumeWith(emcVar);
                break;
        }
        return emcVar;
    }
}
