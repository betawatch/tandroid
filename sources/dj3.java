// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dj3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public dj3(int i, ix4 ix4Var) {
        this.a = (ix4Var.e & 1) != 0;
        this.b = dg9.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        dj3 dj3Var = (dj3) obj;
        return iu2.a.d(this.b, dj3Var.b).d(this.a, dj3Var.a).f();
    }
}
