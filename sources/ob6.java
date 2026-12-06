// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ob6 {
    public final lb6 a;
    public final xkc b = new xkc(0.0f);
    public final xkc c = new xkc(0.0f);
    public final xkc d = new xkc(0.0f);
    public final xkc e = new xkc(0.0f);
    public final xkc f = new xkc(0.0f);
    public final xkc g = new xkc(0.0f);

    public ob6(pb6 pb6Var, lb6 lb6Var) {
        this.a = lb6Var;
    }

    public final void a(int i, boolean z) {
        xkc xkcVar = this.c;
        xkc xkcVar2 = this.b;
        if (z) {
            xkcVar2.c = i;
            xkcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            xkcVar2.d(i);
            xkcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
