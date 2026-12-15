// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class e04 extends hve {
    public final /* synthetic */ nk a;

    public e04(nk nkVar) {
        this.a = nkVar;
    }

    @Override // hve
    public final void a(Throwable th) {
        ((i04) this.a.b).d(th);
    }

    @Override // hve
    public final void b(q9d q9dVar) {
        nk nkVar = this.a;
        nkVar.c = q9dVar;
        nkVar.a = new vj2((q9d) nkVar.c, new bm2((byte) 19), ((i04) nkVar.b).h);
        i04 i04Var = (i04) nkVar.b;
        ArrayList arrayList = new ArrayList();
        i04Var.a.writeLock().lock();
        try {
            i04Var.c = (byte) 1;
            arrayList.addAll(i04Var.b);
            i04Var.b.clear();
            i04Var.a.writeLock().unlock();
            i04Var.d.post(new g04(arrayList, i04Var.c, null));
        } catch (Throwable th) {
            i04Var.a.writeLock().unlock();
            throw th;
        }
    }
}
