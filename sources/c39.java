// default package

import java.io.InputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c39 extends InputStream {
    public int a;
    public int b;
    public final /* synthetic */ e39 c;

    public c39(e39 e39Var, b39 b39Var) {
        this.c = e39Var;
        this.a = e39Var.d(b39Var.b + 4);
        this.b = b39Var.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            w3d.j("buffer");
            return 0;
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.b;
        if (i3 <= 0) {
            return -1;
        }
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.a;
        e39 e39Var = this.c;
        int d = e39Var.d(i4);
        int i5 = d + i2;
        int i6 = e39Var.b;
        RandomAccessFile randomAccessFile = e39Var.a;
        if (i5 <= i6) {
            randomAccessFile.seek(d);
            randomAccessFile.readFully(bArr, i, i2);
        } else {
            int i7 = i6 - d;
            randomAccessFile.seek(d);
            randomAccessFile.readFully(bArr, i, i7);
            randomAccessFile.seek(16L);
            randomAccessFile.readFully(bArr, i + i7, i2 - i7);
        }
        this.a = e39Var.d(this.a + i2);
        this.b -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        e39 e39Var = this.c;
        RandomAccessFile randomAccessFile = e39Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = e39Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
