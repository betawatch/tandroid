// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class afd extends mgd {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ afd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // mgd
    public final void b() {
        switch (this.h) {
            case 0:
                bfd bfdVar = (bfd) ((zha) this.n).b;
                bfdVar.b.b("unlinkToDeath", new Object[0]);
                bfdVar.n.asBinder().unlinkToDeath(bfdVar.k, 0);
                bfdVar.n = null;
                bfdVar.g = false;
                return;
            default:
                synchronized (((bfd) this.n).f) {
                    if (((bfd) this.n).l.get() > 0 && ((bfd) this.n).l.decrementAndGet() > 0) {
                        ((bfd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    bfd bfdVar2 = (bfd) this.n;
                    if (bfdVar2.n != null) {
                        bfdVar2.b.b("Unbind from service.", new Object[0]);
                        bfd bfdVar3 = (bfd) this.n;
                        bfdVar3.a.unbindService(bfdVar3.m);
                        bfdVar2 = (bfd) this.n;
                        bfdVar2.g = false;
                        bfdVar2.n = null;
                        bfdVar2.m = null;
                    }
                    bfdVar2.e();
                    return;
                }
        }
    }
}
