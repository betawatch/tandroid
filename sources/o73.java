// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u73 b;

    public /* synthetic */ o73(u73 u73Var, byte b) {
        this.a = b;
        this.b = u73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u73 u73Var = this.b;
        switch (b) {
            case 0:
                u73Var.a.invalidate();
                break;
            default:
                k9a k9aVar = u73Var.c;
                if (k9aVar.getParent() != null) {
                    if (u73Var.d) {
                        bm.F2(k9aVar);
                    } else {
                        try {
                            u73Var.b.removeView(k9aVar);
                        } catch (Exception unused) {
                        }
                    }
                    j69 j69Var = u73Var.q;
                    if (j69Var != null) {
                        j69Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
