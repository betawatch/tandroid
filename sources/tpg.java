// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class tpg {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof j63) {
            return new j63(h1Var, str);
        }
        if (exc instanceof w45) {
            return new w45(h1Var, str);
        }
        throw new n05();
    }
}
