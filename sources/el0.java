// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class el0 extends ym6 {
    @Override // ym6
    public final void e(ym6 ym6Var) {
        if (ym6Var instanceof el0) {
            this.b = ym6Var;
        } else {
            of6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
