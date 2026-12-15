// default package

import android.net.Uri;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r61 extends ah0 {
    public final q61 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r61(byte[] bArr) {
        super(false);
        q61 q61Var = new q61(bArr);
        this.a = q61Var;
        k7f.f(bArr.length > 0);
    }

    @Override // ca3
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // ca3
    public final Uri getUri() {
        return this.b;
    }

    @Override // ca3
    public final long open(ia3 ia3Var) {
        transferInitializing(ia3Var);
        Uri uri = ia3Var.a;
        long j = ia3Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = ia3Var.e;
        if (j2 > bArr.length) {
            throw new fa3(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(ia3Var);
        return j != -1 ? j : this.e;
    }

    @Override // u93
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
