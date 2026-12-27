// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class mb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k54 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mb5(k54 k54Var, int i, byte b) {
        this.a = b;
        this.b = k54Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        k54 k54Var = this.b;
        switch (b) {
            case 0:
                x87 x87Var = ((ob5) ((s63) k54Var.f).d).d;
                if (x87Var != null) {
                    x87Var.j(i);
                    break;
                }
                break;
            default:
                x87 x87Var2 = ((ob5) ((s63) k54Var.f).d).d;
                if (x87Var2 != null) {
                    x87Var2.k(i);
                    break;
                }
                break;
        }
    }
}
