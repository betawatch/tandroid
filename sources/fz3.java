// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
