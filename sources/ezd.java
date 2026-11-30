// default package

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ezd {
    protected int zza;

    public final byte[] a() {
        try {
            p9e p9eVar = (p9e) this;
            int e = p9eVar.e();
            byte[] bArr = new byte[e];
            p3e p3eVar = new p3e(e, bArr);
            oie a = whe.c.a(p9eVar.getClass());
            ltd ltdVar = p3eVar.a;
            if (ltdVar == null) {
                ltdVar = new ltd();
                Charset charset = uae.a;
                ltdVar.a = p3eVar;
                p3eVar.a = ltdVar;
            }
            a.f(p9eVar, ltdVar);
            if (e - p3eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            wtb.j(me4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(oie oieVar);
}
