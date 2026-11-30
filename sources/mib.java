// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class mib extends ga3 implements fib {
    public fib a;
    public long b;

    @Override // fib
    public final int b(long j) {
        fib fibVar = this.a;
        fibVar.getClass();
        return fibVar.b(j - this.b);
    }

    @Override // ga3, x01
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // fib
    public final long i(int i) {
        fib fibVar = this.a;
        fibVar.getClass();
        return fibVar.i(i) + this.b;
    }

    @Override // fib
    public final List m(long j) {
        fib fibVar = this.a;
        fibVar.getClass();
        return fibVar.m(j - this.b);
    }

    @Override // fib
    public final int q() {
        fib fibVar = this.a;
        fibVar.getClass();
        return fibVar.q();
    }
}
