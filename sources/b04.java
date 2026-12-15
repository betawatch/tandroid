// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b04 extends vue {
    public final /* synthetic */ nk a;

    public b04(nk nkVar) {
        this.a = nkVar;
    }

    @Override // vue
    public final void a(Throwable th) {
        ((f04) this.a.b).d(th);
    }

    @Override // vue
    public final void b(f9d f9dVar) {
        nk nkVar = this.a;
        nkVar.c = f9dVar;
        nkVar.a = new vj2((f9d) nkVar.c, new bm2((byte) 19), ((f04) nkVar.b).h);
        f04 f04Var = (f04) nkVar.b;
        ArrayList arrayList = new ArrayList();
        f04Var.a.writeLock().lock();
        try {
            f04Var.c = (byte) 1;
            arrayList.addAll(f04Var.b);
            f04Var.b.clear();
            f04Var.a.writeLock().unlock();
            f04Var.d.post(new d04(arrayList, f04Var.c, null));
        } catch (Throwable th) {
            f04Var.a.writeLock().unlock();
            throw th;
        }
    }
}
