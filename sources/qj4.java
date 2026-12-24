// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qj4(yj4 yj4Var, int i, byte b) {
        this.a = b;
        this.b = yj4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yj4 yj4Var = this.b;
        switch (b) {
            case 0:
                mk4 mk4Var = yj4Var.h0;
                if (mk4Var != null) {
                    mk4Var.b(yj4Var, i);
                }
                yj4Var.g();
                break;
            case 1:
                yj4Var.G0.add(Integer.valueOf(i));
                break;
            case 2:
                yj4Var.G0.remove(Integer.valueOf(i));
                break;
            default:
                yj4Var.G0.remove(Integer.valueOf(i));
                break;
        }
    }
}
