// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pzb extends gy5 {
    public final StringBuilder e;

    public pzb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // gy5
    public final gy5 s() {
        gy5.t(this.e);
        return this;
    }

    @Override // gy5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
