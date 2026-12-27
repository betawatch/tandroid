// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a44 extends nqg {
    public final /* synthetic */ ml a;

    public a44(ml mlVar) {
        this.a = mlVar;
    }

    @Override // nqg
    public final void a(Throwable th) {
        ((e44) this.a.b).d(th);
    }

    @Override // nqg
    public final void b(e4f e4fVar) {
        ml mlVar = this.a;
        mlVar.c = e4fVar;
        mlVar.a = new ea7((e4f) mlVar.c, new hoh((byte) 19), ((e44) mlVar.b).h);
        e44 e44Var = (e44) mlVar.b;
        ArrayList arrayList = new ArrayList();
        e44Var.a.writeLock().lock();
        try {
            e44Var.c = (byte) 1;
            arrayList.addAll(e44Var.b);
            e44Var.b.clear();
            e44Var.a.writeLock().unlock();
            e44Var.d.post(new c44(arrayList, e44Var.c, null));
        } catch (Throwable th) {
            e44Var.a.writeLock().unlock();
            throw th;
        }
    }
}
