// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m2d implements Comparable {
    public final int a;
    public final i2d b;

    public m2d(int i, i2d i2dVar) {
        this.a = i;
        this.b = i2dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((m2d) obj).a);
    }
}
