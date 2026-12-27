// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s35 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qg0(s35 s35Var, Object obj, byte b) {
        this.a = b;
        this.b = s35Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        s35 s35Var = this.b;
        switch (b) {
            case 0:
                if (s35Var.a == 0) {
                    s35Var.t(obj);
                    break;
                }
                break;
            default:
                int i = s35Var.a - 1;
                s35Var.a = i;
                if (i == 0) {
                    s35Var.t(obj);
                    break;
                }
                break;
        }
    }
}
