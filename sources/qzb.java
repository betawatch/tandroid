// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qzb extends fy5 {
    public final StringBuilder e;

    public qzb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // fy5
    public final fy5 s() {
        fy5.t(this.e);
        return this;
    }

    @Override // fy5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
