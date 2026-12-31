package j$.util.stream;

import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public abstract class e6 extends l5 {
    public final Comparator b;
    public boolean c;

    public e6(p5 p5Var, Comparator comparator) {
        super(p5Var);
        this.b = comparator;
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final boolean q() {
        this.c = true;
        return false;
    }
}
