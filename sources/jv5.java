// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jv5 extends v2 {
    public final lv5 d;

    public jv5(lv5 lv5Var, int i) {
        super(lv5Var.size(), i);
        this.d = lv5Var;
    }

    @Override // v2
    public final Object a(int i) {
        return this.d.get(i);
    }
}
