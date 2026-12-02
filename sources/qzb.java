// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
