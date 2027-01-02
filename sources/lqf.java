// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lqf implements h13, zpg, jt3, eq2, xri {
    @Override // eq2
    public final Object G(ll2 ll2Var) {
        return new ra9(ll2Var.e(hjh.class));
    }

    @Override // jt3
    public final int a(Context context, String str, boolean z) {
        return lt3.d(context, str, z);
    }

    @Override // jt3
    public final int b(Context context, String str) {
        return lt3.a(context, str);
    }

    @Override // zpg
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
