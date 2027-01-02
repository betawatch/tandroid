package j$.util.stream;

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class h6 extends d6 {
    public y6 c;

    @Override // j$.util.stream.o5, j$.util.stream.p5
    public final void accept(long j) {
        this.c.accept(j);
    }

    @Override // j$.util.stream.k5, j$.util.stream.p5
    public final void end() {
        long[] jArr = (long[]) this.c.b();
        Arrays.sort(jArr);
        long length = jArr.length;
        p5 p5Var = this.a;
        p5Var.n(length);
        int i = 0;
        if (this.b) {
            int length2 = jArr.length;
            while (i < length2) {
                long j = jArr[i];
                if (p5Var.q()) {
                    break;
                }
                p5Var.accept(j);
                i++;
            }
        } else {
            int length3 = jArr.length;
            while (i < length3) {
                p5Var.accept(jArr[i]);
                i++;
            }
        }
        p5Var.end();
    }

    @Override // j$.util.stream.k5, j$.util.stream.p5
    public final void n(long j) {
        if (j < 2147483639) {
            this.c = j > 0 ? new y6((int) j) : new y6();
        } else {
            j$.time.g.c("Stream size exceeds max array size");
        }
    }
}
