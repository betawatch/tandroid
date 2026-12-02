// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ea6 {
    public final ba6 a;
    public final gic b = new gic(0.0f);
    public final gic c = new gic(0.0f);
    public final gic d = new gic(0.0f);
    public final gic e = new gic(0.0f);
    public final gic f = new gic(0.0f);
    public final gic g = new gic(0.0f);

    public ea6(fa6 fa6Var, ba6 ba6Var) {
        this.a = ba6Var;
    }

    public final void a(int i, boolean z) {
        gic gicVar = this.c;
        gic gicVar2 = this.b;
        if (z) {
            gicVar2.c = i;
            gicVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            gicVar2.d(i);
            gicVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
