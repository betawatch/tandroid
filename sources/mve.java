// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mve extends yjf {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ nve c;

    /* JADX WARN: Multi-variable type inference failed */
    public mve(nve nveVar, int i) {
        this.c = nveVar;
        this.b = i;
    }

    @Override // yjf, xjf
    public final void a() {
        this.a = true;
    }

    @Override // yjf, xjf
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // xjf
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
