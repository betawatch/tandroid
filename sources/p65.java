// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p65 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s65 b;

    public /* synthetic */ p65(s65 s65Var, byte b) {
        this.a = b;
        this.b = s65Var;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
        byte b = this.a;
        s65 s65Var = this.b;
        switch (b) {
            case 0:
                s65Var.b(f / 1000.0f);
                break;
            default:
                s65Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
