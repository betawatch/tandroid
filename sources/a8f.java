// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a8f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b8f b;

    public /* synthetic */ a8f(b8f b8fVar, byte b) {
        this.a = b;
        this.b = b8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b8f b8fVar = this.b;
        switch (b) {
            case 0:
                z zVar = b8fVar.e;
                if (zVar != null) {
                    zVar.f(b8fVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = b8fVar.e;
                if (zVar2 != null) {
                    zVar2.f(b8fVar.w);
                    break;
                }
                break;
        }
    }
}
