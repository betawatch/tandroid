package j$.util.stream;

import java.util.function.IntBinaryOperator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class n4 extends x3 {
    public final /* synthetic */ IntBinaryOperator h;
    public final /* synthetic */ int i;

    public n4(f7 f7Var, IntBinaryOperator intBinaryOperator, int i) {
        this.h = intBinaryOperator;
        this.i = i;
    }

    @Override // j$.util.stream.x3
    public final s4 R() {
        return new m4(this.i, this.h);
    }
}
