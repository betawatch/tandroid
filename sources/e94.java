// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e94 {
    public final f9c a;
    public final int[] b;

    public e94(f9c f9cVar, int... iArr) {
        if (iArr.length == 0) {
            qnd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = f9cVar;
        this.b = iArr;
    }
}
