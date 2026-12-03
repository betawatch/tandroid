// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7d b;

    public /* synthetic */ i7d(j7d j7dVar, byte b) {
        this.a = b;
        this.b = j7dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j7d j7dVar = this.b;
        switch (b) {
            case 0:
                z zVar = j7dVar.e;
                if (zVar != null) {
                    zVar.f(j7dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = j7dVar.e;
                if (zVar2 != null) {
                    zVar2.f(j7dVar.w);
                    break;
                }
                break;
        }
    }
}
