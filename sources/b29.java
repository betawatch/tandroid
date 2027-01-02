// default package

import java.io.InputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b29 extends InputStream {
    public int a;
    public int b;
    public final /* synthetic */ d29 c;

    public b29(d29 d29Var, a29 a29Var) {
        this.c = d29Var;
        this.a = d29Var.e(a29Var.b + 4);
        this.b = a29Var.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            tag.j("buffer");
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
        d29 d29Var = this.c;
        int e = d29Var.e(i4);
        int i5 = e + i2;
        int i6 = d29Var.b;
        RandomAccessFile randomAccessFile = d29Var.a;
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
        this.a = d29Var.e(this.a + i2);
        this.b -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        d29 d29Var = this.c;
        RandomAccessFile randomAccessFile = d29Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = d29Var.e(this.a + 1);
        this.b--;
        return read;
    }
}
