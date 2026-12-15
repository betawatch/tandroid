// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class rl0 extends up6 {
    @Override // up6
    public final void e(up6 up6Var) {
        if (up6Var instanceof rl0) {
            this.b = up6Var;
        } else {
            ji6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
