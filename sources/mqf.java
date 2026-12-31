// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mqf implements l23, fqg, tu3, ar2, esi {
    @Override // tu3
    public final int a(Context context, String str, boolean z) {
        return vu3.d(context, str, z);
    }

    @Override // tu3
    public final int b(Context context, String str) {
        return vu3.a(context, str);
    }

    @Override // fqg
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        return new ke9(hm2Var.d(ojh.class));
    }
}
