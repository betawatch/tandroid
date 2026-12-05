// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class fl0 extends jn6 {
    @Override // jn6
    public final void e(jn6 jn6Var) {
        if (jn6Var instanceof fl0) {
            this.b = jn6Var;
        } else {
            zf6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
