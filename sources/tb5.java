// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r54 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tb5(r54 r54Var, int i, byte b) {
        this.a = b;
        this.b = r54Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r54 r54Var = this.b;
        switch (b) {
            case 0:
                t97 t97Var = ((vb5) ((b73) r54Var.f).d).d;
                if (t97Var != null) {
                    t97Var.j(i);
                    break;
                }
                break;
            default:
                t97 t97Var2 = ((vb5) ((b73) r54Var.f).d).d;
                if (t97Var2 != null) {
                    t97Var2.k(i);
                    break;
                }
                break;
        }
    }
}
