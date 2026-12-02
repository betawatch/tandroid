// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg6 b;
    public final /* synthetic */ sn5 c;

    public /* synthetic */ fg6(vg6 vg6Var, sn5 sn5Var, byte b) {
        this.a = b;
        this.b = vg6Var;
        this.c = sn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vg6 vg6Var = this.b;
                sn5 sn5Var = this.c;
                if (vg6Var.H != null && vg6Var.getParentActivity() != null) {
                    try {
                        ((rn2) sn5Var).w();
                        ((raf) a.j()).initializeMaps(a.b);
                        ((rn2) vg6Var.H).p(new sw(vg6Var, (byte) 9));
                        vg6Var.x0 = true;
                        if (vg6Var.y0) {
                            ((rn2) vg6Var.H).A();
                            break;
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                vg6 vg6Var2 = this.b;
                sn5 sn5Var2 = this.c;
                try {
                    ((rn2) sn5Var2).w();
                } catch (Exception unused) {
                }
                ol.d3(new fg6(vg6Var2, sn5Var2, (byte) 0));
                break;
        }
    }
}
