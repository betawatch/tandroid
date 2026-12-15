// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k2a b;

    public /* synthetic */ i2a(k2a k2aVar, byte b) {
        this.a = b;
        this.b = k2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k2a k2aVar = this.b;
        switch (b) {
            case 0:
                k2aVar.o = false;
                k2aVar.l = false;
                break;
            case 1:
                k2aVar.o = false;
                break;
            case 2:
                k2aVar.k();
                break;
            case 3:
                k2aVar.g(false);
                break;
            default:
                if (!k2aVar.o) {
                    k2aVar.o = true;
                    ArrayList arrayList = new ArrayList(k2aVar.j);
                    zl7 a0 = zl7.a0(k2aVar.a);
                    a0.a.b(new eq9((Object) k2aVar, (Object) a0, (Object) arrayList, (byte) 11));
                    break;
                }
                break;
        }
    }
}
