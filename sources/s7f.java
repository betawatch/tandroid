// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class s7f {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof s63) {
            return new s63(h1Var, str);
        }
        if (exc instanceof c55) {
            return new c55(h1Var, str);
        }
        throw new u05();
    }
}
