// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class cfa implements fea {
    public final mfa a;

    public cfa(mfa mfaVar) {
        mfaVar.getClass();
        this.a = mfaVar;
    }

    @Override // fea
    public final Object e() {
        return new bfa(this.a.a(null), null, null);
    }

    @Override // fea
    public final void m(Object obj, pec pecVar) {
        byte[] bytes = n06.d.b(bfa.Companion.serializer(), (bfa) obj).getBytes(ml1.a);
        bytes.getClass();
        pecVar.a.write(bytes);
    }

    @Override // fea
    public final Object q(FileInputStream fileInputStream) {
        try {
            n06 n06Var = n06.d;
            String str = new String(t1e.b(fileInputStream), ml1.a);
            jqf jqfVar = n06Var.b;
            return (bfa) n06Var.a(bfa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new xz2("Cannot parse session data", e);
        }
    }
}
