// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class i4f extends csf {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ j4f c;

    /* JADX WARN: Multi-variable type inference failed */
    public i4f(j4f j4fVar, int i) {
        this.c = j4fVar;
        this.b = i;
    }

    @Override // csf, bsf
    public final void a() {
        this.a = true;
    }

    @Override // csf, bsf
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // bsf
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
