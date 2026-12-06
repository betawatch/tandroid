// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lz3 extends qse {
    public final /* synthetic */ hk a;

    public lz3(hk hkVar) {
        this.a = hkVar;
    }

    @Override // qse
    public final void a(Throwable th) {
        ((pz3) this.a.b).d(th);
    }

    @Override // qse
    public final void b(zfa zfaVar) {
        hk hkVar = this.a;
        hkVar.c = zfaVar;
        hkVar.a = new fj2((zfa) hkVar.c, new ll2((byte) 19), ((pz3) hkVar.b).h);
        pz3 pz3Var = (pz3) hkVar.b;
        ArrayList arrayList = new ArrayList();
        pz3Var.a.writeLock().lock();
        try {
            pz3Var.c = (byte) 1;
            arrayList.addAll(pz3Var.b);
            pz3Var.b.clear();
            pz3Var.a.writeLock().unlock();
            pz3Var.d.post(new nz3(arrayList, pz3Var.c, null));
        } catch (Throwable th) {
            pz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
