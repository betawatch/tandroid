// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gz3 extends vqe {
    public final /* synthetic */ bk a;

    public gz3(bk bkVar) {
        this.a = bkVar;
    }

    @Override // vqe
    public final void a(Throwable th) {
        ((kz3) this.a.b).d(th);
    }

    @Override // vqe
    public final void b(hea heaVar) {
        bk bkVar = this.a;
        bkVar.c = heaVar;
        bkVar.a = new bj2((hea) bkVar.c, new hl2((byte) 19), ((kz3) bkVar.b).h);
        kz3 kz3Var = (kz3) bkVar.b;
        ArrayList arrayList = new ArrayList();
        kz3Var.a.writeLock().lock();
        try {
            kz3Var.c = (byte) 1;
            arrayList.addAll(kz3Var.b);
            kz3Var.b.clear();
            kz3Var.a.writeLock().unlock();
            kz3Var.d.post(new iz3(arrayList, kz3Var.c, null));
        } catch (Throwable th) {
            kz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
