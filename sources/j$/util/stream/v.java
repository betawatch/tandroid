package j$.util.stream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class v extends b1 {
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(a aVar, int i, byte b) {
        super(aVar, i);
        this.l = b;
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        switch (this.l) {
            case 0:
                return new t(this, p5Var, (byte) 1);
            case 1:
                return p5Var;
            case 2:
                return new x0(this, p5Var, (byte) 4);
            default:
                return new f1(this, p5Var, (byte) 2);
        }
    }
}
