// default package

import android.net.Uri;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class g81 extends mi0 {
    public final f81 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g81(byte[] bArr) {
        super(false);
        f81 f81Var = new f81(bArr);
        this.a = f81Var;
        tjf.f(bArr.length > 0);
    }

    @Override // kc3
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // kc3
    public final Uri getUri() {
        return this.b;
    }

    @Override // kc3
    public final long open(qc3 qc3Var) {
        transferInitializing(qc3Var);
        Uri uri = qc3Var.a;
        long j = qc3Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = qc3Var.e;
        if (j2 > bArr.length) {
            throw new nc3(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(qc3Var);
        return j != -1 ? j : this.e;
    }

    @Override // cc3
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
