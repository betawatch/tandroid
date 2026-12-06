// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class c15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w15 b;
    public final /* synthetic */ mkc c;

    public /* synthetic */ c15(w15 w15Var, mkc mkcVar, byte b) {
        this.a = b;
        this.b = w15Var;
        this.c = mkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.c;
        w15 w15Var = this.b;
        switch (b) {
            case 0:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                w15Var.dismiss();
                break;
            case 1:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                w15Var.dismiss();
                break;
            default:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                w15Var.dismiss();
                break;
        }
    }
}
