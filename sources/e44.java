// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e44 extends j7f {
    public final /* synthetic */ ol a;

    public e44(ol olVar) {
        this.a = olVar;
    }

    @Override // j7f
    public final void a(Throwable th) {
        ((i44) this.a.b).d(th);
    }

    @Override // j7f
    public final void b(qqa qqaVar) {
        ol olVar = this.a;
        olVar.c = qqaVar;
        olVar.a = new la7((qqa) olVar.c, new h5g((byte) 19), ((i44) olVar.b).h);
        i44 i44Var = (i44) olVar.b;
        ArrayList arrayList = new ArrayList();
        i44Var.a.writeLock().lock();
        try {
            i44Var.c = (byte) 1;
            arrayList.addAll(i44Var.b);
            i44Var.b.clear();
            i44Var.a.writeLock().unlock();
            i44Var.d.post(new g44(arrayList, i44Var.c, null));
        } catch (Throwable th) {
            i44Var.a.writeLock().unlock();
            throw th;
        }
    }
}
