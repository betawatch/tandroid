// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ly3 extends xpe {
    public final /* synthetic */ sj a;

    public ly3(sj sjVar) {
        this.a = sjVar;
    }

    @Override // xpe
    public final void a(Throwable th) {
        ((py3) this.a.b).d(th);
    }

    @Override // xpe
    public final void b(sda sdaVar) {
        sj sjVar = this.a;
        sjVar.c = sdaVar;
        sjVar.a = new ni2((sda) sjVar.c, new tk2((byte) 19), ((py3) sjVar.b).h);
        py3 py3Var = (py3) sjVar.b;
        ArrayList arrayList = new ArrayList();
        py3Var.a.writeLock().lock();
        try {
            py3Var.c = (byte) 1;
            arrayList.addAll(py3Var.b);
            py3Var.b.clear();
            py3Var.a.writeLock().unlock();
            py3Var.d.post(new ny3(arrayList, py3Var.c, null));
        } catch (Throwable th) {
            py3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
