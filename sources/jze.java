// default package

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jze implements Closeable {
    public final ByteArrayInputStream a;
    public mrc b;
    public final byte[] c = new byte[8];
    public final yfe d;

    public jze(ByteArrayInputStream byteArrayInputStream) {
        yfe yfeVar = new yfe();
        yfeVar.a = new ArrayDeque(16);
        this.d = yfeVar;
        this.a = byteArrayInputStream;
    }

    public final long a() {
        i(Byte.MIN_VALUE);
        h();
        long g = g();
        if (g < 0) {
            gic.g("the maximum supported array length is 9223372036854775807");
            return 0L;
        }
        if (g > 0) {
            ((ArrayDeque) this.d.a).push(Long.valueOf(g));
        }
        return g;
    }

    public final long b() {
        boolean z;
        e();
        byte b = this.b.a;
        if (b == 0) {
            z = true;
        } else {
            if (b != 32) {
                cub.b(nu9.k((b >> 5) & 7, "expected major type 0 or 1 but found "));
                return 0L;
            }
            z = false;
        }
        long g = g();
        if (g >= 0) {
            return z ? g : ~g;
        }
        gic.g("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
        this.d.a();
    }

    public final long d() {
        i((byte) -96);
        h();
        long g = g();
        if (g < 0 || g > 4611686018427387903L) {
            gic.g("the maximum supported map length is 4611686018427387903L");
            return 0L;
        }
        if (g > 0) {
            ((ArrayDeque) this.d.a).push(Long.valueOf(g << 1));
        }
        return g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
    
        if (r2 != (-2)) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mrc e() {
        yfe yfeVar = this.d;
        ArrayDeque arrayDeque = (ArrayDeque) yfeVar.a;
        if (this.b == null) {
            int read = this.a.read();
            if (read == -1) {
                yfeVar.a();
                return null;
            }
            mrc mrcVar = new mrc(read);
            this.b = mrcVar;
            long j = -2;
            byte b = mrcVar.a;
            if (b != Byte.MIN_VALUE && b != -96 && b != -64) {
                if (b != -32) {
                    if (b != 0 && b != 32) {
                        if (b == 64) {
                            yfeVar.b(-1L);
                        } else {
                            if (b != 96) {
                                cub.b(nu9.k((b >> 5) & 7, "invalid major type: "));
                                return null;
                            }
                            yfeVar.b(-2L);
                        }
                        long c = yfeVar.c();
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
                } else if (mrcVar.b == 31) {
                    long c2 = yfeVar.c();
                    if (c2 >= 0) {
                        vi6.l(j47.n(c2, "expected indefinite length scope but found "));
                        return null;
                    }
                    if (c2 == -5) {
                        vi6.l("expected a value for dangling key in indefinite-length map");
                        return null;
                    }
                    arrayDeque.pop();
                }
            }
            long c3 = yfeVar.c();
            if (c3 == -1) {
                j = c3;
            }
            vi6.l(j47.n(j, "expected non-string scope but found "));
            return null;
        }
        return this.b;
    }

    public final boolean f() {
        i((byte) -32);
        if (this.b.b > 24) {
            cub.b("expected simple value");
            return false;
        }
        int g = (int) g();
        if (g == 20) {
            return false;
        }
        if (g == 21) {
            return true;
        }
        cub.b("expected FALSE or TRUE");
        return false;
    }

    public final long g() {
        mrc mrcVar = this.b;
        byte b = mrcVar.b;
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
            j(2, bArr);
            return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        }
        if (b == 26) {
            j(4, bArr);
            return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        if (b != 27) {
            vi6.l(o40.i(b, (mrcVar.a >> 5) & 7, "invalid additional information ", " for major type "));
            return 0L;
        }
        j(8, bArr);
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
    }

    public final void h() {
        e();
        byte b = this.b.b;
        if (b != 31) {
            return;
        }
        cub.b(nu9.k(b, "expected definite length but found "));
    }

    public final void i(byte b) {
        e();
        byte b2 = this.b.a;
        if (b2 == b) {
            return;
        }
        cub.b(o40.i((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    public final void j(int i, byte[] bArr) {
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

    public final byte[] k() {
        h();
        long g = g();
        if (g < 0 || g > 2147483647L) {
            gic.g("the maximum supported byte/text string length is 2147483647 bytes");
            return null;
        }
        if (this.a.available() < g) {
            throw new EOFException();
        }
        int i = (int) g;
        byte[] bArr = new byte[i];
        j(i, bArr);
        return bArr;
    }
}
