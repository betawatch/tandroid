// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d4d implements Comparable {
    public final int a;
    public final z3d b;

    public d4d(int i, z3d z3dVar) {
        this.a = i;
        this.b = z3dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((d4d) obj).a);
    }
}
