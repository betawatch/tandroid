// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iwd extends z66 {
    public final StringBuilder e;

    public iwd() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // z66
    public final z66 s() {
        z66.t(this.e);
        return this;
    }

    @Override // z66
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
