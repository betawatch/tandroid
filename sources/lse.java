// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lse extends bgf {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ mse c;

    /* JADX WARN: Multi-variable type inference failed */
    public lse(mse mseVar, int i) {
        this.c = mseVar;
        this.b = i;
    }

    @Override // bgf, agf
    public final void a() {
        this.a = true;
    }

    @Override // bgf, agf
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // agf
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
