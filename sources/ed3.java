// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ed3 extends kd3 implements Comparable {
    public final int e;
    public final int f;

    public ed3(int i, l8f l8fVar, int i2, hd3 hd3Var, int i3) {
        super(i, l8fVar, i2);
        this.e = s98.c(i3, hd3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override // kd3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((ed3) obj).f);
    }
}
