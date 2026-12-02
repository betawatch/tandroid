// default package

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pre implements Closeable {
    public final ByteArrayInputStream a;
    public xjc b;
    public final byte[] c = new byte[8];
    public final hxd d;

    public pre(ByteArrayInputStream byteArrayInputStream) {
        hxd hxdVar = new hxd();
        hxdVar.a = new ArrayDeque(16);
        this.d = hxdVar;
        this.a = byteArrayInputStream;
    }

    public final long a() {
        h(Byte.MIN_VALUE);
        g();
        long f = f();
        if (f < 0) {
            rkc.e("the maximum supported array length is 9223372036854775807");
            return 0L;
        }
        if (f > 0) {
            ((ArrayDeque) this.d.a).push(Long.valueOf(f));
        }
        return f;
    }

    public final long b() {
        boolean z;
        d();
        byte b = this.b.a;
        if (b == 0) {
            z = true;
        } else {
            if (b != 32) {
                knb.g(dn9.k((b >> 5) & 7, "expected major type 0 or 1 but found "));
                return 0L;
            }
            z = false;
        }
        long f = f();
        if (f >= 0) {
            return z ? f : ~f;
        }
        rkc.e("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    public final long c() {
        h((byte) -96);
        g();
        long f = f();
        if (f < 0 || f > 4611686018427387903L) {
            rkc.e("the maximum supported map length is 4611686018427387903L");
            return 0L;
        }
        if (f > 0) {
            ((ArrayDeque) this.d.a).push(Long.valueOf(f << 1));
        }
        return f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
        this.d.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
    
        if (r2 != (-2)) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xjc d() {
        hxd hxdVar = this.d;
        ArrayDeque arrayDeque = (ArrayDeque) hxdVar.a;
        if (this.b == null) {
            int read = this.a.read();
            if (read == -1) {
                hxdVar.a();
                return null;
            }
            xjc xjcVar = new xjc(read);
            this.b = xjcVar;
            long j = -2;
            byte b = xjcVar.a;
            if (b != Byte.MIN_VALUE && b != -96 && b != -64) {
                if (b != -32) {
                    if (b != 0 && b != 32) {
                        if (b == 64) {
                            hxdVar.b(-1L);
                        } else {
                            if (b != 96) {
                                knb.g(dn9.k((b >> 5) & 7, "invalid major type: "));
                                return null;
                            }
                            hxdVar.b(-2L);
                        }
                        long c = hxdVar.c();
                        if (c == 1) {
                            arrayDeque.pop();
                        } else if (c > 1) {
                            arrayDeque.pop();
                            arrayDeque.push(Long.valueOf(c - 1));
                        } else if (c == -4) {
                            arrayDeque.pop();
                            arrayDeque.push(-5L);
                        } else if (c == -5) {
                            arrayDeque.pop();
                            arrayDeque.push(-4L);
                        }
                    }
                } else if (xjcVar.b == 31) {
                    long c2 = hxdVar.c();
                    if (c2 >= 0) {
                        xt3.e(ny6.n(c2, "expected indefinite length scope but found "));
                        return null;
                    }
                    if (c2 == -5) {
                        xt3.e("expected a value for dangling key in indefinite-length map");
                        return null;
                    }
                    arrayDeque.pop();
                }
            }
            long c3 = hxdVar.c();
            if (c3 == -1) {
                j = c3;
            }
            xt3.e(ny6.n(j, "expected non-string scope but found "));
            return null;
        }
        return this.b;
    }

    public final boolean e() {
        h((byte) -32);
        if (this.b.b > 24) {
            knb.g("expected simple value");
            return false;
        }
        int f = (int) f();
        if (f == 20) {
            return false;
        }
        if (f == 21) {
            return true;
        }
        knb.g("expected FALSE or TRUE");
        return false;
    }

    public final long f() {
        xjc xjcVar = this.b;
        byte b = xjcVar.b;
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
            i(2, bArr);
            return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        }
        if (b == 26) {
            i(4, bArr);
            return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        if (b != 27) {
            xt3.e(z00.h(b, (xjcVar.a >> 5) & 7, "invalid additional information ", " for major type "));
            return 0L;
        }
        i(8, bArr);
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
    }

    public final void g() {
        d();
        byte b = this.b.b;
        if (b != 31) {
            return;
        }
        knb.g(dn9.k(b, "expected definite length but found "));
    }

    public final void h(byte b) {
        d();
        byte b2 = this.b.a;
        if (b2 == b) {
            return;
        }
        knb.g(z00.h((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    public final void i(int i, byte[] bArr) {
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

    public final byte[] j() {
        g();
        long f = f();
        if (f < 0 || f > 2147483647L) {
            rkc.e("the maximum supported byte/text string length is 2147483647 bytes");
            return null;
        }
        if (this.a.available() < f) {
            throw new EOFException();
        }
        int i = (int) f;
        byte[] bArr = new byte[i];
        i(i, bArr);
        return bArr;
    }
}
