// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj9 b;

    public /* synthetic */ jj9(kj9 kj9Var, byte b) {
        this.a = b;
        this.b = kj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj9 kj9Var = this.b;
        switch (b) {
            case 0:
                mj9 mj9Var = kj9Var.b.d;
                if (mj9Var != null) {
                    mj9Var.postRunnable(mj9Var.x);
                    break;
                }
                break;
            case 1:
                mj9 mj9Var2 = kj9Var.b.d;
                if (mj9Var2 != null) {
                    mj9Var2.postRunnable(mj9Var2.x);
                    break;
                }
                break;
            default:
                oj9 oj9Var = kj9Var.b;
                mj9 mj9Var3 = oj9Var.d;
                mj9Var3.getClass();
                mj9Var3.postRunnable(new lj9(mj9Var3, (byte) 1));
                oj9Var.d = null;
                break;
        }
    }
}
