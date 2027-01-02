// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rx8 extends kp4 {
    public final qs9 b;
    public final gp3 c;
    public final AtomicBoolean d;

    public rx8(qs9 qs9Var) {
        super(qs9Var);
        this.b = qs9Var;
        this.c = new gp3();
        this.d = new AtomicBoolean(false);
    }

    @Override // kp4, p8f
    public final void a(long j, int i, int i2, int i3, o8f o8fVar) {
        h().a(j, i, i2, i3, o8fVar);
    }

    @Override // kp4, p8f
    public final void b(r18 r18Var, int i, int i2) {
        h().b(r18Var, i, i2);
    }

    @Override // kp4, p8f
    public final int c(h63 h63Var, int i, boolean z) {
        return h().c(h63Var, i, z);
    }

    @Override // kp4, p8f
    public final void e(int i, r18 r18Var) {
        h().e(i, r18Var);
    }

    @Override // kp4, p8f
    public final int f(h63 h63Var, int i, boolean z) {
        return h().f(h63Var, i, z);
    }

    public final p8f h() {
        return this.d.get() ? this.c : this.b;
    }
}
