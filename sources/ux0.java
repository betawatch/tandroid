// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux0 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o04 b;

    public /* synthetic */ ux0(o04 o04Var, byte b) {
        this.a = b;
        this.b = o04Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        o04 o04Var = this.b;
        switch (b) {
            case 0:
                an.x1(o04Var);
                an.i3((Runnable) obj, 80L);
                break;
            default:
                o04Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
