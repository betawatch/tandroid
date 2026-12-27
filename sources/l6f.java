// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m6f b;

    public /* synthetic */ l6f(m6f m6fVar, byte b) {
        this.a = b;
        this.b = m6fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m6f m6fVar = this.b;
        switch (b) {
            case 0:
                z zVar = m6fVar.e;
                if (zVar != null) {
                    zVar.f(m6fVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = m6fVar.e;
                if (zVar2 != null) {
                    zVar2.f(m6fVar.w);
                    break;
                }
                break;
        }
    }
}
