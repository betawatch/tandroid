// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class aq6 implements o97 {
    public o97[] a;

    @Override // o97
    public final ta9 a(Class cls) {
        for (o97 o97Var : this.a) {
            if (o97Var.b(cls)) {
                return o97Var.a(cls);
            }
        }
        odc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // o97
    public final boolean b(Class cls) {
        for (o97 o97Var : this.a) {
            if (o97Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
