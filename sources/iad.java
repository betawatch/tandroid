// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iad implements Comparable {
    public final int a;
    public final ead b;

    public iad(int i, ead eadVar) {
        this.a = i;
        this.b = eadVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((iad) obj).a);
    }
}
