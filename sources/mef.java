// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mef implements y33, veg, iw3, ps2, zgi {
    @Override // iw3
    public final int a(Context context, String str, boolean z) {
        return kw3.d(context, str, z);
    }

    @Override // iw3
    public final int b(Context context, String str) {
        return kw3.a(context, str);
    }

    @Override // veg
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        return new ci9(un2Var.e(g8h.class));
    }
}
