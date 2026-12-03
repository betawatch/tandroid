// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ef3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ef3(dr4 dr4Var, int i) {
        this.a = (dr4Var.e & 1) != 0;
        this.b = ny6.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ef3 ef3Var = (ef3) obj;
        return fr2.a.c(this.b, ef3Var.b).c(this.a, ef3Var.a).e();
    }
}
