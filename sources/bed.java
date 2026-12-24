// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bed implements Comparable {
    public final int a;
    public final xdd b;

    public bed(int i, xdd xddVar) {
        this.a = i;
        this.b = xddVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((bed) obj).a);
    }
}
