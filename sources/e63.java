// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k63 b;

    public /* synthetic */ e63(k63 k63Var, byte b) {
        this.a = b;
        this.b = k63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k63 k63Var = this.b;
        switch (b) {
            case 0:
                k63Var.a.invalidate();
                break;
            default:
                rt rtVar = k63Var.c;
                if (rtVar.getParent() != null) {
                    if (k63Var.d) {
                        gl.C2(rtVar);
                    } else {
                        try {
                            k63Var.b.removeView(rtVar);
                        } catch (Exception unused) {
                        }
                    }
                    bj8 bj8Var = k63Var.q;
                    if (bj8Var != null) {
                        bj8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
