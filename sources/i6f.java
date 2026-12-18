// default package

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i6f implements Closeable {
    public final ByteArrayInputStream a;
    public ixc b;
    public final byte[] c = new byte[8];
    public final grd d = new grd((byte) 10);

    public i6f(ByteArrayInputStream byteArrayInputStream) {
        this.a = byteArrayInputStream;
    }

    public final long a() {
        k(Byte.MIN_VALUE);
        i();
        long h = h();
        if (h < 0) {
            nhc.i("the maximum supported array length is 9223372036854775807");
            return 0L;
        }
        if (h > 0) {
            ((ArrayDeque) this.d.b).push(Long.valueOf(h));
        }
        return h;
    }

    public final long b() {
        boolean z;
        d();
        byte b = this.b.a;
        if (b == 0) {
            z = true;
        } else {
            if (b != 32) {
                wzb.b(le9.l((b >> 5) & 7, "expected major type 0 or 1 but found "));
                return 0L;
            }
            z = false;
        }
        long h = h();
        if (h >= 0) {
            return z ? h : ~h;
        }
        nhc.i("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    public final long c() {
        k((byte) -96);
        i();
        long h = h();
        if (h < 0 || h > 4611686018427387903L) {
            nhc.i("the maximum supported map length is 4611686018427387903L");
            return 0L;
        }
        if (h > 0) {
            ((ArrayDeque) this.d.b).push(Long.valueOf(h << 1));
        }
        return h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
        this.d.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
    
        if (r2 != (-2)) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixc d() {
        grd grdVar = this.d;
        ArrayDeque arrayDeque = (ArrayDeque) grdVar.b;
        if (this.b == null) {
            int read = this.a.read();
            if (read == -1) {
                grdVar.b();
                return null;
            }
            ixc ixcVar = new ixc(read);
            this.b = ixcVar;
            long j = -2;
            byte b = ixcVar.a;
            if (b != Byte.MIN_VALUE && b != -96 && b != -64) {
                if (b != -32) {
                    if (b != 0 && b != 32) {
                        if (b == 64) {
                            grdVar.c(-1L);
                        } else {
                            if (b != 96) {
                                wzb.b(le9.l((b >> 5) & 7, "invalid major type: "));
                                return null;
                            }
                            grdVar.c(-2L);
                        }
                        long e = grdVar.e();
                        if (e == 1) {
                            arrayDeque.pop();
                        } else if (e > 1) {
                            arrayDeque.pop();
                            arrayDeque.push(Long.valueOf(e - 1));
                        } else if (e == -4) {
                            arrayDeque.pop();
                            arrayDeque.push(-5L);
                        } else if (e == -5) {
                            arrayDeque.pop();
                            arrayDeque.push(-4L);
                        }
                    }
                } else if (ixcVar.b == 31) {
                    long e2 = grdVar.e();
                    if (e2 >= 0) {
                        nn6.o(ny6.l(e2, "expected indefinite length scope but found "));
                        return null;
                    }
                    if (e2 == -5) {
                        nn6.o("expected a value for dangling key in indefinite-length map");
                        return null;
                    }
                    arrayDeque.pop();
                }
            }
            long e3 = grdVar.e();
            if (e3 == -1) {
                j = e3;
            }
            nn6.o(ny6.l(j, "expected non-string scope but found "));
            return null;
        }
        return this.b;
    }

    public final boolean e() {
        k((byte) -32);
        if (this.b.b > 24) {
            wzb.b("expected simple value");
            return false;
        }
        int h = (int) h();
        if (h == 20) {
            return false;
        }
        if (h == 21) {
            return true;
        }
        wzb.b("expected FALSE or TRUE");
        return false;
    }

    public final long h() {
        ixc ixcVar = this.b;
        byte b = ixcVar.b;
        if (b < 24) {
            long j = b;
            this.b = null;
            return j;
        }
        if (b == 24) {
            int read = this.a.read();
            if (read == -1) {
                throw new EOFException();
            }
            this.b = null;
            return read & 255;
        }
        byte[] bArr = this.c;
        if (b == 25) {
            l(2, bArr);
            return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        }
        if (b == 26) {
            l(4, bArr);
            return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        if (b != 27) {
            nn6.o(y40.h(b, (ixcVar.a >> 5) & 7, "invalid additional information ", " for major type "));
            return 0L;
        }
        l(8, bArr);
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
    }

    public final void i() {
        d();
        byte b = this.b.b;
        if (b != 31) {
            return;
        }
        wzb.b(le9.l(b, "expected definite length but found "));
    }

    public final void k(byte b) {
        d();
        byte b2 = this.b.a;
        if (b2 == b) {
            return;
        }
        wzb.b(y40.h((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    public final void l(int i, byte[] bArr) {
        int i2 = 0;
        while (i2 != i) {
            int read = this.a.read(bArr, i2, i - i2);
            if (read == -1) {
                throw new EOFException();
            }
            i2 += read;
        }
        this.b = null;
    }

    public final byte[] m() {
        i();
        long h = h();
        if (h < 0 || h > 2147483647L) {
            nhc.i("the maximum supported byte/text string length is 2147483647 bytes");
            return null;
        }
        if (this.a.available() < h) {
            throw new EOFException();
        }
        int i = (int) h;
        byte[] bArr = new byte[i];
        l(i, bArr);
        return bArr;
    }
}
