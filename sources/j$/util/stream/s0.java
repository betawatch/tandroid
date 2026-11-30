package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes4.dex */
public abstract class s0 implements h8, i8 {
    public final boolean a;

    public s0(boolean z) {
        this.a = z;
    }

    public /* synthetic */ void accept(double d) {
        w3.d();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.h8
    public final int c() {
        if (this.a) {
            return 0;
        }
        return b7.r;
    }

    public final void d(a aVar, Spliterator spliterator) {
        if (this.a) {
            new t0(aVar, spliterator, this).invoke();
        } else {
            new u0(aVar, spliterator, aVar.R(this)).invoke();
        }
    }

    @Override // j$.util.stream.n5
    public final boolean q() {
        return false;
    }

    public /* synthetic */ void accept(int i) {
        w3.k();
        throw null;
    }

    public /* synthetic */ void accept(long j) {
        w3.l();
        throw null;
    }

    @Override // j$.util.stream.n5
    public final void n(long j) {
    }

    @Override // j$.util.stream.n5
    public final void end() {
    }
}
