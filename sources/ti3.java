// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ti3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ti3(int i, bx4 bx4Var) {
        this.a = (bx4Var.e & 1) != 0;
        this.b = dd9.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ti3 ti3Var = (ti3) obj;
        return zt2.a.d(this.b, ti3Var.b).d(this.a, ti3Var.a).f();
    }
}
