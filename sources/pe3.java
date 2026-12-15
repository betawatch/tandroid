// default package

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    i2 = Math.min(i2, ((fh9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    fh9 fh9Var = (fh9) arrayList.get(size3);
                    View view = fh9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    ve3Var.y.add(fh9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ve3Var.h()).setStartDelay((fh9Var.b() - i2) * ve3Var.D).setInterpolator(ve3Var.h);
                    animate.setUpdateListener(new ne3(ve3Var, fh9Var, (byte) 1));
                    animate.setListener(new qe3(ve3Var, fh9Var, view, animate)).start();
                }
                arrayList.clear();
                ve3Var.t.remove(arrayList);
                break;
        }
    }
}
