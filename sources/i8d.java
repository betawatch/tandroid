// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i8d implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m8d b;

    public /* synthetic */ i8d(m8d m8dVar, byte b) {
        this.a = b;
        this.b = m8dVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        m8d m8dVar = this.b;
        switch (b) {
            case 0:
                m8dVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!m8dVar.isFinished && (n7Var = m8dVar.O) != null) {
                    if (user != null) {
                        bm.x1(n7Var);
                        m8dVar.m0(null, user);
                        break;
                    } else {
                        bm.g3(new j8d(m8dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
