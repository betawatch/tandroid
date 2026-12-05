// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class nre {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof p33) {
            return new p33(i1Var, str);
        }
        if (exc instanceof wy4) {
            return new wy4(i1Var, str);
        }
        throw new ou4();
    }
}
