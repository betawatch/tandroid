// default package

import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;

    public /* synthetic */ ns4(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                if (sccVar.getParentLayout() != null) {
                    sccVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", sccVar.a);
                    zv1 zv1Var = new zv1(bundle);
                    zv1Var.Na = true;
                    sccVar.presentFragment(zv1Var);
                    break;
                }
                break;
            case 1:
                sccVar.z0();
                sccVar.D0();
                break;
            case 2:
                sccVar.z0();
                break;
            case 3:
                sccVar.T0(true);
                break;
            case 4:
                sccVar.B0 = null;
                sccVar.a1(true, false);
                break;
            case 5:
                sccVar.finishPreviewFragment();
                break;
            default:
                sccVar.O.postOnAnimation(new ns4(sccVar, (byte) 2));
                break;
        }
    }
}
