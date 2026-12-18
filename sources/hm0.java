// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class hm0 extends bv6 {
    @Override // bv6
    public final void e(bv6 bv6Var) {
        if (bv6Var instanceof hm0) {
            this.b = bv6Var;
        } else {
            nn6.k("Parent of block must also be block (can not be inline)");
        }
    }
}
