// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uxd extends b76 {
    public final StringBuilder e;

    public uxd() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // b76
    public final b76 s() {
        b76.t(this.e);
        return this;
    }

    @Override // b76
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
