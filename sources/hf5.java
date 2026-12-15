// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ if5 b;

    public /* synthetic */ hf5(if5 if5Var, byte b) {
        this.a = b;
        this.b = if5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        if5 if5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = if5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new hf5(if5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = if5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                if5Var.b();
                break;
        }
    }
}
