// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class at4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft4 b;
    public final /* synthetic */ sw9 c;

    public /* synthetic */ at4(ft4 ft4Var, sw9 sw9Var, byte b) {
        this.a = b;
        this.b = ft4Var;
        this.c = sw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sw9 sw9Var = this.c;
        ft4 ft4Var = this.b;
        ft4Var.getClass();
        switch (b) {
            case 0:
                an.i3(new at4(ft4Var, sw9Var, (byte) 1), 320L);
                break;
            default:
                sw9Var.a(new dq3(ft4Var, (byte) 9));
                break;
        }
    }
}
