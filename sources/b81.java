// default package

import android.net.Uri;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b81 extends ji0 {
    public final a81 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b81(byte[] bArr) {
        super(false);
        a81 a81Var = new a81(bArr);
        this.a = a81Var;
        v2h.f(bArr.length > 0);
    }

    @Override // dc3
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // dc3
    public final Uri getUri() {
        return this.b;
    }

    @Override // dc3
    public final long open(jc3 jc3Var) {
        transferInitializing(jc3Var);
        Uri uri = jc3Var.a;
        long j = jc3Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = jc3Var.e;
        if (j2 > bArr.length) {
            throw new gc3(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(jc3Var);
        return j != -1 ? j : this.e;
    }

    @Override // vb3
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
