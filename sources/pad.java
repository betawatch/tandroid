// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pad extends bcd {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ pad(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // bcd
    public final void b() {
        switch (this.h) {
            case 0:
                qad qadVar = (qad) ((gea) this.n).b;
                qadVar.b.b("unlinkToDeath", new Object[0]);
                qadVar.n.asBinder().unlinkToDeath(qadVar.k, 0);
                qadVar.n = null;
                qadVar.g = false;
                return;
            default:
                synchronized (((qad) this.n).f) {
                    if (((qad) this.n).l.get() > 0 && ((qad) this.n).l.decrementAndGet() > 0) {
                        ((qad) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    qad qadVar2 = (qad) this.n;
                    if (qadVar2.n != null) {
                        qadVar2.b.b("Unbind from service.", new Object[0]);
                        qad qadVar3 = (qad) this.n;
                        qadVar3.a.unbindService(qadVar3.m);
                        qadVar2 = (qad) this.n;
                        qadVar2.g = false;
                        qadVar2.n = null;
                        qadVar2.m = null;
                    }
                    qadVar2.e();
                    return;
                }
        }
    }
}
