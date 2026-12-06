// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c8d implements Comparable {
    public final int a;
    public final y7d b;

    public c8d(int i, y7d y7dVar) {
        this.a = i;
        this.b = y7dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((c8d) obj).a);
    }
}
