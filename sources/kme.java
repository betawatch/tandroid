// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class kme {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof y23) {
            return new y23(i1Var, str);
        }
        if (exc instanceof ww4) {
            return new ww4(i1Var, str);
        }
        throw new ps4();
    }
}
