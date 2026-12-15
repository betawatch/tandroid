// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ag3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ag3(is4 is4Var, int i) {
        this.a = (is4Var.e & 1) != 0;
        this.b = g37.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ag3 ag3Var = (ag3) obj;
        return as2.a.c(this.b, ag3Var.b).c(this.a, ag3Var.a).e();
    }
}
