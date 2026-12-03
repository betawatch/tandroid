// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
