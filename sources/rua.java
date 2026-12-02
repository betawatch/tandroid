// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sua b;
    public final /* synthetic */ int c;

    public /* synthetic */ rua(sua suaVar, int i, byte b) {
        this.a = b;
        this.b = suaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        sua suaVar = this.b;
        switch (b) {
            case 0:
                suaVar.post(new rua(suaVar, i, b2));
                break;
            default:
                if (i == suaVar.h) {
                    suaVar.f = false;
                    suaVar.d = true;
                    suaVar.b();
                    break;
                }
                break;
        }
    }
}
