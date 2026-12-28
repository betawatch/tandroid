// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q1g extends c3g {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ q1g(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // c3g
    public final void b() {
        switch (this.h) {
            case 0:
                r1g r1gVar = (r1g) ((cha) this.n).b;
                r1gVar.b.b("unlinkToDeath", new Object[0]);
                r1gVar.n.asBinder().unlinkToDeath(r1gVar.k, 0);
                r1gVar.n = null;
                r1gVar.g = false;
                return;
            default:
                synchronized (((r1g) this.n).f) {
                    if (((r1g) this.n).l.get() > 0 && ((r1g) this.n).l.decrementAndGet() > 0) {
                        ((r1g) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    r1g r1gVar2 = (r1g) this.n;
                    if (r1gVar2.n != null) {
                        r1gVar2.b.b("Unbind from service.", new Object[0]);
                        r1g r1gVar3 = (r1g) this.n;
                        r1gVar3.a.unbindService(r1gVar3.m);
                        r1gVar2 = (r1g) this.n;
                        r1gVar2.g = false;
                        r1gVar2.n = null;
                        r1gVar2.m = null;
                    }
                    r1gVar2.e();
                    return;
                }
        }
    }
}
