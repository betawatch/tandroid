// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m4f extends asf {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ n4f c;

    /* JADX WARN: Multi-variable type inference failed */
    public m4f(n4f n4fVar, int i) {
        this.c = n4fVar;
        this.b = i;
    }

    @Override // asf, zrf
    public final void a() {
        this.a = true;
    }

    @Override // asf, zrf
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // zrf
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
