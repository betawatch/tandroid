// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3d b;

    public /* synthetic */ m3d(n3d n3dVar, byte b) {
        this.a = b;
        this.b = n3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n3d n3dVar = this.b;
        switch (b) {
            case 0:
                z zVar = n3dVar.e;
                if (zVar != null) {
                    zVar.f(n3dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = n3dVar.e;
                if (zVar2 != null) {
                    zVar2.f(n3dVar.w);
                    break;
                }
                break;
        }
    }
}
