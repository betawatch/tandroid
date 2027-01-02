// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ur1 extends ox6 {
    public final /* synthetic */ ku1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur1(ku1 ku1Var, a89 a89Var, fr1 fr1Var) {
        super(a89Var, fr1Var);
        this.l = ku1Var;
    }

    @Override // ox6
    public final void h(int i) {
        if (this.l.zb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
