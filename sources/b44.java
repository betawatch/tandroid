// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b44 extends yrg {
    public final /* synthetic */ ml a;

    public b44(ml mlVar) {
        this.a = mlVar;
    }

    @Override // yrg
    public final void a(Throwable th) {
        ((f44) this.a.b).d(th);
    }

    @Override // yrg
    public final void b(t5f t5fVar) {
        ml mlVar = this.a;
        mlVar.c = t5fVar;
        mlVar.a = new sa7((t5f) mlVar.c, new wph((byte) 19), ((f44) mlVar.b).h);
        f44 f44Var = (f44) mlVar.b;
        ArrayList arrayList = new ArrayList();
        f44Var.a.writeLock().lock();
        try {
            f44Var.c = (byte) 1;
            arrayList.addAll(f44Var.b);
            f44Var.b.clear();
            f44Var.a.writeLock().unlock();
            f44Var.d.post(new d44(arrayList, f44Var.c, null));
        } catch (Throwable th) {
            f44Var.a.writeLock().unlock();
            throw th;
        }
    }
}
