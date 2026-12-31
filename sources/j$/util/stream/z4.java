package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class z4 extends d {
    public final x3 h;

    public z4(z4 z4Var, Spliterator spliterator) {
        super(z4Var, spliterator);
        this.h = z4Var.h;
    }

    @Override // j$.util.stream.d
    public final Object a() {
        a aVar = this.a;
        s4 R = this.h.R();
        aVar.Q(this.b, R);
        return R;
    }

    @Override // j$.util.stream.d
    public final d c(Spliterator spliterator) {
        return new z4(this, spliterator);
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        d dVar = this.d;
        if (dVar != null) {
            s4 s4Var = (s4) ((z4) dVar).f;
            s4Var.w((s4) ((z4) this.e).f);
            this.f = s4Var;
        }
        super.onCompletion(countedCompleter);
    }

    public z4(x3 x3Var, a aVar, Spliterator spliterator) {
        super(aVar, spliterator);
        this.h = x3Var;
    }
}
