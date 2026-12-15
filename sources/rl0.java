// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class rl0 extends sp6 {
    @Override // sp6
    public final void e(sp6 sp6Var) {
        if (sp6Var instanceof rl0) {
            this.b = sp6Var;
        } else {
            hi6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
