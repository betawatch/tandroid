package j$.util.stream;

import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
