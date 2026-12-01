// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n2c extends goc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ o2c c;

    /* JADX WARN: Multi-variable type inference failed */
    public n2c(o2c o2cVar, int i) {
        this.c = o2cVar;
        this.b = i;
    }

    @Override // goc, foc
    public final void a() {
        this.a = true;
    }

    @Override // goc, foc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // foc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
