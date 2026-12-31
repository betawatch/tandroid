package j$.util.stream;

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class g6 extends c6 {
    public w6 c;

    @Override // j$.util.stream.n5, j$.util.stream.p5
    public final void accept(int i) {
        this.c.accept(i);
    }

    @Override // j$.util.stream.j5, j$.util.stream.p5
    public final void end() {
        int[] iArr = (int[]) this.c.b();
        Arrays.sort(iArr);
        long length = iArr.length;
        p5 p5Var = this.a;
        p5Var.n(length);
        int i = 0;
        if (this.b) {
            int length2 = iArr.length;
            while (i < length2) {
                int i2 = iArr[i];
                if (p5Var.q()) {
                    break;
                }
                p5Var.accept(i2);
                i++;
            }
        } else {
            int length3 = iArr.length;
            while (i < length3) {
                p5Var.accept(iArr[i]);
                i++;
            }
        }
        p5Var.end();
    }

    @Override // j$.util.stream.j5, j$.util.stream.p5
    public final void n(long j) {
        if (j < 2147483639) {
            this.c = j > 0 ? new w6((int) j) : new w6();
        } else {
            j$.time.g.c("Stream size exceeds max array size");
        }
    }
}
