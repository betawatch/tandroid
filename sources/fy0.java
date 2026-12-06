// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jta b;

    public /* synthetic */ fy0(jta jtaVar, byte b) {
        this.a = b;
        this.b = jtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jta jtaVar = this.b;
        switch (b) {
            case 0:
                jtaVar.a(true);
                break;
            case 1:
                jtaVar.a(true);
                break;
            case 2:
                if (!jtaVar.I && jtaVar.W) {
                    jtaVar.c();
                    break;
                }
                break;
            default:
                jtaVar.a(true);
                break;
        }
    }
}
