// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l63 b;

    public /* synthetic */ f63(l63 l63Var, byte b) {
        this.a = b;
        this.b = l63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                l63Var.a.invalidate();
                break;
            default:
                su suVar = l63Var.c;
                if (suVar.getParent() != null) {
                    if (l63Var.d) {
                        hm.B2(suVar);
                    } else {
                        try {
                            l63Var.b.removeView(suVar);
                        } catch (Exception unused) {
                        }
                    }
                    aj8 aj8Var = l63Var.q;
                    if (aj8Var != null) {
                        aj8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
