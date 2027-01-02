package j$.util.stream;

import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public abstract class t1 implements p5 {
    public boolean a;
    public boolean b;

    public t1(u1 u1Var) {
        this.b = !u1Var.b;
    }

    @Override // j$.util.stream.p5
    public /* synthetic */ void accept(double d) {
        x3.d();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        return this.a;
    }

    @Override // j$.util.stream.p5
    public /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    @Override // j$.util.stream.p5
    public /* synthetic */ void accept(long j) {
        x3.l();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
    }

    @Override // j$.util.stream.p5
    public final void end() {
    }
}
