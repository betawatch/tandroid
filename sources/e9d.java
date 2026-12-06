// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class e9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9d b;

    public /* synthetic */ e9d(f9d f9dVar, byte b) {
        this.a = b;
        this.b = f9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f9d f9dVar = this.b;
        switch (b) {
            case 0:
                z zVar = f9dVar.e;
                if (zVar != null) {
                    zVar.f(f9dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = f9dVar.e;
                if (zVar2 != null) {
                    zVar2.f(f9dVar.w);
                    break;
                }
                break;
        }
    }
}
