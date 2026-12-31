// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class j3g implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m3g b;

    public /* synthetic */ j3g(m3g m3gVar, byte b) {
        this.a = b;
        this.b = m3gVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        m3g m3gVar = this.b;
        switch (b) {
            case 0:
                m3gVar.m0((String) obj);
                break;
            default:
                s8d s8dVar = (s8d) obj;
                if (!m3gVar.isFinished && (n7Var = m3gVar.R) != null) {
                    if (s8dVar != null) {
                        pm.x1(n7Var);
                        m3gVar.t0(s8dVar, null);
                        break;
                    } else {
                        pm.h3(new k3g(m3gVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
