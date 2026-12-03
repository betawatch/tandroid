// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fz3 extends vqe {
    public final /* synthetic */ ak a;

    public fz3(ak akVar) {
        this.a = akVar;
    }

    @Override // vqe
    public final void a(Throwable th) {
        ((jz3) this.a.b).d(th);
    }

    @Override // vqe
    public final void b(gea geaVar) {
        ak akVar = this.a;
        akVar.c = geaVar;
        akVar.a = new aj2((gea) akVar.c, new gl2((byte) 19), ((jz3) akVar.b).h);
        jz3 jz3Var = (jz3) akVar.b;
        ArrayList arrayList = new ArrayList();
        jz3Var.a.writeLock().lock();
        try {
            jz3Var.c = (byte) 1;
            arrayList.addAll(jz3Var.b);
            jz3Var.b.clear();
            jz3Var.a.writeLock().unlock();
            jz3Var.d.post(new hz3(arrayList, jz3Var.c, null));
        } catch (Throwable th) {
            jz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
