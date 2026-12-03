// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class g6d implements Comparable {
    public final int a;
    public final c6d b;

    public g6d(int i, c6d c6dVar) {
        this.a = i;
        this.b = c6dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((g6d) obj).a);
    }
}
