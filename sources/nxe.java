// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
