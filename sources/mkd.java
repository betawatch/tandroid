// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mkd implements nsd, uv3, et2, tuf {
    @Override // et2
    public final Object H(mo2 mo2Var) {
        return new zi9(mo2Var.e(yle.class));
    }

    @Override // uv3
    public final int a(Context context, String str, boolean z) {
        return wv3.d(context, str, z);
    }

    @Override // uv3
    public final int b(Context context, String str) {
        return wv3.a(context, str);
    }

    @Override // nsd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
