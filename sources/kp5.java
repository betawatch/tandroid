// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kp5 implements g93 {
    public final g93 a;
    public final int b;
    public final j19 c;
    public final byte[] d;
    public int e;

    public kp5(g93 g93Var, int i, j19 j19Var) {
        w2f.f(i > 0);
        this.a = g93Var;
        this.b = i;
        this.c = j19Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // g93
    public final void addTransferListener(t8c t8cVar) {
        t8cVar.getClass();
        this.a.addTransferListener(t8cVar);
    }

    @Override // g93
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // g93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // g93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // g93
    public final long open(m93 m93Var) {
        throw new UnsupportedOperationException();
    }

    @Override // y83
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        g93 g93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (g93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & es7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = g93Var.read(bArr3, i4, i6);
                        if (read != -1) {
                            i4 += read;
                            i6 -= read;
                        }
                    }
                    while (true) {
                        if (i5 <= 0) {
                            break;
                        }
                        if (bArr3[i5 - 1] == 0) {
                            i5--;
                        } else {
                            d38 d38Var = new d38(i5, bArr3);
                            j19 j19Var = this.c;
                            long max = !j19Var.y ? j19Var.s : Math.max(j19Var.E.m(true), j19Var.s);
                            int a = d38Var.a();
                            v7c v7cVar = j19Var.x;
                            v7cVar.getClass();
                            v7cVar.e(a, d38Var);
                            v7cVar.a(max, 1, a, 0, null);
                            j19Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = g93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
