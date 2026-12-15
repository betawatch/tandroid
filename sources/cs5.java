// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cs5 implements ca3 {
    public final ca3 a;
    public final int b;
    public final h59 c;
    public final byte[] d;
    public int e;

    public cs5(ca3 ca3Var, int i, h59 h59Var) {
        o7f.f(i > 0);
        this.a = ca3Var;
        this.b = i;
        this.c = h59Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // ca3
    public final void addTransferListener(fdc fdcVar) {
        fdcVar.getClass();
        this.a.addTransferListener(fdcVar);
    }

    @Override // ca3
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // ca3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ca3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ca3
    public final long open(ia3 ia3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // u93
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        ca3 ca3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (ca3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & uv7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = ca3Var.read(bArr3, i4, i6);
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
                            v68 v68Var = new v68(i5, bArr3);
                            h59 h59Var = this.c;
                            long max = !h59Var.y ? h59Var.s : Math.max(h59Var.E.o(true), h59Var.s);
                            int a = v68Var.a();
                            hcc hccVar = h59Var.x;
                            hccVar.getClass();
                            hccVar.e(a, v68Var);
                            hccVar.a(max, 1, a, 0, null);
                            h59Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = ca3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
