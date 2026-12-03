// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
