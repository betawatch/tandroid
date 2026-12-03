// default package

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
            qkc.f(ig4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(ime imeVar);
}
