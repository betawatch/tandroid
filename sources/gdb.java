// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
