// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class je4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ je4(re4 re4Var, int i, byte b) {
        this.a = b;
        this.b = re4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                ff4 ff4Var = re4Var.g0;
                if (ff4Var != null) {
                    ff4Var.b(re4Var, i);
                }
                re4Var.g();
                break;
            case 1:
                re4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                re4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                re4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
