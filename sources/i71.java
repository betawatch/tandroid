// default package

import android.net.Uri;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i71 extends lh0 {
    public final h71 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i71(byte[] bArr) {
        super(false);
        h71 h71Var = new h71(bArr);
        this.a = h71Var;
        nif.f(bArr.length > 0);
    }

    @Override // ib3
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // ib3
    public final Uri getUri() {
        return this.b;
    }

    @Override // ib3
    public final long open(ob3 ob3Var) {
        transferInitializing(ob3Var);
        Uri uri = ob3Var.a;
        long j = ob3Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = ob3Var.e;
        if (j2 > bArr.length) {
            throw new lb3(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(ob3Var);
        return j != -1 ? j : this.e;
    }

    @Override // ab3
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.e;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.c;
        bArr2.getClass();
        System.arraycopy(bArr2, this.d, bArr, i, min);
        this.d += min;
        this.e -= min;
        bytesTransferred(min);
        return min;
    }
}
