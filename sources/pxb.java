// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pxb extends mw5 {
    public final StringBuilder e;

    public pxb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // mw5
    public final mw5 s() {
        mw5.t(this.e);
        return this;
    }

    @Override // mw5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
