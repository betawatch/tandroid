// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e04 extends jve {
    public final /* synthetic */ nk a;

    public e04(nk nkVar) {
        this.a = nkVar;
    }

    @Override // jve
    public final void a(Throwable th) {
        ((i04) this.a.b).d(th);
    }

    @Override // jve
    public final void b(s9d s9dVar) {
        nk nkVar = this.a;
        nkVar.c = s9dVar;
        nkVar.a = new vj2((s9d) nkVar.c, new bm2((byte) 19), ((i04) nkVar.b).h);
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
