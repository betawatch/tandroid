// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6d b;

    public /* synthetic */ j6d(k6d k6dVar, byte b) {
        this.a = b;
        this.b = k6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k6d k6dVar = this.b;
        switch (b) {
            case 0:
                z zVar = k6dVar.e;
                if (zVar != null) {
                    zVar.f(k6dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = k6dVar.e;
                if (zVar2 != null) {
                    zVar2.f(k6dVar.w);
                    break;
                }
                break;
        }
    }
}
