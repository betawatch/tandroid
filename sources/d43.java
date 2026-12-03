// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class d43 implements lu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((vb1) obj2).resumeWith(ffcVar);
                break;
        }
        return ffcVar;
    }
}
