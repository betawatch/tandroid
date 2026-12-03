// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
