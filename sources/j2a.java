// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l2a b;

    public /* synthetic */ j2a(l2a l2aVar, byte b) {
        this.a = b;
        this.b = l2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l2a l2aVar = this.b;
        switch (b) {
            case 0:
                l2aVar.o = false;
                l2aVar.l = false;
                break;
            case 1:
                l2aVar.o = false;
                break;
            case 2:
                l2aVar.k();
                break;
            case 3:
                l2aVar.g(false);
                break;
            default:
                if (!l2aVar.o) {
                    l2aVar.o = true;
                    ArrayList arrayList = new ArrayList(l2aVar.j);
                    am7 a0 = am7.a0(l2aVar.a);
                    a0.a.b(new fq9((Object) l2aVar, (Object) a0, (Object) arrayList, (byte) 11));
                    break;
                }
                break;
        }
    }
}
