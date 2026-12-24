// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g44 extends n8f {
    public final /* synthetic */ ol a;

    public g44(ol olVar) {
        this.a = olVar;
    }

    @Override // n8f
    public final void a(Throwable th) {
        ((k44) this.a.b).d(th);
    }

    @Override // n8f
    public final void b(qra qraVar) {
        ol olVar = this.a;
        olVar.c = qraVar;
        olVar.a = new ab7((qra) olVar.c, new q6g((byte) 19), ((k44) olVar.b).h);
        k44 k44Var = (k44) olVar.b;
        ArrayList arrayList = new ArrayList();
        k44Var.a.writeLock().lock();
        try {
            k44Var.c = (byte) 1;
            arrayList.addAll(k44Var.b);
            k44Var.b.clear();
            k44Var.a.writeLock().unlock();
            k44Var.d.post(new i44(arrayList, k44Var.c, null));
        } catch (Throwable th) {
            k44Var.a.writeLock().unlock();
            throw th;
        }
    }
}
