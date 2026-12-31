package j$.util.stream;

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class p6 extends d6 {
    public long[] c;
    public int d;

    @Override // j$.util.stream.o5, j$.util.stream.p5
    public final void accept(long j) {
        long[] jArr = this.c;
        int i = this.d;
        this.d = i + 1;
        jArr[i] = j;
    }

    @Override // j$.util.stream.k5, j$.util.stream.p5
    public final void end() {
        int i = 0;
        Arrays.sort(this.c, 0, this.d);
        long j = this.d;
        p5 p5Var = this.a;
        p5Var.n(j);
        if (this.b) {
            while (i < this.d && !p5Var.q()) {
                p5Var.accept(this.c[i]);
                i++;
            }
        } else {
            while (i < this.d) {
                p5Var.accept(this.c[i]);
                i++;
            }
        }
        p5Var.end();
        this.c = null;
    }

    @Override // j$.util.stream.k5, j$.util.stream.p5
    public final void n(long j) {
        if (j < 2147483639) {
            this.c = new long[(int) j];
        } else {
            j$.time.g.c("Stream size exceeds max array size");
        }
    }
}
