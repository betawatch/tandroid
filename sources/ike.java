// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ike {
    protected int zza;

    public final byte[] a() {
        try {
            sue sueVar = (sue) this;
            int e = sueVar.e();
            byte[] bArr = new byte[e];
            soe soeVar = new soe(e, bArr);
            p3f a = x2f.c.a(sueVar.getClass());
            vld vldVar = soeVar.a;
            if (vldVar == null) {
                vldVar = new vld(soeVar);
            }
            a.a(sueVar, vldVar);
            if (e - soeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            w5c.i(yz6.m("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(p3f p3fVar);
}
