// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ff3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ff3(er4 er4Var, int i) {
        this.a = (er4Var.e & 1) != 0;
        this.b = x07.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ff3 ff3Var = (ff3) obj;
        return gr2.a.c(this.b, ff3Var.b).c(this.a, ff3Var.a).e();
    }
}
