package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public abstract class s0 implements l8, m8 {
    public final boolean a;

    public s0(boolean z) {
        this.a = z;
    }

    public /* synthetic */ void accept(double d) {
        x3.d();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.l8
    public final int c() {
        if (this.a) {
            return 0;
        }
        return e7.r;
    }

    public final void d(a aVar, Spliterator spliterator) {
        if (this.a) {
            new t0(aVar, spliterator, this).invoke();
        } else {
            new u0(aVar, spliterator, aVar.R(this)).invoke();
        }
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        return false;
    }

    public /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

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
