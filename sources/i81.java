// default package

import android.net.Uri;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i81 extends mi0 {
    public final h81 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(byte[] bArr) {
        super(false);
        h81 h81Var = new h81(bArr);
        this.a = h81Var;
        alf.f(bArr.length > 0);
    }

    @Override // mc3
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // mc3
    public final Uri getUri() {
        return this.b;
    }

    @Override // mc3
    public final long open(sc3 sc3Var) {
        transferInitializing(sc3Var);
        Uri uri = sc3Var.a;
        long j = sc3Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = sc3Var.e;
        if (j2 > bArr.length) {
            throw new pc3(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(sc3Var);
        return j != -1 ? j : this.e;
    }

    @Override // ec3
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
