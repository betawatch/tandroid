// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d04 extends fve {
    public final /* synthetic */ nk a;

    public d04(nk nkVar) {
        this.a = nkVar;
    }

    @Override // fve
    public final void a(Throwable th) {
        ((h04) this.a.b).d(th);
    }

    @Override // fve
    public final void b(o9d o9dVar) {
        nk nkVar = this.a;
        nkVar.c = o9dVar;
        nkVar.a = new vj2((o9d) nkVar.c, new bm2((byte) 19), ((h04) nkVar.b).h);
        h04 h04Var = (h04) nkVar.b;
        ArrayList arrayList = new ArrayList();
        h04Var.a.writeLock().lock();
        try {
            h04Var.c = (byte) 1;
            arrayList.addAll(h04Var.b);
            h04Var.b.clear();
            h04Var.a.writeLock().unlock();
            h04Var.d.post(new f04(arrayList, h04Var.c, null));
        } catch (Throwable th) {
            h04Var.a.writeLock().unlock();
            throw th;
        }
    }
}
