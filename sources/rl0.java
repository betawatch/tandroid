// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rl0 extends pp6 {
    @Override // pp6
    public final void e(pp6 pp6Var) {
        if (pp6Var instanceof rl0) {
            this.b = pp6Var;
        } else {
            ei6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
