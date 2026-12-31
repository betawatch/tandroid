// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u8g implements Comparable {
    public final int a;
    public final q8g b;

    public u8g(int i, q8g q8gVar) {
        this.a = i;
        this.b = q8gVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((u8g) obj).a);
    }
}
