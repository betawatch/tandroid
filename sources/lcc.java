// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lcc extends b66 {
    public final StringBuilder e;

    public lcc() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // b66
    public final b66 s() {
        b66.t(this.e);
        return this;
    }

    @Override // b66
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
