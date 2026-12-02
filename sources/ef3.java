// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
