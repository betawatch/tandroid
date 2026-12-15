// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ikd implements jsd, tv3, et2, puf {
    @Override // et2
    public final Object H(mo2 mo2Var) {
        return new wi9(mo2Var.e(ule.class));
    }

    @Override // tv3
    public final int a(Context context, String str, boolean z) {
        return vv3.d(context, str, z);
    }

    @Override // tv3
    public final int b(Context context, String str) {
        return vv3.a(context, str);
    }

    @Override // jsd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
