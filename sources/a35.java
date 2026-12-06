// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class a35 {
    public static final a35 b = new a35(-1);
    public final int a;

    public a35(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            eg6.i("height must be positive or -1");
            throw null;
        }
    }
}
