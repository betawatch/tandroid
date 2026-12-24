// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rec extends j76 {
    public final StringBuilder e;

    public rec() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // j76
    public final j76 s() {
        j76.t(this.e);
        return this;
    }

    @Override // j76
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
