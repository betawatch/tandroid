// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
