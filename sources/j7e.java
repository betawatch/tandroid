// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class j7e {
    protected int zza;

    public final byte[] a() {
        try {
            the theVar = (the) this;
            int e = theVar.e();
            byte[] bArr = new byte[e];
            tbe tbeVar = new tbe(e, bArr);
            rqe a = zpe.c.a(theVar.getClass());
            r89 r89Var = tbeVar.a;
            if (r89Var == null) {
                r89Var = new r89(tbeVar);
            }
            a.f(theVar, r89Var);
            if (e - tbeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            nfc.h(io4.x("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(rqe rqeVar);
}
