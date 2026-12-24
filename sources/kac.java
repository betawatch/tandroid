// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kac extends wwc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ lac c;

    /* JADX WARN: Multi-variable type inference failed */
    public kac(lac lacVar, int i) {
        this.c = lacVar;
        this.b = i;
    }

    @Override // wwc, vwc
    public final void a() {
        this.a = true;
    }

    @Override // wwc, vwc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // vwc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
