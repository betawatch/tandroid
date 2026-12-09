// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k1a b;

    public /* synthetic */ i1a(k1a k1aVar, byte b) {
        this.a = b;
        this.b = k1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k1a k1aVar = this.b;
        switch (b) {
            case 0:
                k1aVar.o = false;
                k1aVar.l = false;
                break;
            case 1:
                k1aVar.o = false;
                break;
            case 2:
                k1aVar.k();
                break;
            case 3:
                k1aVar.g(false);
                break;
            default:
                if (!k1aVar.o) {
                    k1aVar.o = true;
                    ArrayList arrayList = new ArrayList(k1aVar.j);
                    ml7 a0 = ml7.a0(k1aVar.a);
                    a0.a.b(new zt9(k1aVar, a0, arrayList, (byte) 8));
                    break;
                }
                break;
        }
    }
}
