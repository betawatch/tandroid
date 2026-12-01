// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mdb b;

    public /* synthetic */ gdb(mdb mdbVar, byte b) {
        this.a = b;
        this.b = mdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mdb mdbVar = this.b;
        switch (b) {
            case 0:
                mdbVar.b();
                break;
            case 1:
                gl.d3(new gdb(mdbVar, (byte) 0));
                break;
            case 2:
                mdbVar.dismiss();
                break;
            default:
                lm9 lm9Var = mdbVar.I;
                if (lm9Var != null) {
                    lm9Var.a(null);
                    mdbVar.I = null;
                }
                mdbVar.dismiss();
                break;
        }
    }
}
