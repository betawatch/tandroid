// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u6d extends g8d {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ u6d(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // g8d
    public final void b() {
        switch (this.h) {
            case 0:
                v6d v6dVar = (v6d) ((gba) this.n).b;
                v6dVar.b.b("unlinkToDeath", new Object[0]);
                v6dVar.n.asBinder().unlinkToDeath(v6dVar.k, 0);
                v6dVar.n = null;
                v6dVar.g = false;
                return;
            default:
                synchronized (((v6d) this.n).f) {
                    if (((v6d) this.n).l.get() > 0 && ((v6d) this.n).l.decrementAndGet() > 0) {
                        ((v6d) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    v6d v6dVar2 = (v6d) this.n;
                    if (v6dVar2.n != null) {
                        v6dVar2.b.b("Unbind from service.", new Object[0]);
                        v6d v6dVar3 = (v6d) this.n;
                        v6dVar3.a.unbindService(v6dVar3.m);
                        v6dVar2 = (v6d) this.n;
                        v6dVar2.g = false;
                        v6dVar2.n = null;
                        v6dVar2.m = null;
                    }
                    v6dVar2.e();
                    return;
                }
        }
    }
}
