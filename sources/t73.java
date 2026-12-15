// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z73 b;

    public /* synthetic */ t73(z73 z73Var, byte b) {
        this.a = b;
        this.b = z73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z73 z73Var = this.b;
        switch (b) {
            case 0:
                z73Var.a.invalidate();
                break;
            default:
                m7a m7aVar = z73Var.c;
                if (m7aVar.getParent() != null) {
                    if (z73Var.d) {
                        bm.E2(m7aVar);
                    } else {
                        try {
                            z73Var.b.removeView(m7aVar);
                        } catch (Exception unused) {
                        }
                    }
                    i49 i49Var = z73Var.q;
                    if (i49Var != null) {
                        i49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
