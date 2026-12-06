// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m1c extends vy5 {
    public final StringBuilder e;

    public m1c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // vy5
    public final vy5 s() {
        vy5.t(this.e);
        return this;
    }

    @Override // vy5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
