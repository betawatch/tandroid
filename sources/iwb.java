// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iwb extends jv5 {
    public final StringBuilder e;

    public iwb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // jv5
    public final jv5 s() {
        jv5.t(this.e);
        return this;
    }

    @Override // jv5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
