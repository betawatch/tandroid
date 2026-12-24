// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t6c extends j16 {
    public final StringBuilder e;

    public t6c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // j16
    public final j16 s() {
        j16.t(this.e);
        return this;
    }

    @Override // j16
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
