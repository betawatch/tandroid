// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt4 b;
    public final /* synthetic */ yw9 c;

    public /* synthetic */ gt4(lt4 lt4Var, yw9 yw9Var, byte b) {
        this.a = b;
        this.b = lt4Var;
        this.c = yw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yw9 yw9Var = this.c;
        lt4 lt4Var = this.b;
        lt4Var.getClass();
        switch (b) {
            case 0:
                cn.h3(new gt4(lt4Var, yw9Var, (byte) 1), 320L);
                break;
            default:
                yw9Var.a(new jq3(lt4Var, (byte) 9));
                break;
        }
    }
}
