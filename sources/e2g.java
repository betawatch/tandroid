// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class e2g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2g b;

    public /* synthetic */ e2g(f2g f2gVar, byte b) {
        this.a = b;
        this.b = f2gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f2g f2gVar = this.b;
        switch (b) {
            case 0:
                z zVar = f2gVar.e;
                if (zVar != null) {
                    zVar.f(f2gVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = f2gVar.e;
                if (zVar2 != null) {
                    zVar2.f(f2gVar.w);
                    break;
                }
                break;
        }
    }
}
