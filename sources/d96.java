// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;

    public /* synthetic */ d96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96Var.b();
                break;
            default:
                i96Var.c();
                break;
        }
    }
}
