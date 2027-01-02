// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jif implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pif b;

    public /* synthetic */ jif(pif pifVar, byte b) {
        this.a = b;
        this.b = pifVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        pif pifVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                pifVar.dismiss();
                break;
            default:
                pifVar.h2 = (String) obj;
                wq9 wq9Var = pifVar.o2;
                pm.r(wq9Var);
                pm.i3(wq9Var, 350L);
                break;
        }
    }
}
