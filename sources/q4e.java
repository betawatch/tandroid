// default package

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class q4e {
    protected int zza;

    public final byte[] a() {
        try {
            afe afeVar = (afe) this;
            int e = afeVar.e();
            byte[] bArr = new byte[e];
            a9e a9eVar = new a9e(e, bArr);
            xne a = fne.c.a(afeVar.getClass());
            wyd wydVar = a9eVar.a;
            if (wydVar == null) {
                wydVar = new wyd();
                Charset charset = fge.a;
                wydVar.a = a9eVar;
                a9eVar.a = wydVar;
            }
            a.f(afeVar, wydVar);
            if (e - a9eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            ucc.g(wx6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(xne xneVar);
}
