// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j0c extends fmc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ k0c c;

    /* JADX WARN: Multi-variable type inference failed */
    public j0c(k0c k0cVar, int i) {
        this.c = k0cVar;
        this.b = i;
    }

    @Override // fmc, emc
    public final void a() {
        this.a = true;
    }

    @Override // fmc, emc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // emc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
