// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rad implements Comparable {
    public final int a;
    public final nad b;

    public rad(int i, nad nadVar) {
        this.a = i;
        this.b = nadVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((rad) obj).a);
    }
}
