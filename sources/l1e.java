// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l1e extends npe {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ m1e c;

    /* JADX WARN: Multi-variable type inference failed */
    public l1e(m1e m1eVar, int i) {
        this.c = m1eVar;
        this.b = i;
    }

    @Override // npe, mpe
    public final void a() {
        this.a = true;
    }

    @Override // npe, mpe
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // mpe
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
