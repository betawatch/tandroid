// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class i94 {
    public final l9c a;
    public final int[] b;

    public i94(l9c l9cVar, int... iArr) {
        if (iArr.length == 0) {
            vnd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = l9cVar;
        this.b = iArr;
    }
}
