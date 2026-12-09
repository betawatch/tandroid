// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jh9 {
    public vh9 a;
    public vh9 b;
    public td6 c;
    public ib4[] d;
    public boolean e;
    public short f;

    public final dq4 a() {
        boolean z = false;
        o5f.a("Must set register function", this.a != null);
        o5f.a("Must set unregister function", this.b != null);
        o5f.a("Must set holder", this.c != null);
        rd6 rd6Var = this.c.b;
        o5f.i(rd6Var, "Key must not be null");
        return new dq4(new dgd(this, this.c, this.d, this.e, this.f), new yxa(this, rd6Var, z, (byte) 10), (byte) 20);
    }
}
