// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                    dl8 dl8Var = k63Var.q;
                    if (dl8Var != null) {
                        dl8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
