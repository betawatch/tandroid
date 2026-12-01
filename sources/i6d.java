// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j6d b;

    public /* synthetic */ i6d(j6d j6dVar, byte b) {
        this.a = b;
        this.b = j6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j6d j6dVar = this.b;
        switch (b) {
            case 0:
                z zVar = j6dVar.e;
                if (zVar != null) {
                    zVar.f(j6dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = j6dVar.e;
                if (zVar2 != null) {
                    zVar2.f(j6dVar.w);
                    break;
                }
                break;
        }
    }
}
