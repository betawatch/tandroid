// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class f5f {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof p53) {
            return new p53(h1Var, str);
        }
        if (exc instanceof y35) {
            return new y35(h1Var, str);
        }
        throw new pz4();
    }
}
