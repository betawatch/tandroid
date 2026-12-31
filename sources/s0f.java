// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s0f extends zx5 {
    public final StringBuilder e;

    public s0f() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // zx5
    public final zx5 s() {
        zx5.t(this.e);
        return this;
    }

    @Override // zx5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
