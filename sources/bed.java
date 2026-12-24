// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
