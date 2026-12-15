// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class l7e {
    protected int zza;

    public final byte[] a() {
        try {
            vhe vheVar = (vhe) this;
            int e = vheVar.e();
            byte[] bArr = new byte[e];
            vbe vbeVar = new vbe(e, bArr);
            tqe a = bqe.c.a(vheVar.getClass());
            s89 s89Var = vbeVar.a;
            if (s89Var == null) {
                s89Var = new s89(vbeVar);
            }
            a.f(vheVar, s89Var);
            if (e - vbeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            pfc.h(jo4.x("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(tqe tqeVar);
}
