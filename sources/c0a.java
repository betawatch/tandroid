// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class c0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e0a b;

    public /* synthetic */ c0a(e0a e0aVar, byte b) {
        this.a = b;
        this.b = e0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e0a e0aVar = this.b;
        switch (b) {
            case 0:
                e0aVar.o = false;
                e0aVar.l = false;
                break;
            case 1:
                e0aVar.o = false;
                break;
            case 2:
                e0aVar.k();
                break;
            case 3:
                e0aVar.g(false);
                break;
            default:
                if (!e0aVar.o) {
                    e0aVar.o = true;
                    ArrayList arrayList = new ArrayList(e0aVar.j);
                    ak7 a0 = ak7.a0(e0aVar.a);
                    a0.a.b(new ts9(e0aVar, a0, arrayList, (byte) 8));
                    break;
                }
                break;
        }
    }
}
