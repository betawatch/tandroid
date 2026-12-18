// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d63 implements xz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((ad1) obj2).resumeWith(fscVar);
                break;
        }
        return fscVar;
    }
}
