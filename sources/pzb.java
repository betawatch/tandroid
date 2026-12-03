// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
