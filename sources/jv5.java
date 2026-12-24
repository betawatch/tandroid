// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
