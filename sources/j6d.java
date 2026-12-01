// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
