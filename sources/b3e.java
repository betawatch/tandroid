// default package

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class b3e {
    protected int zza;

    public final byte[] a() {
        try {
            lde ldeVar = (lde) this;
            int e = ldeVar.e();
            byte[] bArr = new byte[e];
            l7e l7eVar = new l7e(e, bArr);
            jme a = rle.c.a(ldeVar.getClass());
            hxd hxdVar = l7eVar.a;
            if (hxdVar == null) {
                hxdVar = new hxd();
                Charset charset = qee.a;
                hxdVar.a = l7eVar;
                l7eVar.a = hxdVar;
            }
            a.f(ldeVar, hxdVar);
            if (e - l7eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            rkc.f(jg4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(jme jmeVar);
}
