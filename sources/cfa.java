// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        byte[] bytes = m06.d.b(bfa.Companion.serializer(), (bfa) obj).getBytes(ll1.a);
        bytes.getClass();
        pecVar.a.write(bytes);
    }

    @Override // fea
    public final Object q(FileInputStream fileInputStream) {
        try {
            m06 m06Var = m06.d;
            String str = new String(u1e.b(fileInputStream), ll1.a);
            kqf kqfVar = m06Var.b;
            return (bfa) m06Var.a(bfa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new wz2("Cannot parse session data", e);
        }
    }
}
