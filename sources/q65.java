// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q65 implements gz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t65 b;

    public /* synthetic */ q65(t65 t65Var, byte b) {
        this.a = b;
        this.b = t65Var;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.b(f / 1000.0f);
                break;
            default:
                t65Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
