// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class fib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vib b;

    public /* synthetic */ fib(vib vibVar, byte b) {
        this.a = b;
        this.b = vibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vib vibVar = this.b;
        switch (b) {
            case 0:
                vibVar.M1 = true;
                vibVar.A0(null);
                cn.h3(new fib(vibVar, (byte) 1), 240L);
                break;
            case 1:
                vibVar.dismiss();
                break;
            default:
                kib kibVar = vibVar.r1;
                kibVar.J = false;
                kibVar.invalidate();
                break;
        }
    }
}
