// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class my3 extends wpe {
    public final /* synthetic */ sj a;

    public my3(sj sjVar) {
        this.a = sjVar;
    }

    @Override // wpe
    public final void a(Throwable th) {
        ((qy3) this.a.b).d(th);
    }

    @Override // wpe
    public final void b(rda rdaVar) {
        sj sjVar = this.a;
        sjVar.c = rdaVar;
        sjVar.a = new ni2((rda) sjVar.c, new tk2((byte) 19), ((qy3) sjVar.b).h);
        qy3 qy3Var = (qy3) sjVar.b;
        ArrayList arrayList = new ArrayList();
        qy3Var.a.writeLock().lock();
        try {
            qy3Var.c = (byte) 1;
            arrayList.addAll(qy3Var.b);
            qy3Var.b.clear();
            qy3Var.a.writeLock().unlock();
            qy3Var.d.post(new oy3(arrayList, qy3Var.c, null));
        } catch (Throwable th) {
            qy3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
