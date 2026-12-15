// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ned extends zfd {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ned(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // zfd
    public final void b() {
        switch (this.h) {
            case 0:
                oed oedVar = (oed) ((tha) this.n).b;
                oedVar.b.b("unlinkToDeath", new Object[0]);
                oedVar.n.asBinder().unlinkToDeath(oedVar.k, 0);
                oedVar.n = null;
                oedVar.g = false;
                return;
            default:
                synchronized (((oed) this.n).f) {
                    if (((oed) this.n).l.get() > 0 && ((oed) this.n).l.decrementAndGet() > 0) {
                        ((oed) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    oed oedVar2 = (oed) this.n;
                    if (oedVar2.n != null) {
                        oedVar2.b.b("Unbind from service.", new Object[0]);
                        oed oedVar3 = (oed) this.n;
                        oedVar3.a.unbindService(oedVar3.m);
                        oedVar2 = (oed) this.n;
                        oedVar2.g = false;
                        oedVar2.n = null;
                        oedVar2.m = null;
                    }
                    oedVar2.e();
                    return;
                }
        }
    }
}
