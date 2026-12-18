// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i16 b;
    public final /* synthetic */ tg8 c;

    public /* synthetic */ g16(i16 i16Var, tg8 tg8Var, byte b) {
        this.a = b;
        this.b = i16Var;
        this.c = tg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tg8 tg8Var = this.c;
        i16 i16Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new g16(i16Var, tg8Var, (byte) 1));
                break;
            default:
                i16Var.i = tg8Var.a;
                break;
        }
    }
}
