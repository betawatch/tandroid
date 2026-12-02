// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
