// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class rl0 extends rp6 {
    @Override // rp6
    public final void e(rp6 rp6Var) {
        if (rp6Var instanceof rl0) {
            this.b = rp6Var;
        } else {
            gi6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
