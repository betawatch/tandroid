// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qx5 implements dc3 {
    public final dc3 a;
    public final int b;
    public final nc9 c;
    public final byte[] d;
    public int e;

    public qx5(dc3 dc3Var, int i, nc9 nc9Var) {
        v2h.f(i > 0);
        this.a = dc3Var;
        this.b = i;
        this.c = nc9Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // dc3
    public final void addTransferListener(k5e k5eVar) {
        k5eVar.getClass();
        this.a.addTransferListener(k5eVar);
    }

    @Override // dc3
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // dc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // dc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // dc3
    public final long open(jc3 jc3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // vb3
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        dc3 dc3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (dc3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & q28.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = dc3Var.read(bArr3, i4, i6);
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
                            td8 td8Var = new td8(i5, bArr3);
                            nc9 nc9Var = this.c;
                            long max = !nc9Var.y ? nc9Var.s : Math.max(nc9Var.H.n(true), nc9Var.s);
                            int a = td8Var.a();
                            m4e m4eVar = nc9Var.x;
                            m4eVar.getClass();
                            m4eVar.e(a, td8Var);
                            m4eVar.a(max, 1, a, 0, null);
                            nc9Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = dc3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
