package j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public class w3 extends CountedCompleter {
    public final h2 a;
    public final int b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w3(w3 w3Var, h2 h2Var, int i) {
        this(w3Var, h2Var, i, (byte) 0);
        this.c = (byte) 1;
        this.d = (Object[]) w3Var.d;
    }

    public final w3 a(int i, int i2) {
        switch (this.c) {
            case 0:
                return new w3(this, ((g2) this.a).a(i), i2);
            default:
                return new w3(this, this.a.a(i), i2);
        }
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        int i;
        while (this.a.h() != 0) {
            this.setPendingCount(this.a.h() - 1);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int h = this.a.h() - 1;
                i = this.b + i3;
                if (i2 < h) {
                    w3 a = this.a(i2, i);
                    i3 = (int) (a.a.count() + i3);
                    a.fork();
                    i2++;
                }
            }
            this = this.a(i2, i);
        }
        switch (this.c) {
            case 0:
                ((g2) this.a).c(this.b, this.d);
                break;
            default:
                this.a.f((Object[]) this.d, this.b);
                break;
        }
        this.propagateCompletion();
    }

    public w3(w3 w3Var, h2 h2Var, int i, byte b) {
        super(w3Var);
        this.a = h2Var;
        this.b = i;
    }

    public w3(h2 h2Var, Object obj, byte b) {
        this.c = b;
        this.a = h2Var;
        this.b = 0;
        this.d = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w3(w3 w3Var, g2 g2Var, int i) {
        this(w3Var, g2Var, i, (byte) 0);
        this.c = (byte) 0;
        this.d = w3Var.d;
    }
}
