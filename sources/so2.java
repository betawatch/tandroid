// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class so2 extends uo2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wo2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so2(wo2 wo2Var, byte b) {
        super(wo2Var);
        this.f = b;
        this.h = wo2Var;
    }

    @Override // uo2
    public final Object a(int i) {
        byte b = this.f;
        wo2 wo2Var = this.h;
        switch (b) {
            case 0:
                return wo2Var.g(i);
            case 1:
                return new vo2(wo2Var, i);
            default:
                return wo2Var.l(i);
        }
    }
}
