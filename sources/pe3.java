// default package

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pe3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ve3 c;

    public /* synthetic */ pe3(ve3 ve3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ve3Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        ve3 ve3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ue3 ue3Var = (ue3) obj;
                    ve3Var.C(ue3Var.a, ue3Var);
                    ve3Var.w.add(ue3Var);
                }
                arrayList.clear();
                ve3Var.u.remove(arrayList);
                break;
            default:
                int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((hh9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    hh9 hh9Var = (hh9) arrayList.get(size3);
                    View view = hh9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    ve3Var.y.add(hh9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ve3Var.h()).setStartDelay((hh9Var.b() - i2) * ve3Var.D).setInterpolator(ve3Var.h);
                    animate.setUpdateListener(new ne3(ve3Var, hh9Var, (byte) 1));
                    animate.setListener(new qe3(ve3Var, hh9Var, view, animate)).start();
                }
                arrayList.clear();
                ve3Var.t.remove(arrayList);
                break;
        }
    }
}
