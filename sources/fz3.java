// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fz3 extends wqe {
    public final /* synthetic */ ak a;

    public fz3(ak akVar) {
        this.a = akVar;
    }

    @Override // wqe
    public final void a(Throwable th) {
        ((jz3) this.a.b).d(th);
    }

    @Override // wqe
    public final void b(hea heaVar) {
        ak akVar = this.a;
        akVar.c = heaVar;
        akVar.a = new aj2((hea) akVar.c, new gl2((byte) 19), ((jz3) akVar.b).h);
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
