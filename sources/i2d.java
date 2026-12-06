// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2d implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2d b;

    public /* synthetic */ i2d(m2d m2dVar, byte b) {
        this.a = b;
        this.b = m2dVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        m2d m2dVar = this.b;
        switch (b) {
            case 0:
                m2dVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!m2dVar.isFinished && (n7Var = m2dVar.O) != null) {
                    if (user != null) {
                        ul.v1(n7Var);
                        m2dVar.m0(null, user);
                        break;
                    } else {
                        ul.e3(new j2d(m2dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
