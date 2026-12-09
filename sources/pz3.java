// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pz3 extends jte {
    public final /* synthetic */ nk a;

    public pz3(nk nkVar) {
        this.a = nkVar;
    }

    @Override // jte
    public final void a(Throwable th) {
        ((tz3) this.a.b).d(th);
    }

    @Override // jte
    public final void b(t7d t7dVar) {
        nk nkVar = this.a;
        nkVar.c = t7dVar;
        nkVar.a = new jj2((t7d) nkVar.c, new pl2((byte) 19), ((tz3) nkVar.b).h);
        tz3 tz3Var = (tz3) nkVar.b;
        ArrayList arrayList = new ArrayList();
        tz3Var.a.writeLock().lock();
        try {
            tz3Var.c = (byte) 1;
            arrayList.addAll(tz3Var.b);
            tz3Var.b.clear();
            tz3Var.a.writeLock().unlock();
            tz3Var.d.post(new rz3(arrayList, tz3Var.c, null));
        } catch (Throwable th) {
            tz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
