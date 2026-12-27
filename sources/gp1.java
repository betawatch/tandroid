// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ jba c;
    public final /* synthetic */ String d;

    public /* synthetic */ gp1(qx1 qx1Var, jba jbaVar, String str, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = jbaVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        jba jbaVar = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                jbaVar.dismiss();
                an.g(str);
                w51.b0(qx1Var).i(oo6.M0(2131745899, null)).j();
                break;
            case 1:
                qx1Var.getClass();
                jbaVar.dismiss();
                an.g(str);
                w51.b0(qx1Var).i(oo6.M0(2131742645, null)).j();
                break;
            case 2:
                jbaVar.dismiss();
                an.g(str);
                w51.b0(qx1Var).i(oo6.M0(2131752496, null)).j();
                break;
            default:
                jbaVar.dismiss();
                an.g("@".concat(str));
                w51.b0(qx1Var).i(oo6.M0(2131743114, null)).j();
                break;
        }
    }
}
