// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
