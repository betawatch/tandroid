// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ql0 extends vo6 {
    @Override // vo6
    public final void e(vo6 vo6Var) {
        if (vo6Var instanceof ql0) {
            this.b = vo6Var;
        } else {
            jh6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
