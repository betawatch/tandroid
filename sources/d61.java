// default package

import android.net.Uri;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d61 extends pg0 {
    public final c61 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d61(byte[] bArr) {
        super(false);
        c61 c61Var = new c61(bArr);
        this.a = c61Var;
        w2f.f(bArr.length > 0);
    }

    @Override // g93
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // g93
    public final Uri getUri() {
        return this.b;
    }

    @Override // g93
    public final long open(m93 m93Var) {
        transferInitializing(m93Var);
        Uri uri = m93Var.a;
        long j = m93Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = m93Var.e;
        if (j2 > bArr.length) {
            throw new j93(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(m93Var);
        return j != -1 ? j : this.e;
    }

    @Override // y83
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
