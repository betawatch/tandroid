// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class i3c extends fpc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ j3c c;

    /* JADX WARN: Multi-variable type inference failed */
    public i3c(j3c j3cVar, int i) {
        this.c = j3cVar;
        this.b = i;
    }

    @Override // fpc, epc
    public final void a() {
        this.a = true;
    }

    @Override // fpc, epc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // epc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
