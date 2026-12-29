// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c1g implements Comparable {
    public final int a;
    public final y0g b;

    public c1g(int i, y0g y0gVar) {
        this.a = i;
        this.b = y0gVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((c1g) obj).a);
    }
}
