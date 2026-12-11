// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tjc implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjc b;

    public /* synthetic */ tjc(yjc yjcVar, byte b) {
        this.a = b;
        this.b = yjcVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                yjcVar.dismiss();
                break;
            default:
                yjcVar.e2 = (String) obj;
                osa osaVar = yjcVar.l2;
                am.r(osaVar);
                am.g3(osaVar, 350L);
                break;
        }
    }
}
