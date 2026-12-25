// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ba5 implements w3d {
    public int a;
    public final /* synthetic */ d74 b;
    public final /* synthetic */ ia5 c;

    public ba5(ia5 ia5Var, d74 d74Var) {
        this.c = ia5Var;
        this.b = d74Var;
        this.a = d74Var.getScrollX();
    }

    @Override // w3d
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // w3d
    public final void c(int i) {
        this.c.g++;
    }

    @Override // w3d
    public final void a(int i) {
    }
}
