// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gff implements anf, iz3, dv2, dph {
    @Override // iz3
    public final int a(Context context, String str, boolean z) {
        return kz3.d(context, str, z);
    }

    @Override // iz3
    public final int b(Context context, String str) {
        return kz3.a(context, str);
    }

    @Override // anf
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        return new iq9(iq2Var.c(jgg.class));
    }
}
