// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ms3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns3 b;

    public /* synthetic */ ms3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                if (ns3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ns3Var.getParent()).removeView(ns3Var);
                    break;
                }
                break;
            default:
                ns3Var.a();
                break;
        }
    }
}
