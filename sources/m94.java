// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m94 {
    public final fac a;
    public final int[] b;

    public m94(fac facVar, int... iArr) {
        if (iArr.length == 0) {
            ood.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = facVar;
        this.b = iArr;
    }
}
