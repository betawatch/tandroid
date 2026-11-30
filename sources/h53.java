// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n53 b;

    public /* synthetic */ h53(n53 n53Var, byte b) {
        this.a = b;
        this.b = n53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n53 n53Var = this.b;
        switch (b) {
            case 0:
                n53Var.a.invalidate();
                break;
            default:
                st stVar = n53Var.c;
                if (stVar.getParent() != null) {
                    if (n53Var.d) {
                        gl.C2(stVar);
                    } else {
                        try {
                            n53Var.b.removeView(stVar);
                        } catch (Exception unused) {
                        }
                    }
                    om8 om8Var = n53Var.q;
                    if (om8Var != null) {
                        om8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
