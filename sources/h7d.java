// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i7d b;

    public /* synthetic */ h7d(i7d i7dVar, byte b) {
        this.a = b;
        this.b = i7dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i7d i7dVar = this.b;
        switch (b) {
            case 0:
                z zVar = i7dVar.e;
                if (zVar != null) {
                    zVar.f(i7dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = i7dVar.e;
                if (zVar2 != null) {
                    zVar2.f(i7dVar.w);
                    break;
                }
                break;
        }
    }
}
