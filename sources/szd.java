// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class szd {
    protected int zza;

    public final byte[] a() {
        try {
            dae daeVar = (dae) this;
            int e = daeVar.e();
            byte[] bArr = new byte[e];
            c4e c4eVar = new c4e(e, bArr);
            bje a = jie.c.a(daeVar.getClass());
            ha9 ha9Var = c4eVar.a;
            if (ha9Var == null) {
                ha9Var = new ha9(c4eVar);
            }
            a.e(daeVar, ha9Var);
            if (e - c4eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            okb.h(te4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(bje bjeVar);
}
