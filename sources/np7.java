// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up7 b;

    public /* synthetic */ np7(up7 up7Var, byte b) {
        this.a = b;
        this.b = up7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        up7 up7Var = this.b;
        switch (b) {
            case 0:
                ol.u1(up7Var.h1);
                break;
            default:
                ol.F3(up7Var.i1.getEditText());
                break;
        }
    }
}
