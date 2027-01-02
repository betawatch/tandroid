package j$.util.stream;

import java.util.function.Consumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class s extends g5 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(h5 h5Var, Consumer consumer) {
        super(h5Var, 0);
        this.l = (byte) 3;
        this.m = consumer;
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        switch (this.l) {
            case 0:
                return new p(this, p5Var, (byte) 0);
            case 1:
                return new v0(this, p5Var, (byte) 0);
            case 2:
                return new e1(this, p5Var, (byte) 0);
            case 3:
                return new b5(this, p5Var, (byte) 0);
            case 4:
                return new b5(this, p5Var, (byte) 1);
            case 5:
                return new b5(this, p5Var, (byte) 2);
            default:
                return new m(this, p5Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(a aVar, int i, Object obj, byte b) {
        super(aVar, i);
        this.l = b;
        this.m = obj;
    }
}
