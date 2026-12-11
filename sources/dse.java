// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class dse {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof y33) {
            return new y33(i1Var, str);
        }
        if (exc instanceof ez4) {
            return new ez4(i1Var, str);
        }
        throw new vu4();
    }
}
