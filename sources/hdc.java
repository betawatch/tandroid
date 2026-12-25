// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hdc extends g76 {
    public final StringBuilder e;

    public hdc() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // g76
    public final g76 s() {
        g76.t(this.e);
        return this;
    }

    @Override // g76
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
