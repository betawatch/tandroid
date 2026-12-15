// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tad implements Comparable {
    public final int a;
    public final pad b;

    public tad(int i, pad padVar) {
        this.a = i;
        this.b = padVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((tad) obj).a);
    }
}
