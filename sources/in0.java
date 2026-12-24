// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class in0 extends lw6 {
    @Override // lw6
    public final void e(lw6 lw6Var) {
        if (lw6Var instanceof in0) {
            this.b = lw6Var;
        } else {
            wo6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
