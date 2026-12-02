// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class sk0 extends em6 {
    @Override // em6
    public final void e(em6 em6Var) {
        if (em6Var instanceof sk0) {
            this.b = em6Var;
        } else {
            te6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
