// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class en0 extends ew6 {
    @Override // ew6
    public final void e(ew6 ew6Var) {
        if (ew6Var instanceof en0) {
            this.b = ew6Var;
        } else {
            po6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
