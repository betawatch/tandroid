// default package

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ th3 c;

    public /* synthetic */ nh3(th3 th3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = th3Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        th3 th3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sh3 sh3Var = (sh3) obj;
                    th3Var.C(sh3Var.a, sh3Var);
                    th3Var.w.add(sh3Var);
                }
                arrayList.clear();
                th3Var.u.remove(arrayList);
                break;
            default:
                int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((vp9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    vp9 vp9Var = (vp9) arrayList.get(size3);
                    View view = vp9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    th3Var.y.add(vp9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(th3Var.h()).setStartDelay((vp9Var.b() - i2) * th3Var.D).setInterpolator(th3Var.h);
                    animate.setUpdateListener(new lh3(th3Var, vp9Var, (byte) 1));
                    animate.setListener(new oh3(th3Var, vp9Var, view, animate)).start();
                }
                arrayList.clear();
                th3Var.t.remove(arrayList);
                break;
        }
    }
}
