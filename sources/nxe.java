// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class nxe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof h43) {
            return new h43(i1Var, str);
        }
        if (exc instanceof b05) {
            return new b05(i1Var, str);
        }
        throw new tv4();
    }
}
