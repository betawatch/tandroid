// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jga implements mfa {
    public final tga a;

    public jga(tga tgaVar) {
        tgaVar.getClass();
        this.a = tgaVar;
    }

    @Override // mfa
    public final Object e() {
        return new iga(this.a.a(null), null, null);
    }

    @Override // mfa
    public final void m(Object obj, egc egcVar) {
        byte[] bytes = w06.d.b(iga.Companion.serializer(), (iga) obj).getBytes(ll1.a);
        bytes.getClass();
        egcVar.a.write(bytes);
    }

    @Override // mfa
    public final Object q(FileInputStream fileInputStream) {
        try {
            w06 w06Var = w06.d;
            String str = new String(j3e.b(fileInputStream), ll1.a);
            yrf yrfVar = w06Var.b;
            return (iga) w06Var.a(iga.Companion.serializer(), str);
        } catch (Exception e) {
            throw new wz2("Cannot parse session data", e);
        }
    }
}
