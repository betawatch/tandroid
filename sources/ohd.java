// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ohd implements rpd, xu3, ks2, vrf {
    @Override // ks2
    public final Object X(rn2 rn2Var) {
        return new mg9(rn2Var.c(aje.class));
    }

    @Override // xu3
    public final int a(Context context, String str, boolean z) {
        return zu3.d(context, str, z);
    }

    @Override // xu3
    public final int b(Context context, String str) {
        return zu3.a(context, str);
    }

    @Override // rpd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
