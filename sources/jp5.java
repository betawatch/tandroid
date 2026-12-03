// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jp5 implements g93 {
    public final g93 a;
    public final int b;
    public final i19 c;
    public final byte[] d;
    public int e;

    public jp5(g93 g93Var, int i, i19 i19Var) {
        v2f.f(i > 0);
        this.a = g93Var;
        this.b = i;
        this.c = i19Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // g93
    public final void addTransferListener(s8c s8cVar) {
        s8cVar.getClass();
        this.a.addTransferListener(s8cVar);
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
                int i5 = (bArr2[0] & ds7.d4) << 4;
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
                            c38 c38Var = new c38(i5, bArr3);
                            i19 i19Var = this.c;
                            long max = !i19Var.y ? i19Var.s : Math.max(i19Var.E.m(true), i19Var.s);
                            int a = c38Var.a();
                            u7c u7cVar = i19Var.x;
                            u7cVar.getClass();
                            u7cVar.e(a, c38Var);
                            u7cVar.a(max, 1, a, 0, null);
                            i19Var.y = true;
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
