// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i3c extends fpc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ j3c c;

    /* JADX WARN: Multi-variable type inference failed */
    public i3c(j3c j3cVar, int i) {
        this.c = j3cVar;
        this.b = i;
    }

    @Override // fpc, epc
    public final void a() {
        this.a = true;
    }

    @Override // fpc, epc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // epc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
