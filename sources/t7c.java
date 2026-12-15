// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t7c extends ntc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ u7c c;

    /* JADX WARN: Multi-variable type inference failed */
    public t7c(u7c u7cVar, int i) {
        this.c = u7cVar;
        this.b = i;
    }

    @Override // ntc, mtc
    public final void a() {
        this.a = true;
    }

    @Override // ntc, mtc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // mtc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
