// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class t6c extends j16 {
    public final StringBuilder e;

    public t6c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // j16
    public final j16 s() {
        j16.t(this.e);
        return this;
    }

    @Override // j16
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
