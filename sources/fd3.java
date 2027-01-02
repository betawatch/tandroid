// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fd3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public fd3(int i, wo4 wo4Var) {
        this.a = (wo4Var.e & 1) != 0;
        this.b = s98.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fd3 fd3Var = (fd3) obj;
        return ap2.a.d(this.b, fd3Var.b).d(this.a, fd3Var.a).f();
    }
}
