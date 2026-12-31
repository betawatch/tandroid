package j$.util.stream;

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class f6 extends b6 {
    public u6 c;

    @Override // j$.util.stream.m5, j$.util.stream.p5
    public final void accept(double d) {
        this.c.accept(d);
    }

    @Override // j$.util.stream.i5, j$.util.stream.p5
    public final void end() {
        double[] dArr = (double[]) this.c.b();
        Arrays.sort(dArr);
        long length = dArr.length;
        p5 p5Var = this.a;
        p5Var.n(length);
        int i = 0;
        if (this.b) {
            int length2 = dArr.length;
            while (i < length2) {
                double d = dArr[i];
                if (p5Var.q()) {
                    break;
                }
                p5Var.accept(d);
                i++;
            }
        } else {
            int length3 = dArr.length;
            while (i < length3) {
                p5Var.accept(dArr[i]);
                i++;
            }
        }
        p5Var.end();
    }

    @Override // j$.util.stream.i5, j$.util.stream.p5
    public final void n(long j) {
        if (j < 2147483639) {
            this.c = j > 0 ? new u6((int) j) : new u6();
        } else {
            j$.time.g.c("Stream size exceeds max array size");
        }
    }
}
