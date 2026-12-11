// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class n8d implements Comparable {
    public final int a;
    public final j8d b;

    public n8d(int i, j8d j8dVar) {
        this.a = i;
        this.b = j8dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((n8d) obj).a);
    }
}
