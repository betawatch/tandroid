// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class i5d implements Comparable {
    public final int a;
    public final e5d b;

    public i5d(int i, e5d e5dVar) {
        this.a = i;
        this.b = e5dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((i5d) obj).a);
    }
}
