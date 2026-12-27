// default package

import java.io.InputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bi9 extends InputStream {
    public int a;
    public int b;
    public final /* synthetic */ di9 c;

    public bi9(di9 di9Var, ai9 ai9Var) {
        this.c = di9Var;
        this.a = di9Var.e(ai9Var.b + 4);
        this.b = ai9Var.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            yaf.i("buffer");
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
        di9 di9Var = this.c;
        int e = di9Var.e(i4);
        int i5 = e + i2;
        int i6 = di9Var.b;
        RandomAccessFile randomAccessFile = di9Var.a;
        if (i5 <= i6) {
            randomAccessFile.seek(e);
            randomAccessFile.readFully(bArr, i, i2);
        } else {
            int i7 = i6 - e;
            randomAccessFile.seek(e);
            randomAccessFile.readFully(bArr, i, i7);
            randomAccessFile.seek(16L);
            randomAccessFile.readFully(bArr, i + i7, i2 - i7);
        }
        this.a = di9Var.e(this.a + i2);
        this.b -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        di9 di9Var = this.c;
        RandomAccessFile randomAccessFile = di9Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = di9Var.e(this.a + 1);
        this.b--;
        return read;
    }
}
