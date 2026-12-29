// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jif implements z33, pig, jw3, qs2, tki {
    @Override // jw3
    public final int a(Context context, String str, boolean z) {
        return lw3.d(context, str, z);
    }

    @Override // jw3
    public final int b(Context context, String str) {
        return lw3.a(context, str);
    }

    @Override // pig
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        return new uj9(vn2Var.e(ach.class));
    }
}
