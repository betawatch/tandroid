// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r5c extends krc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ s5c c;

    /* JADX WARN: Multi-variable type inference failed */
    public r5c(s5c s5cVar, int i) {
        this.c = s5cVar;
        this.b = i;
    }

    @Override // krc, jrc
    public final void a() {
        this.a = true;
    }

    @Override // krc, jrc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // jrc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
