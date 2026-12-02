// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class le3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public le3(jq4 jq4Var, int i) {
        this.a = (jq4Var.e & 1) != 0;
        this.b = rw6.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        le3 le3Var = (le3) obj;
        return sq2.a.c(this.b, le3Var.b).c(this.a, le3Var.a).e();
    }
}
