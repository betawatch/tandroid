// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h3c extends epc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ i3c c;

    /* JADX WARN: Multi-variable type inference failed */
    public h3c(i3c i3cVar, int i) {
        this.c = i3cVar;
        this.b = i;
    }

    @Override // epc, dpc
    public final void a() {
        this.a = true;
    }

    @Override // epc, dpc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // dpc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
