// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m8b b;

    public /* synthetic */ d8b(m8b m8bVar, byte b) {
        this.a = b;
        this.b = m8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m8b m8bVar = this.b;
        switch (b) {
            case 0:
                msb msbVar = m8bVar.T;
                if (msbVar != null) {
                    m8bVar.T = null;
                    m8bVar.removeView(msbVar);
                    break;
                }
                break;
            default:
                k8b k8bVar = m8bVar.a0;
                if (k8bVar != null) {
                    if (k8bVar.r != null) {
                        MediaController.z().d(m8bVar.a0.r);
                        ud4.H(m8bVar.a).b(m8bVar.a0.b, false);
                        m8bVar.a0.getClass();
                    }
                    m8bVar.a0.a();
                    m8bVar.a0 = null;
                }
                m8bVar.e0.a();
                m8bVar.e0 = null;
                break;
        }
    }
}
