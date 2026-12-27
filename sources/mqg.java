// default package

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mqg implements Closeable {
    public final ByteArrayInputStream a;
    public lhe b;
    public final byte[] c = new byte[8];
    public final h8a d = new h8a((byte) 27);

    public mqg(ByteArrayInputStream byteArrayInputStream) {
        this.a = byteArrayInputStream;
    }

    public final long a() {
        l(Byte.MIN_VALUE);
        j();
        long i = i();
        if (i < 0) {
            j4f.c("the maximum supported array length is 9223372036854775807");
            return 0L;
        }
        if (i > 0) {
            ((ArrayDeque) this.d.b).push(Long.valueOf(i));
        }
        return i;
    }

    public final long b() {
        boolean z;
        e();
        byte b = this.b.a;
        if (b == 0) {
            z = true;
        } else {
            if (b != 32) {
                ujd.b(uwb.i((b >> 5) & 7, "expected major type 0 or 1 but found "));
                return 0L;
            }
            z = false;
        }
        long i = i();
        if (i >= 0) {
            return z ? i : ~i;
        }
        j4f.c("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
        this.d.c();
    }

    public final long d() {
        l((byte) -96);
        j();
        long i = i();
        if (i < 0 || i > 4611686018427387903L) {
            j4f.c("the maximum supported map length is 4611686018427387903L");
            return 0L;
        }
        if (i > 0) {
            ((ArrayDeque) this.d.b).push(Long.valueOf(i << 1));
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
    
        if (r2 != (-2)) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lhe e() {
        h8a h8aVar = this.d;
        ArrayDeque arrayDeque = (ArrayDeque) h8aVar.b;
        if (this.b == null) {
            int read = this.a.read();
            if (read == -1) {
                h8aVar.c();
                return null;
            }
            lhe lheVar = new lhe(read);
            this.b = lheVar;
            long j = -2;
            byte b = lheVar.a;
            if (b != Byte.MIN_VALUE && b != -96 && b != -64) {
                if (b != -32) {
                    if (b != 0 && b != 32) {
                        if (b == 64) {
                            h8aVar.f(-1L);
                        } else {
                            if (b != 96) {
                                ujd.b(uwb.i((b >> 5) & 7, "invalid major type: "));
                                return null;
                            }
                            h8aVar.f(-2L);
                        }
                        long i = h8aVar.i();
                        if (i == 1) {
                            arrayDeque.pop();
                        } else if (i > 1) {
                            arrayDeque.pop();
                            arrayDeque.push(Long.valueOf(i - 1));
                        } else if (i == -4) {
                            arrayDeque.pop();
                            arrayDeque.push(-5L);
                        } else if (i == -5) {
                            arrayDeque.pop();
                            arrayDeque.push(-4L);
                        }
                    }
                } else if (lheVar.b == 31) {
                    long i2 = h8aVar.i();
                    if (i2 >= 0) {
                        av3.d(cz6.m(i2, "expected indefinite length scope but found "));
                        return null;
                    }
                    if (i2 == -5) {
                        av3.d("expected a value for dangling key in indefinite-length map");
                        return null;
                    }
                    arrayDeque.pop();
                }
            }
            long i3 = h8aVar.i();
            if (i3 == -1) {
                j = i3;
            }
            av3.d(cz6.m(j, "expected non-string scope but found "));
            return null;
        }
        return this.b;
    }

    public final boolean f() {
        l((byte) -32);
        if (this.b.b > 24) {
            ujd.b("expected simple value");
            return false;
        }
        int i = (int) i();
        if (i == 20) {
            return false;
        }
        if (i == 21) {
            return true;
        }
        ujd.b("expected FALSE or TRUE");
        return false;
    }

    public final long i() {
        lhe lheVar = this.b;
        byte b = lheVar.b;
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
            m(2, bArr);
            return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        }
        if (b == 26) {
            m(4, bArr);
            return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        if (b != 27) {
            av3.d(w50.h(b, (lheVar.a >> 5) & 7, "invalid additional information ", " for major type "));
            return 0L;
        }
        m(8, bArr);
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
    }

    public final void j() {
        e();
        byte b = this.b.b;
        if (b != 31) {
            return;
        }
        ujd.b(uwb.i(b, "expected definite length but found "));
    }

    public final void l(byte b) {
        e();
        byte b2 = this.b.a;
        if (b2 == b) {
            return;
        }
        ujd.b(w50.h((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    public final void m(int i, byte[] bArr) {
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

    public final byte[] n() {
        j();
        long i = i();
        if (i < 0 || i > 2147483647L) {
            j4f.c("the maximum supported byte/text string length is 2147483647 bytes");
            return null;
        }
        if (this.a.available() < i) {
            throw new EOFException();
        }
        int i2 = (int) i;
        byte[] bArr = new byte[i2];
        m(i2, bArr);
        return bArr;
    }
}
