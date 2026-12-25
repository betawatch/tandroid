// default package

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ rh3 c;

    public /* synthetic */ lh3(rh3 rh3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = rh3Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        rh3 rh3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qh3 qh3Var = (qh3) obj;
                    rh3Var.C(qh3Var.a, qh3Var);
                    rh3Var.w.add(qh3Var);
                }
                arrayList.clear();
                rh3Var.u.remove(arrayList);
                break;
            default:
                int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((vo9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    vo9 vo9Var = (vo9) arrayList.get(size3);
                    View view = vo9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    rh3Var.y.add(vo9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(rh3Var.h()).setStartDelay((vo9Var.b() - i2) * rh3Var.D).setInterpolator(rh3Var.h);
                    animate.setUpdateListener(new jh3(rh3Var, vo9Var, (byte) 1));
                    animate.setListener(new mh3(rh3Var, vo9Var, view, animate)).start();
                }
                arrayList.clear();
                rh3Var.t.remove(arrayList);
                break;
        }
    }
}
