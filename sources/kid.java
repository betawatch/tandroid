// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kid extends wjd {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ kid(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // wjd
    public final void b() {
        switch (this.h) {
            case 0:
                lid lidVar = (lid) ((vja) this.n).b;
                lidVar.b.b("unlinkToDeath", new Object[0]);
                lidVar.n.asBinder().unlinkToDeath(lidVar.k, 0);
                lidVar.n = null;
                lidVar.g = false;
                return;
            default:
                synchronized (((lid) this.n).f) {
                    if (((lid) this.n).l.get() > 0 && ((lid) this.n).l.decrementAndGet() > 0) {
                        ((lid) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    lid lidVar2 = (lid) this.n;
                    if (lidVar2.n != null) {
                        lidVar2.b.b("Unbind from service.", new Object[0]);
                        lid lidVar3 = (lid) this.n;
                        lidVar3.a.unbindService(lidVar3.m);
                        lidVar2 = (lid) this.n;
                        lidVar2.g = false;
                        lidVar2.n = null;
                        lidVar2.m = null;
                    }
                    lidVar2.e();
                    return;
                }
        }
    }
}
