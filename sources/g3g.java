// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3g implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j3g b;

    public /* synthetic */ g3g(j3g j3gVar, byte b) {
        this.a = b;
        this.b = j3gVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        j3g j3gVar = this.b;
        switch (b) {
            case 0:
                j3gVar.l0((String) obj);
                break;
            default:
                w8d w8dVar = (w8d) obj;
                if (!j3gVar.isFinished && (n7Var = j3gVar.R) != null) {
                    if (w8dVar != null) {
                        pm.x1(n7Var);
                        j3gVar.u0(w8dVar, null);
                        break;
                    } else {
                        pm.h3(new h3g(j3gVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
