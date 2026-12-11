// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a2c extends xz5 {
    public final StringBuilder e;

    public a2c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // xz5
    public final xz5 s() {
        xz5.t(this.e);
        return this;
    }

    @Override // xz5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
