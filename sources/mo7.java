// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m7g b;
    public final /* synthetic */ fu9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ mo7(m7g m7gVar, fu9 fu9Var, String str, byte b) {
        this.a = b;
        this.b = m7gVar;
        this.c = fu9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        fu9 fu9Var = this.c;
        m7g m7gVar = this.b;
        switch (b) {
            case 0:
                fu9Var.dismiss();
                pm.g(str);
                m7gVar.p().i(md6.M0(2131745866, null)).j();
                break;
            case 1:
                fu9Var.dismiss();
                pm.g(str);
                m7gVar.p().i(md6.M0(2131742546, null)).j();
                break;
            case 2:
                fu9Var.dismiss();
                pm.g(str);
                m7gVar.p().i(md6.M0(2131752496, null)).j();
                break;
            default:
                m7gVar.getClass();
                fu9Var.dismiss();
                pm.g("@".concat(str));
                m7gVar.p().i(md6.M0(2131743016, null)).j();
                break;
        }
    }
}
