// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ixf implements Comparable {
    public final int a;
    public final exf b;

    public ixf(int i, exf exfVar) {
        this.a = i;
        this.b = exfVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((ixf) obj).a);
    }
}
