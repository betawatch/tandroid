// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r9f extends dbf {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ r9f(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // dbf
    public final void b() {
        switch (this.h) {
            case 0:
                s9f s9fVar = (s9f) ((gqa) this.n).b;
                s9fVar.b.b("unlinkToDeath", new Object[0]);
                s9fVar.n.asBinder().unlinkToDeath(s9fVar.k, 0);
                s9fVar.n = null;
                s9fVar.g = false;
                return;
            default:
                synchronized (((s9f) this.n).f) {
                    if (((s9f) this.n).l.get() > 0 && ((s9f) this.n).l.decrementAndGet() > 0) {
                        ((s9f) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    s9f s9fVar2 = (s9f) this.n;
                    if (s9fVar2.n != null) {
                        s9fVar2.b.b("Unbind from service.", new Object[0]);
                        s9f s9fVar3 = (s9f) this.n;
                        s9fVar3.a.unbindService(s9fVar3.m);
                        s9fVar2 = (s9f) this.n;
                        s9fVar2.g = false;
                        s9fVar2.n = null;
                        s9fVar2.m = null;
                    }
                    s9fVar2.e();
                    return;
                }
        }
    }
}
