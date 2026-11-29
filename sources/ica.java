// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ica implements lba {
    public final sca a;

    public ica(sca scaVar) {
        scaVar.getClass();
        this.a = scaVar;
    }

    @Override // lba
    public final Object e() {
        return new hca(this.a.a(null), null, null);
    }

    @Override // lba
    public final void n(Object obj, rbc rbcVar) {
        byte[] bytes = my5.d.b(hca.Companion.serializer(), (hca) obj).getBytes(kl1.a);
        bytes.getClass();
        rbcVar.a.write(bytes);
    }

    @Override // lba
    public final Object p(FileInputStream fileInputStream) {
        try {
            my5 my5Var = my5.d;
            String str = new String(hyd.b(fileInputStream), kl1.a);
            bnf bnfVar = my5Var.b;
            return (hca) my5Var.a(hca.Companion.serializer(), str);
        } catch (Exception e) {
            throw new fz2("Cannot parse session data", e);
        }
    }
}
