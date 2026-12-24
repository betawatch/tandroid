// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rnd implements Comparable {
    public final int a;
    public final nnd b;

    public rnd(int i, nnd nndVar) {
        this.a = i;
        this.b = nndVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((rnd) obj).a);
    }
}
