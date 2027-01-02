package j$.util.stream;

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class n6 extends b6 {
    public double[] c;
    public int d;

    @Override // j$.util.stream.m5, j$.util.stream.p5
    public final void accept(double d) {
        double[] dArr = this.c;
        int i = this.d;
        this.d = i + 1;
        dArr[i] = d;
    }

    @Override // j$.util.stream.i5, j$.util.stream.p5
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

    @Override // j$.util.stream.i5, j$.util.stream.p5
    public final void n(long j) {
        if (j < 2147483639) {
            this.c = new double[(int) j];
        } else {
            j$.time.g.c("Stream size exceeds max array size");
        }
    }
}
