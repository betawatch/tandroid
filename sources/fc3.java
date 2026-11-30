// default package

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fc3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ lc3 c;

    public /* synthetic */ fc3(lc3 lc3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = lc3Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        lc3 lc3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kc3 kc3Var = (kc3) obj;
                    lc3Var.C(kc3Var.a, kc3Var);
                    lc3Var.w.add(kc3Var);
                }
                arrayList.clear();
                lc3Var.u.remove(arrayList);
                break;
            default:
                int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((ub9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    ub9 ub9Var = (ub9) arrayList.get(size3);
                    View view = ub9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    lc3Var.y.add(ub9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(lc3Var.h()).setStartDelay((ub9Var.b() - i2) * lc3Var.D).setInterpolator(lc3Var.h);
                    animate.setUpdateListener(new dc3(lc3Var, ub9Var, (byte) 1));
                    animate.setListener(new gc3(lc3Var, ub9Var, view, animate)).start();
                }
                arrayList.clear();
                lc3Var.t.remove(arrayList);
                break;
        }
    }
}
