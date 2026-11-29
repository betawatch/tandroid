// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class swb extends ew5 {
    public final StringBuilder e;

    public swb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // ew5
    public final ew5 s() {
        ew5.t(this.e);
        return this;
    }

    @Override // ew5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
