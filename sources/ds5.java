// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ds5 implements h93 {
    public final h93 a;
    public final int b;
    public final q49 c;
    public final byte[] d;
    public int e;

    public ds5(h93 h93Var, int i, q49 q49Var) {
        evh.f(i > 0);
        this.a = h93Var;
        this.b = i;
        this.c = q49Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // h93
    public final void addTransferListener(yxe yxeVar) {
        yxeVar.getClass();
        this.a.addTransferListener(yxeVar);
    }

    @Override // h93
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // h93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // h93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // h93
    public final long open(n93 n93Var) {
        throw new UnsupportedOperationException();
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        h93 h93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (h93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & yv7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = h93Var.read(bArr3, i4, i6);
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
                            z68 z68Var = new z68(i5, bArr3);
                            q49 q49Var = this.c;
                            long max = !q49Var.y ? q49Var.s : Math.max(q49Var.H.o(true), q49Var.s);
                            int a = z68Var.a();
                            axe axeVar = q49Var.x;
                            axeVar.getClass();
                            axeVar.e(a, z68Var);
                            axeVar.a(max, 1, a, 0, null);
                            q49Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = h93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
