// default package

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ kh3 c;

    public /* synthetic */ eh3(kh3 kh3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = kh3Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        kh3 kh3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jh3 jh3Var = (jh3) obj;
                    kh3Var.C(jh3Var.a, jh3Var);
                    kh3Var.w.add(jh3Var);
                }
                arrayList.clear();
                kh3Var.u.remove(arrayList);
                break;
            default:
                int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((qo9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    qo9 qo9Var = (qo9) arrayList.get(size3);
                    View view = qo9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    kh3Var.y.add(qo9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(kh3Var.h()).setStartDelay((qo9Var.b() - i2) * kh3Var.D).setInterpolator(kh3Var.h);
                    animate.setUpdateListener(new ch3(kh3Var, qo9Var, (byte) 1));
                    animate.setListener(new fh3(kh3Var, qo9Var, view, animate)).start();
                }
                arrayList.clear();
                kh3Var.t.remove(arrayList);
                break;
        }
    }
}
