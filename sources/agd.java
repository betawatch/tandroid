// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class agd implements cod, vu3, js2, hqf {
    @Override // js2
    public final Object X(rn2 rn2Var) {
        return new hf9(rn2Var.e(lhe.class));
    }

    @Override // vu3
    public final int a(Context context, String str, boolean z) {
        return xu3.d(context, str, z);
    }

    @Override // vu3
    public final int b(Context context, String str) {
        return xu3.a(context, str);
    }

    @Override // cod
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
