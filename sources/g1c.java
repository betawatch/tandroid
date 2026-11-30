// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g1c extends cnc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ h1c c;

    /* JADX WARN: Multi-variable type inference failed */
    public g1c(h1c h1cVar, int i) {
        this.c = h1cVar;
        this.b = i;
    }

    @Override // cnc, bnc
    public final void a() {
        this.a = true;
    }

    @Override // cnc, bnc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // bnc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
