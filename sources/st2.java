// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class st2 extends ut2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wt2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ st2(wt2 wt2Var, byte b) {
        super(wt2Var);
        this.f = b;
        this.h = wt2Var;
    }

    @Override // ut2
    public final Object a(int i) {
        byte b = this.f;
        wt2 wt2Var = this.h;
        switch (b) {
            case 0:
                return wt2Var.g(i);
            case 1:
                return new vt2(wt2Var, i);
            default:
                return wt2Var.l(i);
        }
    }
}
