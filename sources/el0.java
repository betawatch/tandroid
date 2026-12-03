// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class el0 extends xm6 {
    @Override // xm6
    public final void e(xm6 xm6Var) {
        if (xm6Var instanceof el0) {
            this.b = xm6Var;
        } else {
            nf6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
