// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class n7e {
    protected int zza;

    public final byte[] a() {
        try {
            xhe xheVar = (xhe) this;
            int e = xheVar.e();
            byte[] bArr = new byte[e];
            xbe xbeVar = new xbe(e, bArr);
            vqe a = dqe.c.a(xheVar.getClass());
            u89 u89Var = xbeVar.a;
            if (u89Var == null) {
                u89Var = new u89(xbeVar);
            }
            a.f(xheVar, u89Var);
            if (e - xbeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            rfc.h(jo4.x("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(vqe vqeVar);
}
