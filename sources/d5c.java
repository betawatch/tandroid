// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d5c extends brc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ e5c c;

    /* JADX WARN: Multi-variable type inference failed */
    public d5c(e5c e5cVar, int i) {
        this.c = e5cVar;
        this.b = i;
    }

    @Override // brc, arc
    public final void a() {
        this.a = true;
    }

    @Override // brc, arc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // arc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
