// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ on7(fy2 fy2Var, int i, byte b) {
        this.a = b;
        this.b = fy2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fy2 fy2Var = this.b;
        switch (b) {
            case 0:
                fy2Var.accept(Integer.valueOf(i));
                break;
            default:
                fy2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
