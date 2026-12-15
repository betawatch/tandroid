// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class f2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h2a b;

    public /* synthetic */ f2a(h2a h2aVar, byte b) {
        this.a = b;
        this.b = h2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h2a h2aVar = this.b;
        switch (b) {
            case 0:
                h2aVar.o = false;
                h2aVar.l = false;
                break;
            case 1:
                h2aVar.o = false;
                break;
            case 2:
                h2aVar.k();
                break;
            case 3:
                h2aVar.g(false);
                break;
            default:
                if (!h2aVar.o) {
                    h2aVar.o = true;
                    ArrayList arrayList = new ArrayList(h2aVar.j);
                    wl7 a0 = wl7.a0(h2aVar.a);
                    a0.a.b(new aq9((Object) h2aVar, (Object) a0, (Object) arrayList, (byte) 11));
                    break;
                }
                break;
        }
    }
}
