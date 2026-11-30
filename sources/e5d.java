// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5d b;

    public /* synthetic */ e5d(f5d f5dVar, byte b) {
        this.a = b;
        this.b = f5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f5d f5dVar = this.b;
        switch (b) {
            case 0:
                z zVar = f5dVar.e;
                if (zVar != null) {
                    zVar.f(f5dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = f5dVar.e;
                if (zVar2 != null) {
                    zVar2.f(f5dVar.w);
                    break;
                }
                break;
        }
    }
}
