// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fcd implements fkd, dt3, cr2, mmf {
    @Override // dt3
    public final int a(Context context, String str, boolean z) {
        return ft3.d(context, str, z);
    }

    @Override // dt3
    public final int b(Context context, String str) {
        return ft3.a(context, str);
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        return new fc9(jm2Var.d(pde.class));
    }

    @Override // fkd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
