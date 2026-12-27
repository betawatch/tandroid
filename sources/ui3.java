// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ui3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ui3(int i, cx4 cx4Var) {
        this.a = (cx4Var.e & 1) != 0;
        this.b = de9.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ui3 ui3Var = (ui3) obj;
        return au2.a.d(this.b, ui3Var.b).d(this.a, ui3Var.a).f();
    }
}
