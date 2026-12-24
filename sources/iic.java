// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class iic extends h6d {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ jic c;

    /* JADX WARN: Multi-variable type inference failed */
    public iic(jic jicVar, int i) {
        this.c = jicVar;
        this.b = i;
    }

    @Override // h6d, g6d
    public final void a() {
        this.a = true;
    }

    @Override // h6d, g6d
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // g6d
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
