// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class lue {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof l43) {
            return new l43(i1Var, str);
        }
        if (exc instanceof xz4) {
            return new xz4(i1Var, str);
        }
        throw new ov4();
    }
}
