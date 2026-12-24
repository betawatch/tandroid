// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ m75 c;

    public /* synthetic */ jbb(meb mebVar, m75 m75Var, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = m75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m75 m75Var = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                if (m75Var != null) {
                    m75Var.dismiss();
                    mebVar.P0 = true;
                }
                mebVar.dismiss();
                break;
            default:
                if (m75Var != null) {
                    m75Var.dismiss();
                    mebVar.P0 = true;
                }
                mebVar.dismiss();
                break;
        }
    }
}
