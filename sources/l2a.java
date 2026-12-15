// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class l2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n2a b;

    public /* synthetic */ l2a(n2a n2aVar, byte b) {
        this.a = b;
        this.b = n2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                n2aVar.o = false;
                n2aVar.l = false;
                break;
            case 1:
                n2aVar.o = false;
                break;
            case 2:
                n2aVar.k();
                break;
            case 3:
                n2aVar.g(false);
                break;
            default:
                if (!n2aVar.o) {
                    n2aVar.o = true;
                    ArrayList arrayList = new ArrayList(n2aVar.j);
                    cm7 a0 = cm7.a0(n2aVar.a);
                    a0.a.b(new hq9((Object) n2aVar, (Object) a0, (Object) arrayList, (byte) 11));
                    break;
                }
                break;
        }
    }
}
