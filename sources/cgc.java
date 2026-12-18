// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cgc extends x3d {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ dgc c;

    /* JADX WARN: Multi-variable type inference failed */
    public cgc(dgc dgcVar, int i) {
        this.c = dgcVar;
        this.b = i;
    }

    @Override // x3d, w3d
    public final void a() {
        this.a = true;
    }

    @Override // x3d, w3d
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // w3d
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
