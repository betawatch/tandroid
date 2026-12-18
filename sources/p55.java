// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p55 implements ey3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s55 b;

    public /* synthetic */ p55(s55 s55Var, byte b) {
        this.a = b;
        this.b = s55Var;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        s55 s55Var = this.b;
        switch (b) {
            case 0:
                s55Var.b(f / 1000.0f);
                break;
            default:
                s55Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
