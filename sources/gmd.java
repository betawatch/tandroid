// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gmd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hmd b;

    public /* synthetic */ gmd(hmd hmdVar, byte b) {
        this.a = b;
        this.b = hmdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hmd hmdVar = this.b;
        switch (b) {
            case 0:
                z zVar = hmdVar.e;
                if (zVar != null) {
                    zVar.f(hmdVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = hmdVar.e;
                if (zVar2 != null) {
                    zVar2.f(hmdVar.w);
                    break;
                }
                break;
        }
    }
}
