// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh1 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m95 b;

    public /* synthetic */ eh1(m95 m95Var, byte b) {
        this.a = b;
        this.b = m95Var;
    }

    @Override // pie
    public final void run() {
        byte b = this.a;
        m95 m95Var = this.b;
        switch (b) {
            case 0:
                m95Var.flush();
                break;
            default:
                m95Var.b();
                break;
        }
    }
}
