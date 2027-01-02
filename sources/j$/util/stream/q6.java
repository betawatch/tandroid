package j$.util.stream;

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class q6 extends e6 {
    public Object[] d;
    public int e;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.d;
        int i = this.e;
        this.e = i + 1;
        objArr[i] = obj;
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void end() {
        int i = 0;
        Arrays.sort(this.d, 0, this.e, this.b);
        long j = this.e;
        p5 p5Var = this.a;
        p5Var.n(j);
        if (this.c) {
            while (i < this.e && !p5Var.q()) {
                p5Var.accept((p5) this.d[i]);
                i++;
            }
        } else {
            while (i < this.e) {
                p5Var.accept((p5) this.d[i]);
                i++;
            }
        }
        p5Var.end();
        this.d = null;
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        if (j < 2147483639) {
            this.d = new Object[(int) j];
        } else {
            j$.time.g.c("Stream size exceeds max array size");
        }
    }
}
