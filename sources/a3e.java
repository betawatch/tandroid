// default package

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class a3e {
    protected int zza;

    public final byte[] a() {
        try {
            kde kdeVar = (kde) this;
            int e = kdeVar.e();
            byte[] bArr = new byte[e];
            k7e k7eVar = new k7e(e, bArr);
            ime a = qle.c.a(kdeVar.getClass());
            gxd gxdVar = k7eVar.a;
            if (gxdVar == null) {
                gxdVar = new gxd();
                Charset charset = pee.a;
                gxdVar.a = k7eVar;
                k7eVar.a = gxdVar;
            }
            a.f(kdeVar, gxdVar);
            if (e - k7eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            rkc.f(en4.x("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(ime imeVar);
}
