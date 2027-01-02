// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt1 implements ag7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rt1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ag7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dsb dsbVar = (dsb) obj;
                ku1 ku1Var = ((wt1) obj2).a;
                if (i > 0 && ku1Var.getParentActivity() != null && ku1Var.fragmentView != null) {
                    d41.b0(ku1Var).m(n57.X3(dsbVar) ? c41.K : c41.M, i, 0, 0, ku1Var.Na).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((yb2) obj).run();
                break;
        }
    }
}
