// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b4c extends w06 {
    public final StringBuilder e;

    public b4c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // w06
    public final w06 s() {
        w06.t(this.e);
        return this;
    }

    @Override // w06
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
