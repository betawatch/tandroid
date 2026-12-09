// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g2c extends zz5 {
    public final StringBuilder e;

    public g2c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // zz5
    public final zz5 s() {
        zz5.t(this.e);
        return this;
    }

    @Override // zz5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
