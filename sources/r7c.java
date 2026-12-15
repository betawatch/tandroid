// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r7c extends ltc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ s7c c;

    /* JADX WARN: Multi-variable type inference failed */
    public r7c(s7c s7cVar, int i) {
        this.c = s7cVar;
        this.b = i;
    }

    @Override // ltc, ktc
    public final void a() {
        this.a = true;
    }

    @Override // ltc, ktc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // ktc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
