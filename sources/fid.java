// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fid implements hqd, dv3, ss2, msf {
    @Override // dv3
    public final int a(Context context, String str, boolean z) {
        return fv3.d(context, str, z);
    }

    @Override // dv3
    public final int b(Context context, String str) {
        return fv3.a(context, str);
    }

    @Override // hqd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        return new rh9(ao2Var.c(rje.class));
    }
}
