// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class p2c extends koc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ q2c c;

    /* JADX WARN: Multi-variable type inference failed */
    public p2c(q2c q2cVar, int i) {
        this.c = q2cVar;
        this.b = i;
    }

    @Override // koc, joc
    public final void a() {
        this.a = true;
    }

    @Override // koc, joc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // joc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
