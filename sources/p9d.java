// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q9d b;

    public /* synthetic */ p9d(q9d q9dVar, byte b) {
        this.a = b;
        this.b = q9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q9d q9dVar = this.b;
        switch (b) {
            case 0:
                z zVar = q9dVar.e;
                if (zVar != null) {
                    zVar.f(q9dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = q9dVar.e;
                if (zVar2 != null) {
                    zVar2.f(q9dVar.w);
                    break;
                }
                break;
        }
    }
}
