// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class hk0 extends hl6 {
    @Override // hl6
    public final void e(hl6 hl6Var) {
        if (hl6Var instanceof hk0) {
            this.b = hl6Var;
        } else {
            wd6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
