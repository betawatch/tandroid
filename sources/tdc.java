// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tdc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(j9c j9cVar, i9c i9cVar) {
        if (this.c > 0) {
            j9cVar.a(this.d, this.e, this.f, this.g, i9cVar);
            this.c = 0;
        }
    }

    public final void b(j9c j9cVar, long j, int i, int i2, int i3, i9c i9cVar) {
        q4f.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(j9cVar, i9cVar);
            }
        }
    }

    public final void c(fa4 fa4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        fa4Var.b(0, 10, bArr);
        fa4Var.i();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                r1 = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (r1 == 0) {
            return;
        }
        this.b = true;
    }
}
