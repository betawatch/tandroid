// default package

import java.io.IOException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class b2e {
    protected int zza;

    public final byte[] a() {
        try {
            mce mceVar = (mce) this;
            int e = mceVar.e();
            byte[] bArr = new byte[e];
            m6e m6eVar = new m6e(e, bArr);
            kle a = ske.c.a(mceVar.getClass());
            bc9 bc9Var = m6eVar.a;
            if (bc9Var == null) {
                bc9Var = new bc9(m6eVar);
            }
            a.c(mceVar, bc9Var);
            if (e - m6eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            nic.g(rw6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(kle kleVar);
}
