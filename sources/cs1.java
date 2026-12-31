// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cs1 extends vz6 {
    public final /* synthetic */ wu1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs1(wu1 wu1Var, jr1 jr1Var, mr1 mr1Var) {
        super(jr1Var, mr1Var);
        this.l = wu1Var;
    }

    @Override // vz6
    public final void e(int i) {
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
