// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oxd implements i5e, pz3, mv2, l7g {
    @Override // pz3
    public final int a(Context context, String str, boolean z) {
        return rz3.d(context, str, z);
    }

    @Override // pz3
    public final int b(Context context, String str) {
        return rz3.a(context, str);
    }

    @Override // i5e
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        return new nr9(rq2Var.c(sye.class));
    }
}
