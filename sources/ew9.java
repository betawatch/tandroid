// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ew9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;

    public /* synthetic */ ew9(jw9 jw9Var, byte b) {
        this.a = b;
        this.b = jw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                iz9 iz9Var = jw9Var.P2;
                if (iz9Var != null && jw9Var.j2 != null) {
                    jw9Var.Q2 = true;
                    iz9Var.b().a.m(false);
                    try {
                        jw9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((vx9) jw9Var.j2).a(jw9Var, jw9Var.P2, true);
                    break;
                }
                break;
            case 1:
                jw9Var.L();
                break;
            default:
                jw9Var.Q();
                break;
        }
    }
}
