// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cld implements Comparable {
    public final int a;
    public final ykd b;

    public cld(int i, ykd ykdVar) {
        this.a = i;
        this.b = ykdVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((cld) obj).a);
    }
}
