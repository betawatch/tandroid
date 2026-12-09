// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class au5 extends v2 {
    public final cu5 d;

    public au5(cu5 cu5Var, int i) {
        super(cu5Var.size(), i);
        this.d = cu5Var;
    }

    @Override // v2
    public final Object a(int i) {
        return this.d.get(i);
    }
}
