// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ jab(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique y1 = pcbVar.y1();
                if (S != null && y1 != null) {
                    bp3 bp3Var = new bp3(nk4.k(4, "onlySelect", "dialogsType", true));
                    bp3Var.H2 = new xj8((Object) pcbVar, (Object) y1, (Object) bp3Var, (byte) 14);
                    S.presentFragment(bp3Var);
                    break;
                }
                break;
            case 1:
                pcbVar.Y1();
                break;
            case 2:
                pcbVar.onBackPressed();
                break;
            case 3:
                az0 az0Var = pcbVar.c;
                w41.a(az0Var, new vab(pcbVar, az0Var));
                w41 Q = new d51(az0Var, pcbVar.K0).Q(R.raw.timer_toast, 24, on6.M0(2131749684, null));
                obb.a(Q);
                Q.j();
                break;
            default:
                new pd4(pcbVar.getContext()).show();
                break;
        }
    }
}
