package j$.util.stream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class u extends b0 {
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(a aVar, int i, byte b) {
        super(aVar, i);
        this.l = b;
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        switch (this.l) {
            case 0:
                return new t(this, p5Var, (byte) 0);
            case 1:
                return p5Var;
            case 2:
                return new t(this, p5Var, (byte) 3);
            case 3:
                return new x0(p5Var, (byte) 1);
            case 4:
                return new x0(this, p5Var, (byte) 3);
            case 5:
                return new f1(p5Var);
            default:
                return new f1(this, p5Var, (byte) 3);
        }
    }
}
