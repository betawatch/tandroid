// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ql0 extends jq6 {
    @Override // jq6
    public final void e(jq6 jq6Var) {
        if (jq6Var instanceof ql0) {
            this.b = jq6Var;
        } else {
            vi6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
