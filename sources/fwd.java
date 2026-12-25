// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fwd implements z3e, nz3, kv2, c6g {
    @Override // nz3
    public final int a(Context context, String str, boolean z) {
        return pz3.d(context, str, z);
    }

    @Override // nz3
    public final int b(Context context, String str) {
        return pz3.a(context, str);
    }

    @Override // z3e
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        return new nq9(pq2Var.c(jxe.class));
    }
}
