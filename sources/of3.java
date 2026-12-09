// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class of3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public of3(ur4 ur4Var, int i) {
        this.a = (ur4Var.e & 1) != 0;
        this.b = j07.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        of3 of3Var = (of3) obj;
        return pr2.a.c(this.b, of3Var.b).c(this.a, of3Var.a).e();
    }
}
