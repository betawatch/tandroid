// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d4c extends y06 {
    public final StringBuilder e;

    public d4c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // y06
    public final y06 s() {
        y06.t(this.e);
        return this;
    }

    @Override // y06
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
