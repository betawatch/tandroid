// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp6 b;
    public final /* synthetic */ zv5 c;

    public /* synthetic */ hp6(xp6 xp6Var, zv5 zv5Var, byte b) {
        this.a = b;
        this.b = xp6Var;
        this.c = zv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xp6 xp6Var = this.b;
                zv5 zv5Var = this.c;
                if (xp6Var.K != null && xp6Var.getParentActivity() != null) {
                    try {
                        ((jq2) zv5Var).t();
                        ((yhg) a.j()).initializeMaps(a.b);
                        ((jq2) xp6Var.K).l(new ey(xp6Var, (byte) 9));
                        xp6Var.A0 = true;
                        if (xp6Var.B0) {
                            ((jq2) xp6Var.K).z();
                            break;
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                xp6 xp6Var2 = this.b;
                zv5 zv5Var2 = this.c;
                try {
                    ((jq2) zv5Var2).t();
                } catch (Exception unused) {
                }
                an.h3(new hp6(xp6Var2, zv5Var2, (byte) 0));
                break;
        }
    }
}
