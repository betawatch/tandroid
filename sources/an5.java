// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class an5 implements p63 {
    public final p63 a;
    public final int b;
    public final sx8 c;
    public final byte[] d;
    public int e;

    public an5(p63 p63Var, int i, sx8 sx8Var) {
        d7i.f(i > 0);
        this.a = p63Var;
        this.b = i;
        this.c = sx8Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // p63
    public final void addTransferListener(m9f m9fVar) {
        m9fVar.getClass();
        this.a.addTransferListener(m9fVar);
    }

    @Override // p63
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p63
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // p63
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // p63
    public final long open(v63 v63Var) {
        throw new UnsupportedOperationException();
    }

    @Override // h63
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        p63 p63Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (p63Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & jq7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = p63Var.read(bArr3, i4, i6);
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
                            r18 r18Var = new r18(i5, bArr3);
                            sx8 sx8Var = this.c;
                            long max = !sx8Var.y ? sx8Var.s : Math.max(sx8Var.H.n(true), sx8Var.s);
                            int a = r18Var.a();
                            p8f p8fVar = sx8Var.x;
                            p8fVar.getClass();
                            p8fVar.e(a, r18Var);
                            p8fVar.a(max, 1, a, 0, null);
                            sx8Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = p63Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
